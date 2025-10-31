package acc.br.GenAI.controller;

import acc.br.GenAI.service.ChatbotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ChatController {

    @Autowired
    private ChatbotService chatbotService; 

    @GetMapping("/q")
    public String chat(@RequestParam("prompt") String prompt) {
        // 1. Pega o prompt da URL
        return chatbotService.getAiResponse(prompt);
    }
}