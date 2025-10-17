package org.example.billing.DTO;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Setter
@Getter
public class ItemCategoryDTO {
    Long id;
    String category;
    String description;
}
