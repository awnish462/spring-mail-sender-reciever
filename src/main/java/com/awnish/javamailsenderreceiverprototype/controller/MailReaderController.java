package com.awnish.javamailsenderreceiverprototype.controller;

import com.awnish.javamailsenderreceiverprototype.service.MailReaderService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailReaderController {

    private MailReaderService mailReaderService;

    public MailReaderController(MailReaderService mailReaderService) {
        this.mailReaderService = mailReaderService;
    }

    @PostMapping("/api/readMail")
    public String readMail(@RequestParam String email, @RequestParam String appPassword , @RequestParam String subjectKeyword) throws Exception {
        mailReaderService.fetchAttachmentFromInbox(email,appPassword,subjectKeyword);
        return "Data downloaded successfully";
    }
}
