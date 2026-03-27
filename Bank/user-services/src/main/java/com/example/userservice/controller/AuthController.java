package com.example.userservice.controller;

import com.example.userservice.config.JwtUtil;
import com.example.userservice.dto.LoginDto;
import com.example.userservice.dto.SignupDto;
import com.example.userservice.entity.User;
import com.example.userservice.service.UserService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserService service;

    @GetMapping("/login")
    public String loginPage(Model model){

        model.addAttribute(
                "loginDto",
                new LoginDto()
        );

        return "login";

    }

    @GetMapping("/signup")
    public String signupPage(Model model){

        model.addAttribute(
                "signupDto",
                new SignupDto()
        );

        return "signup";

    }

    @PostMapping("/doSignup")
    public String signup(
            @ModelAttribute SignupDto dto,
            Model model){

        if(service.usernameExists(
                dto.getUsername())){

            model.addAttribute(
                    "error",
                    "Username already exists"
            );

            return "signup";

        }

        if(!dto.getPassword()
                .equals(dto.getConfirmPassword())){

            model.addAttribute(
                    "error",
                    "Passwords do not match"
            );

            return "signup";
        }

        User user = new User();

        user.setName(dto.getName());
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());

        service.register(user);

        return "redirect:/login";
    }

//    @PostMapping("/doLogin")
//    public String login(
//            @ModelAttribute LoginDto dto,
//            HttpSession session,
//            Model model){
//
//        User user =
//                service.login(
//                        dto.getUsername(),
//                        dto.getPassword()
//                );
//
//        if(user!=null){
//
//            session.setAttribute(
//                    "userId",
//                    user.getId()
//            );
//
//            return "redirect:/dashboard";
//        }
//
//        model.addAttribute(
//                "error",
//                "Invalid login"
//        );
//
//        return "login";
//    }
@Autowired
private JwtUtil jwtUtil;

    @PostMapping("/doLogin")
    public String login(

            @ModelAttribute LoginDto dto,

            HttpSession session,

            Model model){

        User user =
                service.login(
                        dto.getUsername(),
                        dto.getPassword()
                );

        if(user != null){

            /* Store session */

            session.setAttribute(
                    "userId",
                    user.getId()
            );

            /* Generate JWT */

            String token =
                    jwtUtil.generateToken(
                            user.getId()
                    );

            /* Store Token */

            session.setAttribute(
                    "token",
                    token
            );

            return "redirect:/dashboard";

        }

        model.addAttribute(
                "error",
                "Invalid login"
        );

        return "login";

    }

}