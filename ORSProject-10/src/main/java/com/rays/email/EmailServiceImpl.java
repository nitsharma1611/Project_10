package com.rays.email;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailServiceInt {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void sendMail(EmailMessage msg) {

        try {

            MimeMessage mimeMessage = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(mimeMessage, true, "UTF-8");

            // Sender Email Address
            helper.setFrom(fromEmail);

            // Receiver Email Address
            helper.setTo(msg.getTo());

            // Email Subject
            helper.setSubject(msg.getSubject());

            // Email Content
            if (msg.getMessageType() == EmailMessage.HTML_MSG) {
                helper.setText(msg.getMessage(), true);
            } else {
                helper.setText(msg.getMessage(), false);
            }

            // Send Email
            mailSender.send(mimeMessage);

            System.out.println("Email sent successfully...!!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}