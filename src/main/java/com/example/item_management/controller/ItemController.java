package com.example.item_management.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.item_management.dto.ItemUpdateDto;
import com.example.item_management.dto.UpdateResponseDto;
import com.example.item_management.service.ItemService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {
    private final ItemService itemService;

    @GetMapping("/")
    public String index(Model model, @RequestParam(name = "page", defaultValue = "1") int page){
        List<ItemUpdateDto> itemUpdateDtos = itemService.selectItems(page);
        model.addAttribute("itemList",itemUpdateDtos);
        model.addAttribute("page",page);
        return "item_list";
    }

    @PostMapping("/update")
    @ResponseBody
    public UpdateResponseDto update(@RequestBody List<ItemUpdateDto> dtoList) {
        UpdateResponseDto updateResponseDto = itemService.updateItemsWithValidation(dtoList);
        return updateResponseDto;
    }
}
