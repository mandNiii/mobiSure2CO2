package com.fiabilidev.service.email;

public interface EmailSenderService {

    void sendTemporaryPasswordEmail(String to, String temporaryPassword);

}
