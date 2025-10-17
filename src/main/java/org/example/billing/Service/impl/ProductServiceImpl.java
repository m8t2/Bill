package org.example.billing.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.ProductDTO;
import org.example.billing.Entity.ItemCategoryEntity;
import org.example.billing.Entity.ProductEntity;
import org.example.billing.Repository.ItemCategoryRepository;
import org.example.billing.Repository.ProductRepository;
import org.example.billing.Service.ProductService;
import org.example.billing.Mapper.ProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final ItemCategoryRepository categoryRepository;


    @Override
    @Transactional
    public ProductDTO createProduct(ProductDTO product) {
        if (product.getCategoryId() == null) {
            throw new IllegalArgumentException("categoryId must not be null");
        }
        ProductEntity entity = productMapper.toEntity(product);

        ItemCategoryEntity category = categoryRepository.findById(product.getCategoryId())
            .orElseThrow(() -> new IllegalArgumentException("Category " + product.getCategoryId() + " not found"));
         entity.setCategory(category);

        return productMapper.toDTO(productRepository.save(entity));
    }

    @Override
    @Transactional
    public ProductDTO updateProduct(ProductDTO product) {
        if (product.getId() == null) {
            throw new IllegalArgumentException("Product id must not be null");
        }

        ProductEntity entity = productRepository.findById(product.getId())
                .orElseThrow(() -> new IllegalArgumentException("Product with id " + product.getId() +
                        " does not exist"));

        productMapper.updateEntityFromDto(product, entity);

        if (product.getCategoryId() != null) {
            entity.setCategory(categoryRepository.getReferenceById(product.getCategoryId()));
        }

        return productMapper.toDTO(productRepository.save(entity));
    }

    @Override
    public ProductDTO getProduct(Long productId) {
        return productRepository.findById(productId)
                .map(productMapper::toDTO)
                .orElseThrow(() -> new IllegalArgumentException("Product with id " + productId + "not found"));
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }

    @Override
    public void deleteProducts(List<Long> productIds) {
        productRepository.deleteAllById(productIds);
    }
}
