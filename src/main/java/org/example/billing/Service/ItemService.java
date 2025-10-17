package org.example.billing.Service;

import org.example.billing.DTO.ItemDTO;

import java.util.List;

public interface ItemService {

    ItemDTO getItem(Long id);

    List<ItemDTO> getItems();

    ItemDTO addItem(ItemDTO item);

    void deleteItem(Long id);

    ItemDTO updateItem(ItemDTO item);

}
