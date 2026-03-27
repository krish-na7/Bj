package com.example.userservice.controller;

import com.example.userservice.dto.*;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;

@Controller
@RequestMapping("/card")
public class CardController {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${card.service.url}")
    private String cardServiceUrl;

    /* Open Create Card Page */

    @GetMapping("/create")
    public String createCardPage(){

        return "create_card";

    }

    /* Create Card */

//    @PostMapping("/create")
//    public String createCard(
//
//            @RequestParam String accountNumber,
//
//            @RequestParam String cardType,
//
//            HttpSession session,
//
//            Model model){
//
//        Long userId =
//                (Long) session.getAttribute("userId");
//
//        CreateCardRequest request =
//                new CreateCardRequest();
//
//        request.setAccountNumber(accountNumber);
//        request.setCardType(cardType);
//        request.setUserId(userId);
//
//        String url =
//                cardServiceUrl +
//                        "/cards/create";
//
//        try {
//
//            restTemplate.postForObject(
//                    url,
//                    request,
//                    CardDto.class
//            );
//
//        }
//        catch(Exception e){
//
//            model.addAttribute(
//                    "error",
//                    "Invalid account number or card already exists"
//            );
//
//            return "create_card";
//
//        }
//
//        return "redirect:/dashboard";
//
//    }
@PostMapping("/create")
public String createCard(

        @RequestParam String accountNumber,

        @RequestParam String cardType,

        HttpSession session,

        Model model){

    Long userId =
            (Long) session.getAttribute("userId");

    /* Get JWT */

    String token =
            (String) session.getAttribute("token");

    /* Prepare Request */

    CreateCardRequest request =
            new CreateCardRequest();

    request.setAccountNumber(accountNumber);
    request.setCardType(cardType);
    request.setUserId(userId);

    String url =
            cardServiceUrl +
                    "/cards/create";

    /* Add JWT Header */

    HttpHeaders headers =
            new HttpHeaders();

    headers.set(
            "Authorization",
            "Bearer " + token
    );

    headers.set(
            "Content-Type",
            "application/json"
    );

    HttpEntity<CreateCardRequest> entity =
            new HttpEntity<>(request, headers);

    try {

        restTemplate.exchange(

                url,

                HttpMethod.POST,

                entity,

                CardDto.class

        );

    }
    catch(Exception e){

        e.printStackTrace();

        model.addAttribute(
                "error",
                "Invalid account number or card already exists"
        );

        return "create_card";

    }

    return "redirect:/dashboard";

}

}