package com.example.item_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemUpdateDto {
    //自動裁判ID
    private Long id;

    //商品名
    @NotBlank(message = "商品名は必須です")
    private String itemName;

    //商品番号
    @NotBlank(message = "商品番号は必須です")
    private String itemNumber;

    //商品説明
    @NotBlank(message = "商品説明は必須です")
    @Size(max = 100)
    private String itemDescription;

    //商品存在有無
    private Boolean isAvailable; 

    //賞味期限
    @NotBlank(message = "消費期限は必須です")
    private String expirationDate;

}
