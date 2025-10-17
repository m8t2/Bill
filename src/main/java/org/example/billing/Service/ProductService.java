package org.example.billing.Service;

import org.example.billing.DTO.ProductDTO;

import java.util.List;

public interface ProductService {

    ProductDTO createProduct(ProductDTO product);
    ProductDTO updateProduct(ProductDTO product);
    ProductDTO getProduct(Long productId);
    List<ProductDTO> getAllProducts();
    void deleteProduct(Long productId);
    void deleteProducts(List<Long> productIds);
}
