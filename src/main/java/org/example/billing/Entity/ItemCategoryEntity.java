package org.example.billing.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "item_category")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ItemCategoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "category", length = 50, nullable = false, unique = true)
    private String category;

    @Column(length = 500, nullable = false)
    private String description;

    @OneToMany(mappedBy = "itemCategory", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY,orphanRemoval = true )
    private List<ItemEntity> items;
}
