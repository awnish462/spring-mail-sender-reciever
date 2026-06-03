package com.awnish.javamailsenderreceiverprototype.controller;

import com.awnish.javamailsenderreceiverprototype.service.MailSenderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailSenderController {

    private MailSenderService mailSenderService;

    public MailSenderController (MailSenderService mailSenderService) {
        this.mailSenderService = mailSenderService;
    }

    @PostMapping("/api/sendMail")
    public String sendMail(@RequestParam String to ,@RequestParam String subject,@RequestParam String body) {
        mailSenderService.sendMail(to, subject, body);
        return "Mail Sent Successfully";
    }
}
