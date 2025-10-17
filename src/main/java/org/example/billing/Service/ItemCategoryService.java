package org.example.billing.Service;

import org.example.billing.DTO.ItemCategoryDTO;
import org.example.billing.Entity.ItemCategoryEntity;

import java.util.List;

public interface ItemCategoryService {

    ItemCategoryDTO getItemCategoryById(Long id);

    ItemCategoryDTO addItemCategory(ItemCategoryDTO itemCategory);

    ItemCategoryDTO updateItemCategory(ItemCategoryDTO itemCategory);

    List<ItemCategoryDTO> getItemCategories();

    void deleteItemCategory(Long id);
}
