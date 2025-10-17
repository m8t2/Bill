package org.example.billing.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.ItemDTO;
import org.example.billing.Entity.ItemEntity;
import org.example.billing.Mapper.ItemMapper;
import org.example.billing.Repository.ItemRepository;
import org.example.billing.Repository.UserRepository;
import org.example.billing.Service.ItemService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;
    private final UserRepository userRepository;

    @Override
    public ItemDTO getItem(Long id) {
        return itemMapper.toDTO(itemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item with id " + id + " not found")));
    }

    @Override
    public List<ItemDTO> getItems() {
        return List.of();
    }

    @Override
    public ItemDTO addItem(ItemDTO item) {
        if (itemRepository.existsById(item.getId())) {
            throw new IllegalArgumentException("Item with id " + item.getId() + " already exists");
        }

        ItemEntity itemEntity = itemMapper.toEntity(item);
        itemRepository.save(itemEntity);

        return itemMapper.toDTO(itemEntity);
    }

    @Override
    public void deleteItem(Long id) {
        userRepository.findById(id).ifPresentOrElse(userRepository::delete, () -> {
            throw new IllegalArgumentException("User with id " + id + " not found");
        });
    }

    @Override
    public ItemDTO updateItem(ItemDTO item) {
        return null;
    }
}
