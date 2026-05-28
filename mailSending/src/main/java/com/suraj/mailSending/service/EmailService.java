package com.suraj.mailSending.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class EmailService {

    @Autowired
    JavaMailSender mailSender;

    public void sendEmail(String to, String sub, String body) {
        SimpleMailMessage smm = new SimpleMailMessage();
        smm.setTo(to);
        smm.setSubject(sub);
        smm.setText(body);

        mailSender.send(smm);

        System.out.println("mailSender" + mailSender);
        System.out.println("Message Sent Successfully...");
        System.out.println("mail body" + smm);
    }

    public void sendEmailWithAttachment(String to, String sub, String body, String from, String attachmentPath) throws MessagingException {
        MimeMessage msg = mailSender.createMimeMessage();
        System.out.println("This is MimeMessage object : " + msg);
        MimeMessageHelper helper = new MimeMessageHelper(msg, true);
        System.out.println("This is MimeMessageHelper : " + helper);

        helper.setTo(to);
        helper.setText(body);
        helper.setSubject(sub);
        helper.setFrom(from);

        File file = new File(attachmentPath);
        FileSystemResource res = new FileSystemResource(file);

        helper.addAttachment(res.getFilename(), file);

        for (int i = 0; i < 10; i++) {
            mailSender.send(msg);
            System.out.println("Message Sent Sucessfully..." + i);
        }

    }
}
