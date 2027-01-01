package com.suraj.mailSending;

import com.suraj.mailSending.controller.MyController;
import com.suraj.mailSending.service.EmailService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.mail.MailSendException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// The mail sender is a mock, so running the tests never sends a real email.
@WebMvcTest(MyController.class)
@Import(EmailService.class)
class MailSendingApplicationTests {

    private static final String REQUEST = """
            {"to": "recipient@example.com", "subject": "Greeting", "body": "Hello"}
            """;

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    JavaMailSender mailSender;

    @Test
    void sendsTheRequestedEmail() throws Exception {
        mockMvc.perform(post("/simpleMail").contentType(MediaType.APPLICATION_JSON).content(REQUEST))
                .andExpect(status().isOk())
                .andExpect(content().string("Message Sent Successfully..."));

        ArgumentCaptor<SimpleMailMessage> sent = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(sent.capture());
        assertArrayEquals(new String[]{"recipient@example.com"}, sent.getValue().getTo());
        assertEquals("Greeting", sent.getValue().getSubject());
        assertEquals("Hello", sent.getValue().getText());
    }

    @Test
    void reportsAnErrorWhenSendingFails() throws Exception {
        doThrow(new MailSendException("SMTP is down")).when(mailSender).send(any(SimpleMailMessage.class));

        mockMvc.perform(post("/simpleMail").contentType(MediaType.APPLICATION_JSON).content(REQUEST))
                .andExpect(status().isOk())
                .andExpect(content().string("Error sending message: SMTP is down"));
    }
}
