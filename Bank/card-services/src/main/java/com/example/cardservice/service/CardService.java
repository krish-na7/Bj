//package com.example.cardservice.service;
//
//import com.example.cardservice.dto.CreateCardDto;
//import com.example.cardservice.entity.Card;
//import com.example.cardservice.repository.CardRepository;
//import com.example.cardservice.util.CardGenerator;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.beans.factory.annotation.Value;
//
//import org.springframework.stereotype.Service;
//
//import org.springframework.web.client.RestTemplate;
//
//@Service
//public class CardService {
//
//    @Autowired
//    private CardRepository repository;
//
//    @Autowired
//    private RestTemplate restTemplate;
//
//    @Value("${account.service.url}")
//    private String accountServiceUrl;
//
//    public Card createCard(
//            CreateCardDto dto){
//
//        /* Check if card already exists */
//
//        if(repository
//                .findByAccountNumber(
//                        dto.getAccountNumber())
//                .isPresent()){
//
//            throw new RuntimeException(
//                    "Card already exists for this account"
//            );
//
//        }
//
//        /* Check Account Exists */
//
//        String url =
//                accountServiceUrl +
//                        "/accounts/" +
//                        dto.getAccountNumber();
//
//        try {
//
//            restTemplate.getForObject(
//                    url,
//                    Object.class
//            );
//
//        }
//        catch(Exception e){
//
//            throw new RuntimeException(
//                    "Account does not exist"
//            );
//
//        }
//
//        /* Create Card */
//
//        Card card = new Card();
//
//        card.setAccountNumber(
//                dto.getAccountNumber()
//        );
//
//        card.setCardType(
//                dto.getCardType()
//        );
//
//        card.setUserId(
//                dto.getUserId()
//        );
//
//        card.setCardNumber(
//                CardGenerator.generateCardNumber()
//        );
//
//        card.setCvv(
//                CardGenerator.generateCVV()
//        );
//
//        card.setExpiryDate(
//                CardGenerator.generateExpiry()
//        );
//
//        return repository.save(card);
//
//    }
//
//    public Card getCardByAccount(
//            String accountNumber){
//
//        return repository
//                .findByAccountNumber(accountNumber)
//                .orElse(null);
//
//    }
//
//}
//package com.example.cardservice.service;
//
//import com.example.cardservice.dto.CreateCardDto;
//import com.example.cardservice.entity.Card;
//import com.example.cardservice.repository.CardRepository;
//import com.example.cardservice.util.CardGenerator;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
///* NEW IMPORTS */
//
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpMethod;
//
//import org.springframework.web.context.request.RequestContextHolder;
//import org.springframework.web.context.request.ServletRequestAttributes;
//
//@Service
//public class CardService {
//
//    @Autowired
//    private CardRepository repository;
//
//    @Autowired
//    private RestTemplate restTemplate;
//
//    @Value("${account.service.url}")
//    private String accountServiceUrl;
//
//    public Card createCard(
//            CreateCardDto dto,
//            String token){
//
//        /* Check if card already exists */
//
//        if(repository
//                .findByAccountNumber(
//                        dto.getAccountNumber())
//                .isPresent()){
//
//            throw new RuntimeException(
//                    "Card already exists for this account"
//            );
//
//        }
//
//        /* Check Account Exists */
//
//        String url =
//                accountServiceUrl +
//                        "/accounts/" +
//                        dto.getAccountNumber();
//
//        try {
//
//            /* Get JWT from incoming request */
//
//            ServletRequestAttributes attr =
//                    (ServletRequestAttributes)
//                            RequestContextHolder
//                                    .currentRequestAttributes();
//
//            String header =
//                    attr
//                            .getRequest()
//                            .getHeader("Authorization");
//
//            /* Add JWT Header */
//
//            HttpHeaders headers =
//                    new HttpHeaders();
//
//            headers.set(
//                    "Authorization",
//                    header
//            );
//
//            HttpEntity<String> entity =
//                    new HttpEntity<>(headers);
//
//            /* Call Account Service WITH JWT */
//
//            restTemplate.exchange(
//
//                    url,
//
//                    HttpMethod.GET,
//
//                    entity,
//
//                    Object.class
//
//            );
//
//        }
//        catch(Exception e){
//
//            e.printStackTrace();   // VERY IMPORTANT
//
//            throw new RuntimeException(
//                    "Account validation failed"
//            );
//
//        }
//
//        /* Create Card */
//
//        Card card = new Card();
//
//        card.setAccountNumber(
//                dto.getAccountNumber()
//        );
//
//        card.setCardType(
//                dto.getCardType()
//        );
//
//        card.setUserId(
//                dto.getUserId()
//        );
//
//        card.setCardNumber(
//                CardGenerator.generateCardNumber()
//        );
//
//        card.setCvv(
//                CardGenerator.generateCVV()
//        );
//
//        card.setExpiryDate(
//                CardGenerator.generateExpiry()
//        );
//
//        return repository.save(card);
//
//    }
//
//    public Card getCardByAccount(
//            String accountNumber){
//
//        return repository
//                .findByAccountNumber(accountNumber)
//                .orElse(null);
//
//    }
//
//}
package com.example.cardservice.service;

import com.example.cardservice.dto.CreateCardDto;
import com.example.cardservice.entity.Card;
import com.example.cardservice.repository.CardRepository;
import com.example.cardservice.util.CardGenerator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/* Required Imports */

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;

@Service
public class CardService {

    @Autowired
    private CardRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${account.service.url}")
    private String accountServiceUrl;

    public Card createCard(
            CreateCardDto dto,
            String token){

        /* Check if card already exists */

        if(repository
                .findByAccountNumber(
                        dto.getAccountNumber())
                .isPresent()){

            throw new RuntimeException(
                    "Card already exists for this account"
            );

        }

        /* Check Account Exists */

        String url =
                accountServiceUrl +
                        "/accounts/" +
                        dto.getAccountNumber();

        try {

            /* Use JWT token passed from controller */

            HttpHeaders headers =
                    new HttpHeaders();

            headers.set(
                    "Authorization",
                    token
            );

            HttpEntity<String> entity =
                    new HttpEntity<>(headers);

            /* Call Account Service WITH JWT */

            restTemplate.exchange(

                    url,

                    HttpMethod.GET,

                    entity,

                    Object.class

            );

        }
        catch(Exception e){

            e.printStackTrace();

            throw new RuntimeException(
                    "Account validation failed"
            );

        }

        /* Create Card */

        Card card = new Card();

        card.setAccountNumber(
                dto.getAccountNumber()
        );

        card.setCardType(
                dto.getCardType()
        );

        card.setUserId(
                dto.getUserId()
        );

        card.setCardNumber(
                CardGenerator.generateCardNumber()
        );

        card.setCvv(
                CardGenerator.generateCVV()
        );

        card.setExpiryDate(
                CardGenerator.generateExpiry()
        );

        return repository.save(card);

    }

    public Card getCardByAccount(
            String accountNumber){

        return repository
                .findByAccountNumber(accountNumber)
                .orElse(null);

    }

}