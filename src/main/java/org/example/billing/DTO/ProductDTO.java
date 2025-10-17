package org.example.billing.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@RequiredArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long id;
    private String article;
    private String name;
    private String description;
    private Long categoryId;
    private boolean isActive;
}
