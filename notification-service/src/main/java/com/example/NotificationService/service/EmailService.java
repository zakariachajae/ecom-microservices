package com.example.NotificationService.service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendOrderConfirmation(Long productId, Long orderId) {
        log.info("Sending email for Order ID: {}", orderId);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("zakariachajae@gmail.com");
        message.setSubject("Kafka Test: Order Created!");
        message.setText("Success! \n\nMessage consumed from Kafka.\nOrder ID: " + orderId + "\nProduct ID: " + productId);

        try {
            mailSender.send(message);
            log.info("Email sent successfully!");
        } catch (Exception e) {
            log.error("Failed to send email", e);
        }
    }
}
