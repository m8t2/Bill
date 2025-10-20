package org.example.billing.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@ToString
public class UserDTO {

    @Positive(message = "ID предмета в корзине не может быть отрицательным")
    private Long id;

    @NotNull(message = "Имя не может быт ьпустым")
    private String firstName;

    @NotNull(message = "Фамилия не может быть пустой")
    private String lastName;

    @NotNull(message = "Дата рождения не может быть пустой")
    private LocalDate birthday;

    @NotNull
    private String email;

    @NotNull
    private LocalDateTime createdAt;

    @NotNull
    private LocalDateTime updatedAt;
}