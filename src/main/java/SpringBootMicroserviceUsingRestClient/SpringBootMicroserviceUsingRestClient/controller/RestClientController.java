package SpringBootMicroserviceUsingRestClient.SpringBootMicroserviceUsingRestClient.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import SpringBootMicroserviceUsingRestClient.SpringBootMicroserviceUsingRestClient.models.Movie;

@RestController
@RequestMapping("/base")
public class RestClientController {

	@Autowired
	RestClient restClient;

	@GetMapping("/{movieId}")
	public Movie getMovie(@PathVariable("movieId") String movieId, @RequestHeader Map<String, String> requestHeaders) {
		System.out.println(
				"Microservice Using Rest Client: Headers received from Rating Service Request" + requestHeaders);
		return restClient.get().uri("movies/{movieId}", movieId)
				.header("postman-token", requestHeaders.get("postman-token")).retrieve().body(Movie.class);
	}

}
