package acc.br.GenAI.service; // (Use o nome do seu pacote)

import acc.br.GenAI.model.ChatLog;
import acc.br.GenAI.repository.ChatLogRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatbotService {

    private final ChatClient chatClient;
    private final ChatLogRepository chatLogRepository;

    public ChatbotService(ChatClient.Builder chatClientBuilder, ChatLogRepository chatLogRepository) {
        this.chatClient = chatClientBuilder.build();
        this.chatLogRepository = chatLogRepository;
    }

    public String getAiResponse(String prompt) {


        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        ChatLog log = new ChatLog(prompt, response);
        chatLogRepository.save(log);

        return response;
    }
}