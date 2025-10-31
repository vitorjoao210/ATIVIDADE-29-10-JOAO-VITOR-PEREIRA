package acc.br.GenAI;

import acc.br.GenAI.service.ChatbotService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import javax.swing.JOptionPane;

@Component
public class ChatbotRunner implements CommandLineRunner {

    private final ChatbotService chatbotService;

    public ChatbotRunner(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }


    @Override
    public void run(String... args) throws Exception {

        while (true) {
            String prompt = JOptionPane.showInputDialog(null,
                    "Digite sua pergunta (ou 'sair'):",
                    "Chatbot Spring AI",
                    JOptionPane.QUESTION_MESSAGE);

            if (prompt == null || prompt.equalsIgnoreCase("sair")) {
                JOptionPane.showMessageDialog(null, "Até logo!", "Chatbot", JOptionPane.INFORMATION_MESSAGE);
                break;
            }

            String resposta = chatbotService.getAiResponse(prompt);

            JOptionPane.showMessageDialog(null,
                    "<html><body style='width: 300px;'>" + resposta + "</body></html>",
                    "Resposta do Gemini",
                    JOptionPane.INFORMATION_MESSAGE);
        }

        System.exit(0);
    }
}