package com.suraj.mailSending;

import com.suraj.mailSending.service.EmailService;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MailSendingApplicationTests {

    @Autowired
    EmailService emailService;


    @Test
    void sendEmail() {
        emailService.sendEmail(
                "subrojitghosh123@gmail.com",
                "Greeting",
                "Hey How are you !!!");
    }

    @Test
    void sendEmailWithAttachmentDemo() throws MessagingException {
        emailService.sendEmailWithAttachment(
                "vishvajitrahane1234@gmail.com",
                "Welcome",
                "I have sent something for you",
                "suraj@gmail.com",
                "C:\\Users\\ASUS\\OneDrive\\Desktop\\dog.jpg");
    }

}
