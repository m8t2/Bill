package org.example.billing.Repository;

import org.example.billing.Entity.BinEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BinRepository extends JpaRepository<BinEntity, Long> {
}
