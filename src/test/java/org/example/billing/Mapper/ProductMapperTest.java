//package org.example.billing.Mapper;
//
//import org.example.billing.DTO.ProductDTO;
//import org.example.billing.Entity.ItemCategoryEntity;
//import org.example.billing.Entity.ProductEntity;
//import org.mapstruct.factory.Mappers;
//
//import java.util.Collections;
//
//class ProductMapperTest {
//
//    private final ProductMapper productMapper = Mappers.getMapper(ProductMapper.class);
//
//    private final ItemCategoryEntity itemCategoryEntity =
//            new ItemCategoryEntity(1L, "Molochnaya produkcia", "ololo", Collections.emptyList());
//
//    private final ProductEntity productEntity =
//            new ProductEntity(1L, "S123", "Moloko", "Svejee moloko", itemCategoryEntity, true);
//
//    private final ProductDTO productDTO =
//            new ProductDTO(1L, "S123", "Moloko", "Svejee moloko", 1L, true);

//    @Test
//    @DisplayName("Entity -> DTO")
//    void toDTO() {
//        ProductDTO result = productMapper.toDTO(productEntity);
//
//        assertNotNull(result, "Mapper вернул null для Entity -> DTO");
//        assertAll(
//                () -> assertEquals(productEntity.getId(), result.getId()),
//                () -> assertEquals(productEntity.getArticle(), result.getArticle()),
//                () -> assertEquals(productEntity.getName(), result.getName()),
//                () -> assertEquals(productEntity.getDescription(), result.getDescription()),
//                () -> assertEquals(productEntity.getCategory().getId(), result.getCategoryId()),
//                () -> assertEquals(productEntity.isActive(), result.isActive())
//        );
//    }
//
//    @Test
//    @DisplayName("DTO -> Entity")
//    void toEntity() {
//        ProductEntity result = productMapper.toEntity(productDTO);
//
//        assertNotNull(result, "Mapper вернул null для DTO -> Entity");
//        assertAll(
//                () -> assertEquals(productDTO.getId(), result.getId()),
//                () -> assertEquals(productDTO.getArticle(), result.getArticle()),
//                () -> assertEquals(productDTO.getName(), result.getName()),
//                () -> assertEquals(productDTO.getDescription(), result.getDescription()),
//                () -> {
//                    assertNotNull(result.getCategory(), "Category должна быть смаплена, а не null");
//                    assertEquals(productDTO.getCategoryId(), result.getCategory().getId());
//                },
//                () -> assertEquals(productDTO.isActive(), result.isActive())
//        );
//    }

//    @Test
//    @DisplayName("EntityList -> DtoList")
//    void toDtoList() {
//        List<ProductEntity> source = Collections.singletonList(productEntity);
//
//        List<ProductDTO> result = productMapper.toDtoList(source);
//
//        assertNotNull(result);
//        assertEquals(1, result.size(), "Размер результирующего списка неверен");
//
//        ProductDTO dto = result.get(0);
//        assertAll(
//                () -> assertEquals(productEntity.getId(), dto.getId()),
//                () -> assertEquals(productEntity.getArticle(), dto.getArticle()),
//                () -> assertEquals(productEntity.getName(), dto.getName()),
//                () -> assertEquals(productEntity.getDescription(), dto.getDescription()),
//                () -> assertEquals(productEntity.getCategory().getId(), dto.getCategoryId()),
//                () -> assertEquals(productEntity.isActive(), dto.isActive())
//        );
//    }

//    @Test
//    @DisplayName("DtoList -> EntityList")
//    void toEntityList() {
//        List<ProductDTO> source = Collections.singletonList(productDTO);
//
//        List<ProductEntity> result = productMapper.toEntityList(source);
//
//        assertNotNull(result);
//        assertEquals(1, result.size(), "Размер результирующего списка неверен");
//
//        ProductEntity e = result.get(0);
//        assertAll(
//                () -> assertEquals(productDTO.getId(), e.getId()),
//                () -> assertEquals(productDTO.getArticle(), e.getArticle()),
//                () -> assertEquals(productDTO.getName(), e.getName()),
//                () -> assertEquals(productDTO.getDescription(), e.getDescription()),
//                () -> {
//                    assertNotNull(e.getCategory(), "Category должна быть смаплена, а не null");
//                    assertEquals(productDTO.getCategoryId(), e.getCategory().getId());
//                },
//                () -> assertEquals(productDTO.isActive(), e.isActive())
//        );
//    }
//}
