package com.routecatch.service.impl;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    public void sendEmail(String to, String subject, String text ){
        System.out.println("Email send to: " +to);
        System.out.println("Suject: " +subject );
        System.out.println("Text: " +text);
    }
}
