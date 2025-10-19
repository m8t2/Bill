package org.example.billing.Mapper;

import org.example.billing.DTO.ItemDTO;
import org.example.billing.Entity.BinEntity;
import org.example.billing.Entity.ItemEntity;
import org.example.billing.Entity.ProductEntity;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ItemMapperTest {

    @Test
    void toDTO() {
        ItemMapper itemMapper = new ItemMapperImpl();

        ItemEntity itemEntity = new ItemEntity();
        itemEntity.setId(1L);
        itemEntity.setQuantity(10L);

        BinEntity binEntity = new BinEntity();
        binEntity.setId(1L);
        itemEntity.setBin(binEntity);

        ProductEntity productEntity = new ProductEntity();
        productEntity.setId(1L);
        itemEntity.setProduct(productEntity);

        ItemDTO result = itemMapper.toDTO(itemEntity);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getQuantity()).isEqualTo(10L);
        assertThat(result.getProduct_id()).isEqualTo(1L);
        assertThat(result.getBin_id()).isEqualTo(1L);

    }

    @Test
    void toEntity() {

        ItemMapper itemMapper = new ItemMapperImpl();

        ItemDTO itemDTO = new ItemDTO();
        itemDTO.setId(1L);
        itemDTO.setQuantity(10L);
        itemDTO.setProduct_id(1L);
        itemDTO.setBin_id(1L);

        ItemEntity itemEntity = itemMapper.toEntity(itemDTO);

        assertThat(itemEntity.getId()).isEqualTo(1L);
        assertThat(itemEntity.getQuantity()).isEqualTo(10L);
        assertThat(itemEntity.getProduct().getId()).isEqualTo(1L);
        assertThat(itemEntity.getBin().getId()).isEqualTo(1L);
    }

    @Test
    void updateEntityFromDTO() {
        ItemMapper itemMapper = new ItemMapperImpl();

        ItemDTO itemDTO = new ItemDTO();
        itemDTO.setId(1L);
        itemDTO.setQuantity(10L);
        itemDTO.setProduct_id(1L);
        itemDTO.setBin_id(1L);

        ItemEntity itemEntity = itemMapper.toEntity(itemDTO);

        assertThat(itemEntity.getId()).isEqualTo(1L);
        assertThat(itemEntity.getQuantity()).isEqualTo(10L);
        assertThat(itemEntity.getProduct().getId()).isEqualTo(1L);
        assertThat(itemEntity.getBin().getId()).isEqualTo(1L);
    }
}