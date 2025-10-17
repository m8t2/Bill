package org.example.billing.Repository;

import org.example.billing.Entity.ItemCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemCategoryRepository extends JpaRepository<ItemCategoryEntity, Long> {
}
