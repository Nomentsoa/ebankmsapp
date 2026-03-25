package ca.lazanomentsoa.ebankbot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;


@Service
public class EbankAIAgent {

    private ChatClient chatClient;
    public EbankAIAgent(ChatClient.Builder chatClient,
                        ChatMemory chatMemory,
                        ToolCallbackProvider tools) {
        this.chatClient = chatClient
                .defaultSystem("""
                        Vous etes un assistant qui se charge de répondre aux question
                        de l'utilsateur à propos des clients et des comptes bancair, en fonction du context fourne.
                        Si aucun context n'est fourne, réponds avec JE NE SAIS PAS
                        """)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build()) // memoire du llm
                .defaultToolCallbacks(tools) // pour dire a l agent au demarage de chercher tools
                .build();
    }

    // prompt au lien de string car peut contenir des images, video, audio etc
    public String chat(Prompt prompt){
        return chatClient.prompt(prompt).call().content();
    }
}
