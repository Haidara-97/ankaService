package com.example.ankaservice.SERVICE;

public interface SmsSender {

    void envoyerCodeOTP(String numeroTelephone, String codeOTP);

}
