package com.example.cardservice.util;

import java.time.LocalDate;
import java.util.Random;

public class CardGenerator {

    public static String generateCardNumber(){

        Random random = new Random();

        StringBuilder number =
                new StringBuilder();

        for(int i=0;i<16;i++){

            number.append(
                    random.nextInt(10)
            );

        }

        return number.toString();

    }

    public static String generateCVV(){

        Random random = new Random();

        return String.valueOf(
                100 + random.nextInt(900)
        );

    }

    public static String generateExpiry(){

        LocalDate future =
                LocalDate.now().plusYears(3);

        return future.getMonthValue()
                + "/"
                + future.getYear();

    }

}