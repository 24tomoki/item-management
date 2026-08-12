package com.example.item_management.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.item_management.dto.ItemUpdateDto;
import com.example.item_management.dto.UpdateResponseDto;
import com.example.item_management.mapper.ItemMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemMapper itemMapper;

    //一覧検索メソッド
    public List<ItemUpdateDto> selectItems(int page){
        //スキップ件数の計算
        int offset = (page - 1) * 10;
        return itemMapper.selectItems(offset, 10);
    }

    //一括更新&スキップ処理
    public UpdateResponseDto updateItemsWithValidation(List<ItemUpdateDto> dtoList){
        UpdateResponseDto updateResponseDto = new UpdateResponseDto();
        int successCount = 0;
        for(ItemUpdateDto dto : dtoList){
            List<String> errors = new ArrayList<>();
            if(dto.getItemName() == null || dto.getItemName().isEmpty()){
                errors.add("商品名は必須です");
            }
            if(dto.getExpirationDate() == null || dto.getExpirationDate().isEmpty()){
                errors.add("消費期限は必須です");
            }else{
                try{
                    LocalDate conversionDate = LocalDate.parse(dto.getExpirationDate());
                    if(conversionDate.isBefore(LocalDate.now())){
                        errors.add("消費期限は本日以降の日付を入力してください");
                    }
                }catch(DateTimeParseException e){
                    errors.add("消費期限の日付形式が不正です");
                }
            }
            if(!errors.isEmpty()){
                updateResponseDto.addError(dto.getId(), errors);
                continue;
            }else{
                itemMapper.updateItem(dto);
                successCount++;
            }
        }
        updateResponseDto.setSuccessCount(successCount);
        return updateResponseDto;
    }
}
