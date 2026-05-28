package com.suraj.mailSending.controller;

import com.suraj.mailSending.dto.EmailRequest;
import com.suraj.mailSending.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    @Autowired
    EmailService emailService;

    @PostMapping("/simpleMail")
    public String simpleMailSend(@RequestBody EmailRequest request) {
        try {
            emailService.sendEmail(request.getTo(), request.getSubject(), request.getBody());
            return "Message Sent Successfully...";
        } catch (Exception e) {
            return "Error sending message: " + e.getMessage();
        }
    }
}
