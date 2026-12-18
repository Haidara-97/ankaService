package com.example.ankaservice.SERVICE;

public class CodeOTPEvent {

    private final String numeroTelephone;
    private final String codeOTP;

    public CodeOTPEvent(String numeroTelephone, String codeOTP) {
        this.numeroTelephone = numeroTelephone;
        this.codeOTP = codeOTP;
    }

    public String getNumeroTelephone() {
        return numeroTelephone;
    }

    public String getCodeOTP() {
        return codeOTP;
    }

}
