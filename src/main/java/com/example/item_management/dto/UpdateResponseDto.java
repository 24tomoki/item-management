package com.example.item_management.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class UpdateResponseDto {

    //成功件数
    private int successCount;

    //エラー行のリスト
    private List<RowError> errors = new ArrayList<>();

    //エラーを追加しやすくするための便利メソッド
    public void addError(Long id, List<String>message){
        this.errors.add(new RowError(id,message));
    }

    //一行分のエラー情報を保持するクラス
    @Data
    public static class RowError{
        private Long id;
        private List<String> message;

        public RowError(Long id, List<String> message){
            this.id = id;
            this.message = message;
        }
    }

}
