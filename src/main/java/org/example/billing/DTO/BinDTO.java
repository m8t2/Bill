package org.example.billing.DTO;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.billing.Entity.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@RequiredArgsConstructor
public class BinDTO {
    private Long id;
    private UserDTO user;
    private LocalDateTime dateCreated;
    private OrderStatus orderStatus;
}
