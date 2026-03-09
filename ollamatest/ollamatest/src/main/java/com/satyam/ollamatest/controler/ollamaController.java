package com.satyam.ollamatest.controler;

import com.satyam.ollamatest.dto.mailRequestType;
import com.satyam.ollamatest.service.EmailService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController

public class ollamaController {
    private ChatClient chatClient;
    @Autowired
    private EmailService emailService;


    public ollamaController(ChatClient.Builder chatClientBuilder) {
        this.chatClient=chatClientBuilder.build();
    }

    @GetMapping("/api/getMessage")
   public Flux<String> getResult(@RequestParam String message){
       return chatClient.prompt(message).stream().content();
   }

   @GetMapping("/api/mail")
    public void sendMail(@RequestBody mailRequestType mailRe){
     emailService.sendMail(mailRe);
   }
}
