package com.example.item_management.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.item_management.dto.ItemUpdateDto;

@Mapper
public interface ItemMapper {

    //一覧取得用
    public List<ItemUpdateDto> selectItems(@Param("offset")int offset, @Param("limit")int limit);

    //1件更新用
    public int updateItem(ItemUpdateDto itemUpdateDto);

}
