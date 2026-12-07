package chatbot.Agents;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AgentsApplication {

	public static void main(String[] args) {
		String key = System.getenv("GOOGLE_GENAI_API_KEY");

        System.out.println("API KEY EXISTS: "+ (key != null && !key.isBlank()));
		
		SpringApplication.run(AgentsApplication.class, args);
	}

}
