package com.satyam.ollamatest.service;

import com.satyam.ollamatest.dto.mailRequestType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
   @Autowired
    private JavaMailSender mailSender;

   public void sendMail(mailRequestType re){
       SimpleMailMessage message=new SimpleMailMessage();
       message.setTo(re.getEmail());
       message.setSubject("Greeting From Satyam");
       message.setText("Hi "+re.getName()+","+" How Are You?");
       mailSender.send(message);

   }
}
