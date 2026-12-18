package com.example.ankaservice.SERVICE;


import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class CodeOTPEventEcoute {

    private final SmsSender smsSender;

    public CodeOTPEventEcoute(SmsSender smsSender) {
        this.smsSender = smsSender;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void traiterEvenement(CodeOTPEvent evenement) {

        smsSender.envoyerCodeOTP(
                evenement.getNumeroTelephone(),
                evenement.getCodeOTP()
        );
    }

}
