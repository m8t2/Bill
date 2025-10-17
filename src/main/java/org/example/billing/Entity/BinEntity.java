package org.example.billing.Entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bin")
@Getter
@Setter
public class BinEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn (name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "date_created",nullable = false,updatable = false)
    @CreationTimestamp
    private LocalDateTime dateCreated;

    @Column(name = "order_status", nullable = false)
    @Enumerated(EnumType.STRING)
    @CreationTimestamp
    private OrderStatus orderStatus;

    @OneToMany(mappedBy = "bin",cascade = CascadeType.ALL)
    List<ItemEntity> items = new ArrayList<>();

}
