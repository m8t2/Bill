package org.example.billing.Controller.v1;

import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.ProductDTO;
import org.example.billing.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductsRestController {

    private final ProductService productService;

    @GetMapping("/get/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok().body(productService.getProduct(id));
    }

    @PostMapping("/add")
    public ResponseEntity<ProductDTO> addProduct(@RequestBody ProductDTO product) {
        return ResponseEntity.ok().body(productService.createProduct(product));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ProductDTO> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getall")
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return ResponseEntity.ok().body(productService.getAllProducts());
    }

    @PostMapping("/deleteList")
    public ResponseEntity<Void> deleteProductList(@RequestBody List<ProductDTO> productList) {
        List<Long> productIdList = productList.stream().map(ProductDTO::getId).collect(Collectors.toList());
        productService.deleteProducts(productIdList);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/update")
    public ResponseEntity<ProductDTO> updateProduct(@RequestBody ProductDTO productDTO) {
        return ResponseEntity.ok().body(productService.updateProduct(productDTO));
    }

}
