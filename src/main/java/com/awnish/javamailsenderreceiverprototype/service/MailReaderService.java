package com.awnish.javamailsenderreceiverprototype.service;

import jakarta.mail.*;
import jakarta.mail.internet.MimeUtility;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

@Service
public class MailReaderService {

    public void fetchAttachmentFromInbox(String email,String appPassword,String subjectKeyword) throws Exception {
        System.out.println("Fetching attachment from Inbox");
        System.out.println("email:"+email +"appPassword:"+appPassword + "subjectKeyword:"+subjectKeyword);
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");
        props.put("mail.imaps.ssl.enabled", "true");

        Session session = Session.getDefaultInstance(props);

        System.out.println("session: "+session);

        Store store=session.getStore("imaps");
        System.out.println("store: "+store);
        store.connect("imap.gmail.com",993,email,appPassword);

        Folder inbox=store.getFolder("INBOX");

        System.out.println("inbox: "+inbox);

        inbox.open(Folder.READ_ONLY);

        Message[] messages=inbox.getMessages();
        System.out.println("messages: "+messages);

        for(Message message:messages){
            String subject=message.getSubject();
            System.out.println("subject: "+subject);
            if (subjectKeyword != null &&
                    subject != null &&
                    !subject.toLowerCase().contains(subjectKeyword.toLowerCase())) {
                continue;
            }
            Object content = message.getContent();
            System.out.println("content: "+content);
            if (content instanceof Multipart multipart) {
                for (int i = 0; i < multipart.getCount(); i++) {
                    BodyPart bodyPart = multipart.getBodyPart(i);
                    System.out.println("bodyPart:- "+bodyPart);

                    String fileName = bodyPart.getFileName();

                    if (fileName == null) {
                        continue;
                    }

                    String decodedFileName = MimeUtility.decodeText(fileName);

                    if (!isAllowedFile(decodedFileName)) {
                        continue;
                    }

                    saveAttachment(bodyPart, decodedFileName);
                }
            }

        }

    }

    private void saveAttachment(BodyPart bodyPart, String fileName) throws Exception {
        Path root = Paths.get("D:/docusearch-root/email-imports");
        Files.createDirectories(root);

        String safeFileName = fileName
                .replace("\\", "_")
                .replace("/", "_")
                .replace("..", "_");

        Path target = root.resolve(safeFileName).normalize();

        try (InputStream inputStream = bodyPart.getInputStream()) {
            Files.copy(inputStream, target, StandardCopyOption.REPLACE_EXISTING);
        }

        System.out.println("Saved email attachment: " + target);
    }

    private boolean isAllowedFile(String fileName) {
        String lower = fileName.toLowerCase();

        return lower.endsWith(".pdf")
                || lower.endsWith(".docx")
                || lower.endsWith(".txt");
    }
}
