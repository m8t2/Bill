// Общие хелперы
let categoriesCache = [];
function showAlert(containerId, type, html) {
    const box = document.getElementById(containerId);
    box.style.display = 'block';
    box.innerHTML = `
    <div class="alert alert-${type} alert-dismissible fade show" role="alert">
      ${html}
      <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>`;
    
    // Добавляем анимацию появления
    const alert = box.querySelector('.alert');
    if (alert) {
        alert.style.animation = 'fadeIn 0.5s ease-in';
    }
}

// Загрузка категорий
async function loadCategories(showLoadingIndicator = true) {
    const select = document.getElementById('categorySelect');
    if (!select) return;
    
    // Показываем индикатор загрузки только если это необходимо
    if (showLoadingIndicator) {
        select.innerHTML = '<option value="">Загрузка категорий...</option>';
        select.disabled = true;
    }
    
    try {
        const response = await fetch('/admin/getAllCategories');
        if (!response.ok) {
            throw new Error('Ошибка загрузки категорий');
        }
        const categories = await response.json();
        categoriesCache = Array.isArray(categories) ? categories : [];
        await updateCategorySelect(categories);
        return categories;
    } catch (error) {
        console.error('Ошибка загрузки категорий:', error);
        categoriesCache = [];
        if (showLoadingIndicator) {
            select.innerHTML = '<option value="">Ошибка загрузки категорий</option>';
            showAlert('resultProduct', 'warning', 'Не удалось загрузить список категорий. Проверьте подключение к серверу.');
        }
    } finally {
        if (showLoadingIndicator) {
            select.disabled = false;
        }
    }
}

// Обновление выпадающего списка категорий
function updateCategorySelect(categories, preserveValue = false) {
    return new Promise((resolve) => {
        const select = document.getElementById('categorySelect');
        if (!select) {
            resolve();
            return;
        }
        
        // Сохраняем текущее выбранное значение, если нужно
        const currentValue = preserveValue ? select.value : '';
        
        // Очищаем список, оставляя только первый option
        select.innerHTML = '<option value="">Выберите категорию...</option>';
        
        // Добавляем категории
        categories.forEach(category => {
            const option = document.createElement('option');
            option.value = category.id;
            option.textContent = `${category.category} (ID: ${category.id})`;
            select.appendChild(option);
        });
        
        // Если категорий нет, показываем сообщение
        if (categories.length === 0) {
            const option = document.createElement('option');
            option.value = '';
            option.textContent = 'Нет доступных категорий';
            option.disabled = true;
            select.appendChild(option);
        }
        
        // Восстанавливаем сохраненное значение
        if (preserveValue && currentValue) {
            select.value = currentValue;
        }
        
        // Добавляем анимацию обновления
        select.style.opacity = '0.7';
        setTimeout(() => {
            select.style.opacity = '1';
            resolve(); // Разрешаем Promise после обновления DOM
        }, 100);
    });
}

function toggleLoading(btnId, isLoading, defaultLabel) {
    const btn = document.getElementById(btnId);
    const spinner = btn.querySelector('.spinner-border');
    const label = btn.querySelector('.submit-label');
    btn.disabled = isLoading;
    spinner.classList.toggle('d-none', !isLoading);
    label.textContent = isLoading ? 'Сохранение...' : defaultLabel;
    
    // Добавляем визуальную обратную связь
    if (isLoading) {
        btn.classList.add('loading');
    } else {
        btn.classList.remove('loading');
    }
}

function getCsrf() {
    // 1) Если страница как шаблон с мета-тегами (Thymeleaf)
    const tokenMeta = document.querySelector('meta[name="_csrf"]');
    const headerMeta = document.querySelector('meta[name="_csrf_header"]');
    if (tokenMeta && headerMeta) {
        return { header: headerMeta.content, token: tokenMeta.content };
    }
    // 2) Если CookieCsrfTokenRepository — кука XSRF-TOKEN
    const m = document.cookie.match(/(?:^|; )XSRF-TOKEN=([^;]+)/);
    if (m) return { header: 'X-XSRF-TOKEN', token: decodeURIComponent(m[1]) };
    return null;
}

//
// Форма: Добавить категорию (POST /admin/addCategory)
//
(function () {
    const form = document.getElementById('categoryForm');
    const resetBtn = document.getElementById('resetCategoryBtn');
    if (!form) return;

    form.addEventListener('submit', async function (e) {
        e.preventDefault();
        if (!form.checkValidity()) {
            e.stopPropagation();
            form.classList.add('was-validated');
            return;
        }
        form.classList.remove('was-validated');

        const payload = {
            category: document.getElementById('category').value.trim(),
            description: document.getElementById('cat-description').value.trim()
        };

        const headers = { 'Content-Type': 'application/json' };
        const csrf = getCsrf();
        if (csrf) headers[csrf.header] = csrf.token;

        try {
            toggleLoading('submitCategoryBtn', true, 'Добавить категорию');
            const resp = await fetch('/admin/addCategory', {
                method: 'POST',
                headers,
                body: JSON.stringify(payload)
            });
            if (!resp.ok) {
                const text = await resp.text();
                throw new Error(text || ('Ошибка ' + resp.status));
            }
            const data = await resp.json();
            showAlert(
                'resultCategory',
                'success',
                `Категория <strong>${data.category ?? payload.category}</strong> успешно создана. ID: <code>${data.id ?? '—'}</code>.`
            );
            form.reset();
            // Обновляем список категорий после добавления новой
            loadCategories();
        } catch (err) {
            console.error(err);
            showAlert('resultCategory', 'danger', `Не удалось сохранить категорию. ${err.message ? 'Сообщение: ' + err.message : ''}`);
        } finally {
            toggleLoading('submitCategoryBtn', false, 'Добавить категорию');
        }
    });

    resetBtn.addEventListener('click', function () {
        form.reset();
        form.classList.remove('was-validated');
        const box = document.getElementById('resultCategory');
        box.style.display = 'none';
        box.innerHTML = '';
    });
})();

//
// Форма: Добавить продукт (POST /admin/addProduct)
// ВАЖНО: ProductEntity имеет поле category (ManyToOne). Для JSON передаём вложенный объект с id:
// { article, name, description, active, category: { id: <categoryId> } }
//
(function () {
    const form = document.getElementById('productForm');
    const resetBtn = document.getElementById('resetProductBtn');
    if (!form) return;

    form.addEventListener('submit', async function (e) {
        e.preventDefault();
        if (!form.checkValidity()) {
            e.stopPropagation();
            form.classList.add('was-validated');
            return;
        }
        form.classList.remove('was-validated');

        const productId = document.getElementById('productId').value;
        const categoryId = Number(document.getElementById('categorySelect').value);
        
        // Проверяем, что категория выбрана
        if (!categoryId || categoryId === 0) {
            showAlert('resultProduct', 'warning', 'Пожалуйста, выберите категорию для продукта.');
            return;
        }
        
        const payload = {
            article: document.getElementById('article').value.trim(),
            name: document.getElementById('productName').value.trim(),
            description: document.getElementById('productDescription').value.trim(),
            // поле boolean в сущности называется isActive
            isActive: document.getElementById('active').checked,
            categoryId: categoryId
        };
        
        // Логируем данные для отладки
        console.log('Отправляемые данные продукта:', payload);
        
        // Добавляем ID при редактировании
        if (productId && productId !== '') {
            payload.id = parseInt(productId);
        }

        const headers = { 'Content-Type': 'application/json' };
        const csrf = getCsrf();
        if (csrf) headers[csrf.header] = csrf.token;

        try {
            const isEdit = productId && productId !== '';
            const defaultLabel = isEdit ? 'Сохранить изменения' : 'Добавить продукт';
            toggleLoading('submitProductBtn', true, defaultLabel);
            
            const url = isEdit ? '/admin/productUpdate' : '/admin/addProduct';
            const method = 'POST';
            
            const resp = await fetch(url, {
                method,
                headers,
                body: JSON.stringify(payload)
            });
            if (!resp.ok) {
                const text = await resp.text();
                throw new Error(text || ('Ошибка ' + resp.status));
            }
            const data = await resp.json();
            
            const action = isEdit ? 'обновлен' : 'создан';
            showAlert(
                'resultProduct',
                'success',
                `Продукт <strong>${data.name ?? payload.name}</strong> ${action}. ID: <code>${data.id ?? '—'}</code>, категория ID: <code>${categoryId}</code>.`
            );
            
            form.reset();
            document.getElementById('active').checked = true;
            document.getElementById('productId').value = '';
            
            // Сбрасываем состояние формы редактирования
            const submitLabel = document.querySelector('#submitProductBtn .submit-label');
            submitLabel.innerHTML = '<i class="bi bi-check-lg me-1"></i>Добавить продукт';
            document.getElementById('formTitle').textContent = 'Добавить продукт';
            document.getElementById('cancelEditBtn').style.display = 'none';
            
            // Перезагружаем список продуктов
            loadProducts();
        } catch (err) {
            console.error(err);
            showAlert('resultProduct', 'danger', `Не удалось сохранить продукт. ${err.message ? 'Сообщение: ' + err.message : ''}`);
        } finally {
            toggleLoading('submitProductBtn', false, 'Добавить продукт');
        }
    });

    resetBtn.addEventListener('click', function () {
        form.reset();
        document.getElementById('active').checked = true;
        document.getElementById('productId').value = '';
        form.classList.remove('was-validated');
        
        // Сбрасываем состояние формы редактирования
        const submitLabel = document.querySelector('#submitProductBtn .submit-label');
        submitLabel.innerHTML = '<i class="bi bi-check-lg me-1"></i>Добавить продукт';
        document.getElementById('formTitle').textContent = 'Добавить продукт';
        document.getElementById('cancelEditBtn').style.display = 'none';
        
        const box = document.getElementById('resultProduct');
        box.style.display = 'none';
        box.innerHTML = '';
    });
    
    // Обработчик для кнопки отмены редактирования
    const cancelEditBtn = document.getElementById('cancelEditBtn');
    if (cancelEditBtn) {
        cancelEditBtn.addEventListener('click', function() {
            form.reset();
            document.getElementById('active').checked = true;
            document.getElementById('productId').value = '';
            form.classList.remove('was-validated');
            
            // Сбрасываем состояние формы редактирования
            const submitLabel = document.querySelector('#submitProductBtn .submit-label');
            submitLabel.innerHTML = '<i class="bi bi-check-lg me-1"></i>Добавить продукт';
            document.getElementById('formTitle').textContent = 'Добавить продукт';
            this.style.display = 'none';
            
            const box = document.getElementById('resultProduct');
            box.style.display = 'none';
            box.innerHTML = '';
        });
    }
})();

// Переключение между секциями
function switchSection(sectionId) {
    // Скрываем все секции
    const sections = document.querySelectorAll('.content-section');
    sections.forEach(section => {
        section.classList.remove('active');
    });
    
    // Показываем выбранную секцию
    const targetSection = document.getElementById(sectionId);
    if (targetSection) {
        targetSection.classList.add('active');
    }
    
    // Обновляем активное состояние меню
    const menuItems = document.querySelectorAll('.menu-item');
    menuItems.forEach(item => {
        item.classList.remove('active');
    });
    
    const activeMenuItem = document.querySelector(`[data-section="${sectionId}"]`);
    if (activeMenuItem) {
        activeMenuItem.classList.add('active');
    }
    
    // Если переключаемся на секцию управления продуктами, обновляем список категорий и продуктов
    if (sectionId === 'products-management') {
        loadCategories();
        loadProducts();
    }
}

// Загрузка списка продуктов
async function loadProducts() {
    const container = document.getElementById('productsContainer');
    const loading = document.getElementById('productsLoading');
    const refreshBtn = document.getElementById('refreshProductsBtn');
    
    if (!container || !loading || !refreshBtn) return;
    
    // Показываем индикатор загрузки
    loading.style.display = 'block';
    container.style.display = 'none';
    refreshBtn.disabled = true;
    
    try {
        if (!Array.isArray(categoriesCache) || categoriesCache.length === 0) {
            await loadCategories(false);
        }
        const response = await fetch('/admin/getAllProducts');
        if (!response.ok) {
            throw new Error('Ошибка загрузки продуктов');
        }
        const products = await response.json();
        displayProducts(products);
    } catch (error) {
        console.error('Ошибка загрузки продуктов:', error);
        showAlert('resultProducts', 'warning', 'Не удалось загрузить список продуктов. Проверьте подключение к серверу.');
        container.innerHTML = `
            <div class="text-center py-4 text-danger">
                <i class="bi bi-exclamation-triangle fs-1 mb-3"></i>
                <p>Ошибка загрузки продуктов</p>
                <button class="btn btn-outline-danger" onclick="loadProducts()">Попробовать снова</button>
            </div>
        `;
        container.style.display = 'block';
    } finally {
        loading.style.display = 'none';
        refreshBtn.disabled = false;
    }
}

function renderCategoryBadge(product) {
    const rawId = product?.categoryId ?? (product?.category && product.category.id);
    if (rawId === null || rawId === undefined || rawId === '') {
        return '<span class="text-muted small">?</span>';
    }

    const categoryId = Number(rawId);
    const normalizedId = Number.isFinite(categoryId) ? categoryId : rawId;
    const cachedCategory = Array.isArray(categoriesCache)
        ? categoriesCache.find(category => Number(category.id) === categoryId)
        : undefined;

    if (cachedCategory) {
        return `<span class="badge badge-modern bg-info">${cachedCategory.category} (ID: ${cachedCategory.id})</span>`;
    }

    if (product?.category?.category) {
        return `<span class="badge badge-modern bg-info">${product.category.category} (ID: ${normalizedId})</span>`;
    }

    return `<span class="badge badge-modern bg-secondary">ID: ${normalizedId}</span>`;
}

// Отображение списка продуктов
function displayProducts(products) {
    const container = document.getElementById('productsContainer');
    if (!container) return;
    
    if (products.length === 0) {
        container.innerHTML = `
            <div class="text-center py-4 text-muted">
                <i class="bi bi-box-seam fs-1 mb-3"></i>
                <p>Продукты не найдены</p>
                <small>Добавьте первый продукт в системе</small>
            </div>
        `;
        container.style.display = 'block';
        return;
    }
    
    // Создаем современную таблицу продуктов с чекбоксами
    const tableHtml = `
        <div class="table-responsive">
            <table class="table table-modern">
                <thead>
                    <tr>
                        <th width="50" class="text-center">
                            <input type="checkbox" id="selectAllCheckbox" class="form-check-input">
                        </th>
                        <th width="80">ID</th>
                        <th width="120">???????</th>
                        <th>????????</th>
                        <th>????????</th>
                        <th width="140">?????????</th>
                        <th width="100">??????</th>
                        <th width="120">????</th>
                        <th width="100" class="text-center">????????</th>
                    </tr>
                </thead>
                <tbody>
                    ${products.map(product => {
                        const shortDescription = product.description ? (product.description.length > 40 ? product.description.substring(0, 40) + '...' : product.description) : '?';
                        const categoryBadge = renderCategoryBadge(product);
                        const isActive = (product.active ?? product.isActive ?? false);
                        const statusBadge = isActive
                            ? '<span class="badge badge-modern bg-success"><i class="bi bi-check-circle me-1"></i>???????</span>'
                            : '<span class="badge badge-modern bg-secondary"><i class="bi bi-x-circle me-1"></i>?????????</span>';
                        return `
                        <tr>
                            <td class="text-center">
                                <input type="checkbox" class="form-check-input product-checkbox" data-product-id="${product.id}">
                            </td>
                            <td>
                                <span class="badge badge-modern bg-secondary">${product.id || '?'}</span>
                            </td>
                            <td>
                                <code class="text-primary fw-semibold">${product.article || '?'}</code>
                            </td>
                            <td>
                                <strong class="text-dark">${product.name || '?'}</strong>
                            </td>
                            <td>
                                <span class="text-muted small">
                                    ${shortDescription}
                                </span>
                            </td>
                            <td>
                                ${categoryBadge}
                            </td>
                            <td>
                                ${statusBadge}
                            </td>
                            <td>
                                <small class="text-muted">
                                    ${product.createdAt ? new Date(product.createdAt).toLocaleDateString('ru-RU') : '?'}
                                </small>
                            </td>
                            <td class="text-center">
                                <div class="btn-group btn-group-sm" role="group">
                                    <button type="button" class="btn btn-outline-primary btn-action edit-product-btn" 
                                            data-product-id="${product.id}" title="?????????????">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <button type="button" class="btn btn-outline-danger btn-action delete-product-btn" 
                                            data-product-id="${product.id}" title="???????">
                                        <i class="bi bi-trash"></i>
                                    </button>
                                </div>
                            </td>
                        </tr>
                    `;
                    }).join('')}
                </tbody>
            </table>
        </div>
        <div class="p-3 bg-light border-top">
            <div class="d-flex justify-content-between align-items-center">
                <small class="text-muted">
                    <i class="bi bi-info-circle me-1"></i>
                    Всего продуктов: <strong class="text-primary">${products.length}</strong>
                </small>
                <small class="text-muted">
                    <i class="bi bi-clock me-1"></i>
                    Обновлено: ${new Date().toLocaleTimeString('ru-RU')}
                </small>
            </div>
        </div>
    `;
    
    container.innerHTML = tableHtml;
    container.style.display = 'block';
    
    // Добавляем обработчики событий для чекбоксов и кнопок
    setupProductTableHandlers();
    
    // Добавляем анимацию появления
    container.style.opacity = '0';
    setTimeout(() => {
        container.style.opacity = '1';
    }, 100);
}

// Настройка обработчиков для таблицы продуктов
function setupProductTableHandlers() {
    // Обработчик для чекбокса "Выбрать все"
    const selectAllCheckbox = document.getElementById('selectAllCheckbox');
    const productCheckboxes = document.querySelectorAll('.product-checkbox');
    const deleteSelectedBtn = document.getElementById('deleteSelectedBtn');
    
    if (selectAllCheckbox) {
        selectAllCheckbox.addEventListener('change', function() {
            productCheckboxes.forEach(checkbox => {
                checkbox.checked = this.checked;
            });
            updateDeleteButtonState();
        });
    }
    
    // Обработчики для индивидуальных чекбоксов продуктов
    productCheckboxes.forEach(checkbox => {
        checkbox.addEventListener('change', function() {
            updateDeleteButtonState();
            updateSelectAllCheckbox();
        });
    });
    
    // Обработчики для кнопок редактирования
    const editButtons = document.querySelectorAll('.edit-product-btn');
    editButtons.forEach(button => {
        button.addEventListener('click', function() {
            const productId = this.getAttribute('data-product-id');
            editProduct(productId);
        });
    });
    
    // Обработчики для кнопок удаления отдельных продуктов
    const deleteButtons = document.querySelectorAll('.delete-product-btn');
    deleteButtons.forEach(button => {
        button.addEventListener('click', function() {
            const productId = this.getAttribute('data-product-id');
            deleteSingleProduct(productId);
        });
    });
}

// Обновление состояния кнопки удаления выбранных
function updateDeleteButtonState() {
    const deleteSelectedBtn = document.getElementById('deleteSelectedBtn');
    const selectedCheckboxes = document.querySelectorAll('.product-checkbox:checked');
    
    if (deleteSelectedBtn) {
        deleteSelectedBtn.disabled = selectedCheckboxes.length === 0;
        deleteSelectedBtn.textContent = selectedCheckboxes.length > 0 
            ? `Удалить выбранные (${selectedCheckboxes.length})` 
            : 'Удалить выбранные';
    }
}

// Обновление состояния чекбокса "Выбрать все"
function updateSelectAllCheckbox() {
    const selectAllCheckbox = document.getElementById('selectAllCheckbox');
    const productCheckboxes = document.querySelectorAll('.product-checkbox');
    const checkedCheckboxes = document.querySelectorAll('.product-checkbox:checked');
    
    if (selectAllCheckbox && productCheckboxes.length > 0) {
        selectAllCheckbox.checked = checkedCheckboxes.length === productCheckboxes.length;
        selectAllCheckbox.indeterminate = checkedCheckboxes.length > 0 && checkedCheckboxes.length < productCheckboxes.length;
    }
}

// Редактирование продукта
async function editProduct(productId) {
    try {
        // Получаем все продукты и находим нужный по ID
        const response = await fetch('/admin/getAllProducts');
        if (!response.ok) {
            throw new Error('Ошибка загрузки продуктов');
        }
        const products = await response.json();
        const product = products.find(p => p.id == productId);
        
        if (!product) {
            throw new Error('Продукт не найден');
        }
        
        // Заполняем форму данными продукта
        document.getElementById('productId').value = product.id;
        document.getElementById('article').value = product.article || '';
        document.getElementById('productName').value = product.name || '';
        document.getElementById('productDescription').value = product.description || '';
        document.getElementById('active').checked = product.active;
        
        // Устанавливаем категорию (сначала убеждаемся, что список категорий загружен)
        await loadCategories(false);
        
        // Устанавливаем категорию после загрузки
        const categorySelect = document.getElementById('categorySelect');
        if (product.category && product.category.id) {
            categorySelect.value = product.category.id;
            console.log('Категория установлена:', product.category.category, 'ID:', product.category.id);
        }
        
        // Обновляем кнопку и заголовок формы
        const submitBtn = document.getElementById('submitProductBtn');
        const submitLabel = submitBtn.querySelector('.submit-label');
        submitLabel.innerHTML = '<i class="bi bi-check-lg me-1"></i>Сохранить изменения';
        
        const formTitle = document.getElementById('formTitle');
        formTitle.textContent = 'Редактировать продукт';
        
        const cancelBtn = document.getElementById('cancelEditBtn');
        cancelBtn.style.display = 'inline-block';
        
        // Прокручиваем к форме
        document.getElementById('productForm').scrollIntoView({ behavior: 'smooth' });
        
    } catch (error) {
        console.error('Ошибка загрузки продукта:', error);
        showAlert('resultProduct', 'danger', 'Не удалось загрузить данные продукта для редактирования.');
    }
}

// Удаление одного продукта
async function deleteSingleProduct(productId) {
    if (!confirm('Вы уверены, что хотите удалить этот продукт?')) {
        return;
    }
    
    try {
        const headers = { 'Content-Type': 'application/json' };
        const csrf = getCsrf();
        if (csrf) headers[csrf.header] = csrf.token;
        
        // Отправляем POST-запрос с телом, содержащим ID продукта
        const response = await fetch('/admin/deleteProduct', {
            method: 'POST',
            headers,
            body: JSON.stringify({ id: productId })
        });
        
        if (!response.ok) {
            throw new Error('Ошибка удаления продукта');
        }
        
        showAlert('resultProducts', 'success', 'Продукт успешно удален.');
        loadProducts(); // Перезагружаем список
        
    } catch (error) {
        console.error('Ошибка удаления продукта:', error);
        showAlert('resultProducts', 'danger', 'Не удалось удалить продукт.');
    }
}

// Массовое удаление выбранных продуктов
async function deleteSelectedProducts() {
    const selectedCheckboxes = document.querySelectorAll('.product-checkbox:checked');
    const productIds = Array.from(selectedCheckboxes).map(cb => cb.getAttribute('data-product-id'));
    
    if (productIds.length === 0) {
        showAlert('resultProducts', 'warning', 'Выберите продукты для удаления.');
        return;
    }
    
    if (!confirm(`Вы уверены, что хотите удалить ${productIds.length} выбранных продуктов?`)) {
        return;
    }
    
    try {
        const headers = { 'Content-Type': 'application/json' };
        const csrf = getCsrf();
        if (csrf) headers[csrf.header] = csrf.token;
        
        // Создаем массив объектов ProductDTO с ID
        const productList = productIds.map(id => ({ id: parseInt(id) }));
        
        const response = await fetch('/admin/deleteProductList', {
            method: 'POST',
            headers,
            body: JSON.stringify(productList)
        });
        
        if (!response.ok) {
            throw new Error('Ошибка массового удаления продуктов');
        }
        
        showAlert('resultProducts', 'success', `Успешно удалено ${productIds.length} продуктов.`);
        loadProducts(); // Перезагружаем список
        
    } catch (error) {
        console.error('Ошибка массового удаления:', error);
        showAlert('resultProducts', 'danger', 'Не удалось удалить выбранные продукты.');
    }
}

// Инициализация при загрузке страницы
document.addEventListener('DOMContentLoaded', function() {
    // Загружаем категории при загрузке страницы
    loadCategories();
    
    // Добавляем обработчики кликов для пунктов меню
    const menuItems = document.querySelectorAll('.menu-item');
    menuItems.forEach(item => {
        item.addEventListener('click', function(e) {
            e.preventDefault();
            const sectionId = this.getAttribute('data-section');
            if (sectionId) {
                switchSection(sectionId);
            }
        });
        
        // Добавляем эффект нажатия
        item.addEventListener('mousedown', function() {
            this.style.transform = 'scale(0.98)';
        });
        
        item.addEventListener('mouseup', function() {
            this.style.transform = '';
        });
        
        item.addEventListener('mouseleave', function() {
            this.style.transform = '';
        });
    });
    
    // Добавляем обработчик для анимации стрелки в заголовке меню
    const menuHeaderBtn = document.querySelector('.menu-header-btn');
    if (menuHeaderBtn) {
        menuHeaderBtn.addEventListener('click', function() {
            const icon = this.querySelector('i:last-child');
            if (icon) {
                setTimeout(() => {
                    if (this.getAttribute('aria-expanded') === 'true') {
                        icon.style.transform = 'rotate(180deg)';
                    } else {
                        icon.style.transform = 'rotate(0deg)';
                    }
                }, 10);
            }
        });
    }
    
    // Добавляем обработчик для кнопки обновления списка продуктов
    const refreshProductsBtn = document.getElementById('refreshProductsBtn');
    if (refreshProductsBtn) {
        refreshProductsBtn.addEventListener('click', function() {
            loadProducts();
        });
    }
    
    // Добавляем обработчик для кнопки "Выбрать все"
    const selectAllBtn = document.getElementById('selectAllBtn');
    if (selectAllBtn) {
        selectAllBtn.addEventListener('click', function() {
            const selectAllCheckbox = document.getElementById('selectAllCheckbox');
            if (selectAllCheckbox) {
                selectAllCheckbox.checked = !selectAllCheckbox.checked;
                selectAllCheckbox.dispatchEvent(new Event('change'));
            }
        });
    }
    
    // Добавляем обработчик для кнопки массового удаления
    const deleteSelectedBtn = document.getElementById('deleteSelectedBtn');
    if (deleteSelectedBtn) {
        deleteSelectedBtn.addEventListener('click', function() {
            deleteSelectedProducts();
        });
    }
    
    // Устанавливаем первую секцию как активную по умолчанию
    switchSection('add-category');
});
