package com.example.ankaservice.SERVICE;


import org.springframework.stereotype.Service;

@Service
public class ConsoleSmsSender implements SmsSender{

    @Override
    public void envoyerCodeOTP(String numeroTelephone, String codeOTP) {

        System.out.println("========== CODE OTP ANKASERVICE ==========");
        System.out.println("Destinataire : " + numeroTelephone);
        System.out.println("Code OTP : " + codeOTP);
        System.out.println("==========================================");

    }

}
