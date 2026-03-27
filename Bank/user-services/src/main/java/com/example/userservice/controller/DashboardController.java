//package com.example.userservice.controller;
//
//import com.example.userservice.dto.AccountDto;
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
//import org.springframework.web.bind.annotation.GetMapping;
//
//import org.springframework.web.client.RestTemplate;
//
//import java.util.Arrays;
//import java.util.List;
//
//@Controller
//public class DashboardController {
//
//    @Autowired
//    private RestTemplate restTemplate;
//
//    @Value("${account.service.url}")
//    private String accountServiceUrl;
//
//
//
//    @GetMapping("/dashboard")
//    public String dashboard(
//            HttpSession session,
//            Model model){
//
//        Long userId =
//                (Long) session
//                        .getAttribute("userId");
//
//        String url =
//                accountServiceUrl +
//                        "/accounts/user/" +
//                        userId;
//
//        AccountDto[] response =
//                restTemplate.getForObject(
//                        url,
//                        AccountDto[].class
//                );
//
//        List<AccountDto> accounts =
//                Arrays.asList(response);
//
//        model.addAttribute(
//                "accounts",
//                accounts
//        );
//
//        return "dashboard";
//    }
//}
package com.example.userservice.controller;

import com.example.userservice.dto.AccountDto;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.client.RestTemplate;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${account.service.url}")
    private String accountServiceUrl;

    @GetMapping("/dashboard")
    public String dashboard(
            HttpSession session,
            Model model){

        Long userId =
                (Long) session
                        .getAttribute("userId");

        /* Session validation */

        if(userId == null){

            return "redirect:/login";

        }

        /* Get JWT Token */

        String token =
                (String) session
                        .getAttribute("token");

        String url =
                accountServiceUrl +
                        "/accounts/user/" +
                        userId;

        /* Add Authorization Header */

        HttpHeaders headers =
                new HttpHeaders();

        headers.set(
                "Authorization",
                "Bearer " + token
        );

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        /* Call Account Service */

        ResponseEntity<AccountDto[]> response =
                restTemplate.exchange(

                        url,

                        HttpMethod.GET,

                        entity,

                        AccountDto[].class

                );

        List<AccountDto> accounts =
                Arrays.asList(
                        response.getBody()
                );

        model.addAttribute(
                "accounts",
                accounts
        );

        return "dashboard";
    }
}