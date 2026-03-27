package com.example.accountservice.util;

import java.util.Random;

public class AccountNumberGenerator {

    public static String generate(){

        Random random = new Random();

        StringBuilder number =
                new StringBuilder();

        for(int i=0;i<10;i++){

            number.append(
                    random.nextInt(10)
            );

        }

        return number.toString();

    }
}