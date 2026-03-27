//package com.example.userservice.controller;
//
//import com.example.userservice.dto.*;
//
//import jakarta.servlet.http.HttpSession;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.beans.factory.annotation.Value;
//
//import org.springframework.stereotype.Controller;
//
//import org.springframework.ui.Model;
//
//import org.springframework.web.bind.annotation.*;
//
//import org.springframework.web.client.RestTemplate;
//
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//
//@Controller
//@RequestMapping("/account")
//public class AccountController {
//
//    @Autowired
//    private RestTemplate restTemplate;
//
//    @Value("${account.service.url}")
//    private String accountServiceUrl;
//
//    @Value("${card.service.url}")
//    private String cardServiceUrl;
//
//    /* Open Create Page */
//
//    @GetMapping("/create")
//    public String createPage(){
//
//        return "create_account";
//
//    }
//
//    /* Create Account */
//
////    @PostMapping("/create")
////    public String createAccount(
////
////            @RequestParam String accountType,
////
////            HttpSession session){
////
////        Long userId =
////                (Long) session.getAttribute("userId");
////
////        CreateAccountRequest request =
////                new CreateAccountRequest();
////
////        request.setUserId(userId);
////        request.setAccountType(accountType);
////
////        String url =
////                accountServiceUrl +
////                        "/accounts/create";
////
////        restTemplate.postForObject(
////                url,
////                request,
////                AccountDto.class
////        );
////
////        return "redirect:/dashboard";
////
////    }
//@PostMapping("/create")
//public String createAccount(
//
//        @RequestParam String accountType,
//
//        HttpSession session){
//
//    Long userId =
//            (Long) session.getAttribute("userId");
//
//    /* Get JWT token */
//
//    String token =
//            (String) session.getAttribute("token");
//
//    /* Prepare Request */
//
//    CreateAccountRequest request =
//            new CreateAccountRequest();
//
//    request.setUserId(userId);
//    request.setAccountType(accountType);
//
//    String url =
//            accountServiceUrl +
//                    "/accounts/create";
//
//    /* Add JWT Header */
//
//    HttpHeaders headers =
//            new HttpHeaders();
//
//    headers.set(
//            "Authorization",
//            "Bearer " + token
//    );
//
//    headers.set(
//            "Content-Type",
//            "application/json"
//    );
//
//    HttpEntity<CreateAccountRequest> entity =
//            new HttpEntity<>(request, headers);
//
//    /* Call Account Service */
//
//    restTemplate.exchange(
//
//            url,
//
//            HttpMethod.POST,
//
//            entity,
//
//            AccountDto.class
//
//    );
//
//    return "redirect:/dashboard";
//
//}
//
//    /* View Account Details */
//
////    @GetMapping("/view/{accountNumber}")
////    public String viewAccount(
////
////            @PathVariable
////            String accountNumber,
////
////            Model model){
////
////        String url =
////                accountServiceUrl +
////                        "/accounts/" +
////                        accountNumber;
////
////        AccountDto account =
////                restTemplate.getForObject(
////                        url,
////                        AccountDto.class
////                );
////
////        model.addAttribute(
////                "account",
////                account
////        );
////
////        return "account_details";
////
////    }
////@GetMapping("/view/{accountNumber}")
////public String viewAccount(
////
////        @PathVariable
////        String accountNumber,
////
////        Model model){
////
////    /* Fetch Account */
////
////    String accountUrl =
////            accountServiceUrl +
////                    "/accounts/" +
////                    accountNumber;
////
////    AccountDto account =
////            restTemplate.getForObject(
////                    accountUrl,
////                    AccountDto.class
////            );
////
////    /* Fetch Card */
////
////    String cardUrl =
////            cardServiceUrl +
////                    "/cards/" +
////                    accountNumber;
////
////    CardDto card = null;
////
////    try {
////
////        card =
////                restTemplate.getForObject(
////                        cardUrl,
////                        CardDto.class
////                );
////
////    }
////    catch(Exception e){
////
////        card = null;
////
////    }
////
////    model.addAttribute(
////            "account",
////            account
////    );
////
////    model.addAttribute(
////            "card",
////            card
////    );
////
////    return "account_details";
////
////}
//@GetMapping("/view/{accountNumber}")
//public String viewAccount(
//
//        @PathVariable String accountNumber,
//
//        HttpSession session,
//
//        Model model){
//
//    /* Get Token */
//
//    String token =
//            (String) session.getAttribute("token");
//
//    /* Build URL */
//
//    String url =
//            accountServiceUrl +
//                    "/accounts/" +
//                    accountNumber;
//
//    /* Add JWT Header */
//
//    HttpHeaders headers =
//            new HttpHeaders();
//
//    headers.set(
//            "Authorization",
//            "Bearer " + token
//    );
//
//    HttpEntity<String> entity =
//            new HttpEntity<>(headers);
//
//    /* Call Account Service */
//
//    ResponseEntity<AccountDto> response =
//            restTemplate.exchange(
//
//                    url,
//
//                    HttpMethod.GET,
//
//                    entity,
//
//                    AccountDto.class
//
//            );
//
//    AccountDto account =
//            response.getBody();
//
//    /* Fetch Card Details */
//
//    String cardUrl =
//            cardServiceUrl +
//                    "/cards/" +
//                    accountNumber;
//
//    HttpHeaders cardHeaders =
//            new HttpHeaders();
//
//    cardHeaders.set(
//            "Authorization",
//            "Bearer " + token
//    );
//
//    HttpEntity<String> cardEntity =
//            new HttpEntity<>(cardHeaders);
//
//    CardDto card = null;
//
//    try {
//
//        ResponseEntity<CardDto> cardResponse =
//                restTemplate.exchange(
//
//                        cardUrl,
//
//                        HttpMethod.GET,
//
//                        cardEntity,
//
//                        CardDto.class
//
//                );
//
//        card = cardResponse.getBody();
//
//    }
//    catch(Exception e){
//
//        card = null;
//
//    }
//
//    model.addAttribute(
//            "account",
//            account
//    );
//
//    model.addAttribute(
//            "card",
//            card
//    );
//
//    return "account_details";
//
//}
//    /* Deposit */
//
////    @PostMapping("/deposit")
////    public String deposit(
////
////            @RequestParam String accountNumber,
////
////            @RequestParam Double amount,
////
////            Model model){
////
////        TransactionRequest request =
////                new TransactionRequest();
////
////        request.setAccountNumber(accountNumber);
////        request.setAmount(amount);
////
////        String url =
////                accountServiceUrl +
////                        "/accounts/deposit";
////
////        try {
////
////            restTemplate.postForObject(
////                    url,
////                    request,
////                    AccountDto.class
////            );
////
////            return "redirect:/account/view/"
////                    + accountNumber;
////
////        }
////        catch(Exception e){
////
////            /* Reload Account Data */
////
////            String accountUrl =
////                    accountServiceUrl +
////                            "/accounts/" +
////                            accountNumber;
////
////            AccountDto account =
////                    restTemplate.getForObject(
////                            accountUrl,
////                            AccountDto.class
////                    );
////
////            model.addAttribute(
////                    "account",
////                    account
////            );
////
////            model.addAttribute(
////                    "error",
////                    "Invalid deposit amount"
////            );
////
////            return "account_details";
////
////        }
////
////    }
//@PostMapping("/deposit")
//public String deposit(
//
//        @RequestParam String accountNumber,
//
//        @RequestParam Double amount,
//
//        HttpSession session,
//
//        Model model){
//
//    String token =
//            (String) session.getAttribute("token");
//
//    /* Prepare Request */
//
//    TransactionRequest request =
//            new TransactionRequest();
//
//    request.setAccountNumber(accountNumber);
//    request.setAmount(amount);
//
//    String url =
//            accountServiceUrl +
//                    "/accounts/deposit";
//
//    /* Add JWT Header */
//
//    HttpHeaders headers =
//            new HttpHeaders();
//
//    headers.set(
//            "Authorization",
//            "Bearer " + token
//    );
//
//    headers.set(
//            "Content-Type",
//            "application/json"
//    );
//
//    HttpEntity<TransactionRequest> entity =
//            new HttpEntity<>(request, headers);
//
//    try {
//
//        restTemplate.exchange(
//
//                url,
//
//                HttpMethod.POST,
//
//                entity,
//
//                AccountDto.class
//
//        );
//
//        return "redirect:/account/view/" +
//                accountNumber;
//
//    }
//    catch(Exception e){
//
//        model.addAttribute(
//                "error",
//                "Deposit failed"
//        );
//
//        return "redirect:/account/view/" +
//                accountNumber;
//
//    }
//
//}
//
//    /* Withdraw */
//
////    @PostMapping("/withdraw")
////    public String withdraw(
////
////            @RequestParam String accountNumber,
////
////            @RequestParam Double amount,
////
////            Model model){
////
////        TransactionRequest request =
////                new TransactionRequest();
////
////        request.setAccountNumber(accountNumber);
////        request.setAmount(amount);
////
////        String url =
////                accountServiceUrl +
////                        "/accounts/withdraw";
////
////        try {
////
////            restTemplate.postForObject(
////                    url,
////                    request,
////                    AccountDto.class
////            );
////
////            return "redirect:/account/view/"
////                    + accountNumber;
////
////        }
////        catch(Exception e){
////
////            /* Reload Account Data */
////
////            String accountUrl =
////                    accountServiceUrl +
////                            "/accounts/" +
////                            accountNumber;
////
////            AccountDto account =
////                    restTemplate.getForObject(
////                            accountUrl,
////                            AccountDto.class
////                    );
////
////            model.addAttribute(
////                    "account",
////                    account
////            );
////
////            model.addAttribute(
////                    "error",
////                    "Minimum balance violation"
////            );
////
////            return "account_details";
////
////        }
////
////    }
//@PostMapping("/withdraw")
//public String withdraw(
//
//        @RequestParam String accountNumber,
//
//        @RequestParam Double amount,
//
//        HttpSession session,
//
//        Model model){
//
//    String token =
//            (String) session.getAttribute("token");
//
//    /* Prepare Request */
//
//    TransactionRequest request =
//            new TransactionRequest();
//
//    request.setAccountNumber(accountNumber);
//    request.setAmount(amount);
//
//    String url =
//            accountServiceUrl +
//                    "/accounts/withdraw";
//
//    /* Add JWT Header */
//
//    HttpHeaders headers =
//            new HttpHeaders();
//
//    headers.set(
//            "Authorization",
//            "Bearer " + token
//    );
//
//    headers.set(
//            "Content-Type",
//            "application/json"
//    );
//
//    HttpEntity<TransactionRequest> entity =
//            new HttpEntity<>(request, headers);
//
//    try {
//
//        restTemplate.exchange(
//
//                url,
//
//                HttpMethod.POST,
//
//                entity,
//
//                AccountDto.class
//
//        );
//
//        return "redirect:/account/view/" +
//                accountNumber;
//
//    }
//    catch(Exception e){
//
//        model.addAttribute(
//                "error",
//                "Withdraw failed"
//        );
//
//        return "redirect:/account/view/" +
//                accountNumber;
//
//    }
//
//}
//
//}


package com.example.userservice.controller;

import com.example.userservice.dto.*;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpStatusCodeException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

@Controller
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${account.service.url}")
    private String accountServiceUrl;

    @Value("${card.service.url}")
    private String cardServiceUrl;

    /* Open Create Page */

    @GetMapping("/create")
    public String createPage(){

        return "create_account";

    }

    /* Create Account */

    @PostMapping("/create")
    public String createAccount(

            @RequestParam String accountType,

            HttpSession session){

        Long userId =
                (Long) session.getAttribute("userId");

        String token =
                (String) session.getAttribute("token");

        CreateAccountRequest request =
                new CreateAccountRequest();

        request.setUserId(userId);
        request.setAccountType(accountType);

        String url =
                accountServiceUrl +
                        "/accounts/create";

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

        HttpEntity<CreateAccountRequest> entity =
                new HttpEntity<>(request, headers);

        restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                AccountDto.class
        );

        return "redirect:/dashboard";

    }

    /* View Account */

    @GetMapping("/view/{accountNumber}")
    public String viewAccount(

            @PathVariable String accountNumber,

            HttpSession session,

            Model model){

        String token =
                (String) session.getAttribute("token");

        String url =
                accountServiceUrl +
                        "/accounts/" +
                        accountNumber;

        HttpHeaders headers =
                new HttpHeaders();

        headers.set(
                "Authorization",
                "Bearer " + token
        );

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<AccountDto> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        entity,
                        AccountDto.class
                );

        AccountDto account =
                response.getBody();

        /* Fetch Card */

        String cardUrl =
                cardServiceUrl +
                        "/cards/" +
                        accountNumber;

        HttpHeaders cardHeaders =
                new HttpHeaders();

        cardHeaders.set(
                "Authorization",
                "Bearer " + token
        );

        HttpEntity<String> cardEntity =
                new HttpEntity<>(cardHeaders);

        CardDto card = null;

        try {

            ResponseEntity<CardDto> cardResponse =
                    restTemplate.exchange(
                            cardUrl,
                            HttpMethod.GET,
                            cardEntity,
                            CardDto.class
                    );

            card = cardResponse.getBody();

        }
        catch(Exception e){

            card = null;

        }

        model.addAttribute("account", account);
        model.addAttribute("card", card);

        return "account_details";

    }

    /* Deposit */

    @PostMapping("/deposit")
    public String deposit(

            @RequestParam String accountNumber,

            @RequestParam Double amount,

            HttpSession session,

            Model model){

        String token =
                (String) session.getAttribute("token");

        TransactionRequest request =
                new TransactionRequest();

        request.setAccountNumber(accountNumber);
        request.setAmount(amount);

        String url =
                accountServiceUrl +
                        "/accounts/deposit";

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

        HttpEntity<TransactionRequest> entity =
                new HttpEntity<>(request, headers);

        try {

            restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    AccountDto.class
            );

        }
        catch(HttpStatusCodeException e){

            String errorMessage =
                    e.getResponseBodyAsString();

            model.addAttribute(
                    "error",
                    errorMessage
            );

            return viewAccount(
                    accountNumber,
                    session,
                    model
            );

        }

        return "redirect:/account/view/" +
                accountNumber;

    }

    /* Withdraw */

    @PostMapping("/withdraw")
    public String withdraw(

            @RequestParam String accountNumber,

            @RequestParam Double amount,

            HttpSession session,

            Model model){

        String token =
                (String) session.getAttribute("token");

        TransactionRequest request =
                new TransactionRequest();

        request.setAccountNumber(accountNumber);
        request.setAmount(amount);

        String url =
                accountServiceUrl +
                        "/accounts/withdraw";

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

        HttpEntity<TransactionRequest> entity =
                new HttpEntity<>(request, headers);

        try {

            restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    AccountDto.class
            );

        }
        catch(HttpStatusCodeException e){

            String errorMessage =
                    e.getResponseBodyAsString();

            model.addAttribute(
                    "error",
                    errorMessage
            );

            return viewAccount(
                    accountNumber,
                    session,
                    model
            );

        }

        return "redirect:/account/view/" +
                accountNumber;

    }

}