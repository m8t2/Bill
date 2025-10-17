package org.example.billing.DTO;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.billing.Entity.OrderStatus;

import java.time.LocalDateTime;

@Setter
@Getter
@RequiredArgsConstructor
public class BinDTO {
    private Long id;
    private LocalDateTime dateCreated;
    private OrderStatus orderStatus;
}
