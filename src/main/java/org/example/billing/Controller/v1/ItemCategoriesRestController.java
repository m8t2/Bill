package org.example.billing.Controller.v1;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.ItemCategoryDTO;
import org.example.billing.Service.ItemCategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/itemCategory")
public class ItemCategoriesRestController {

    private final ItemCategoryService itemCategoryService;

    @PostMapping("/addCategory")
    public ResponseEntity<ItemCategoryDTO> addProductCategory(@Valid @RequestBody ItemCategoryDTO itemCategoryDTO) {
        return ResponseEntity.ok().body(itemCategoryService.addItemCategory(itemCategoryDTO));
    }

    @GetMapping("/getAllCategories")
    public ResponseEntity<List<ItemCategoryDTO>> getAllCategories() {
        return ResponseEntity.ok().body(itemCategoryService.getItemCategories());
    }

    @GetMapping("/categories/get/{id}")
    public ResponseEntity<ItemCategoryDTO> getCategory(@PathVariable Long id) {
        return ResponseEntity.ok().body(itemCategoryService.getItemCategoryById(id));
    }

    @PostMapping("/categories/delete/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        itemCategoryService.deleteItemCategory(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/categories/update")
    public ResponseEntity<Void> updateCategory(@RequestBody ItemCategoryDTO itemCategoryDTO) {
        itemCategoryService.updateItemCategory(itemCategoryDTO);
    return ResponseEntity.noContent().build();
    }
}
