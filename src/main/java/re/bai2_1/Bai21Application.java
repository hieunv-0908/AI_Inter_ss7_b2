package re.bai2_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.ai.model.google.genai.autoconfigure.chat.GoogleGenAiChatAutoConfiguration;

@SpringBootApplication(exclude = {GoogleGenAiChatAutoConfiguration.class})
public class Bai21Application {

	public static void main(String[] args) {
		SpringApplication.run(Bai21Application.class, args);
	}

}
