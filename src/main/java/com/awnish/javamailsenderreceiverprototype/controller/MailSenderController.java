package com.awnish.javamailsenderreceiverprototype.controller;

import com.awnish.javamailsenderreceiverprototype.service.MailSenderService;
import jakarta.mail.MessagingException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
public class MailSenderController {

    private MailSenderService mailSenderService;

    public MailSenderController (MailSenderService mailSenderService) {
        this.mailSenderService = mailSenderService;
    }

    @PostMapping("/api/sendMail")
    public String sendMail(@RequestParam String to , @RequestParam String subject, @RequestParam String body,@RequestParam MultipartFile file) throws MessagingException {
        mailSenderService.sendMail(to, subject, body,file);
        return "Mail Sent Successfully";
    }
}
