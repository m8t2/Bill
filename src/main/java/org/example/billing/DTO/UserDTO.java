package org.example.billing.DTO;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@ToString
public class UserDTO {

    private Long id;

    private String firstName;

    private String lastName;

    private LocalDate birthday;

    private String email;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}