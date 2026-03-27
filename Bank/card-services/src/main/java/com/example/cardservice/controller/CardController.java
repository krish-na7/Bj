package com.example.cardservice.controller;

import com.example.cardservice.dto.CreateCardDto;
import com.example.cardservice.entity.Card;
import com.example.cardservice.service.CardService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cards")
public class CardController {

    @Autowired
    private CardService service;

//    @PostMapping("/create")
//    public Card createCard(
//            @RequestBody CreateCardDto dto){
//
//        return service.createCard(dto);
//
//    }
@PostMapping("/create")
public Card createCard(

        @RequestBody CreateCardDto dto,

        @RequestHeader("Authorization")
        String token){

    return service.createCard(
            dto,
            token
    );

}

    @GetMapping("/{accountNumber}")
    public Card getCard(

            @PathVariable
            String accountNumber){

        return service
                .getCardByAccount(
                        accountNumber);

    }

}