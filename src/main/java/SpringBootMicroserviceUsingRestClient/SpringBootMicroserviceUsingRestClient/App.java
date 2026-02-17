package SpringBootMicroserviceUsingRestClient.SpringBootMicroserviceUsingRestClient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class App {
	public static void main(String[] args) {
		SpringApplication.run(App.class, args);
		System.out.println("RestClient Microservice is started");
	}

	@Bean
	public RestClient getRestClient(RestClient.Builder restClientBuilder) {
		return restClientBuilder.baseUrl("http://localhost:8081/").build();
	}

}
