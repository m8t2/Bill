package org.example.billing.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.ItemCategoryDTO;
import org.example.billing.Entity.ItemCategoryEntity;
import org.example.billing.Repository.ItemCategoryRepository;
import org.example.billing.Service.ItemCategoryService;
import org.example.billing.Mapper.ItemCategoryManualMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemCategoryImpl implements ItemCategoryService {

    private final ItemCategoryRepository itemCategoryRepository;
    private final ItemCategoryManualMapper itemCategoryManualMapper;

    @Override
    public ItemCategoryDTO getItemCategoryById(Long id) {
        ItemCategoryEntity itemCategoryEntity = itemCategoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Категории с id " + id + " не существует"));
        return itemCategoryManualMapper.toDTO(itemCategoryEntity);
    }

    @Override
    public ItemCategoryDTO addItemCategory(ItemCategoryDTO itemCategory) {
        final ItemCategoryEntity result = itemCategoryRepository.save(itemCategoryManualMapper.toEntity(itemCategory));
        return itemCategoryManualMapper.toDTO(result);
    }

    @Override
    public ItemCategoryDTO updateItemCategory(ItemCategoryDTO itemCategory) {
        if (itemCategory.getId() == null) {
            throw new IllegalArgumentException("Id не должно быть null");
        }
        ItemCategoryEntity entity = itemCategoryRepository.findById(itemCategory.getId())
                .orElseThrow(() -> new IllegalArgumentException("Сущности с id " + itemCategory.getId() +
                        " не существует"));
        itemCategoryManualMapper.updateEntityFromDTO(itemCategory, entity);
        return itemCategoryManualMapper.toDTO(entity);
    }

    @Override
    public List<ItemCategoryDTO> getItemCategories() {
        return itemCategoryManualMapper.toDTOList(itemCategoryRepository.findAll());
    }

    @Override
    public void deleteItemCategory(Long id) {
        itemCategoryRepository.deleteById(id);
    }
}
