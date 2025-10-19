package org.example.billing.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class ItemDTO {

    @Positive(message = "ID предмета не может быть отрицательным")
    private Long id;

    @NotNull(message = "Количество предметов обязательно для указания")
    @Positive(message = "Количество предметов должно быть положительным")
    private Long quantity;

    @NotNull(message = "ID корзины обязательно для указания")
    @Positive(message = "ID корзины должен быть положительным")
    private Long bin_id;

    @NotNull(message = "ID номенклатуры товара обязательно для указания")
    @Positive(message = "ID номенклатуры товара должен быть положительным")
    private Long product_id;

}
