package client;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonAlias;
import model.Book;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class GutendexClient {

    private static final String BASE_URL = "https://gutendex.com/books";

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Book> getBooks() {
        GutendexResponse response = restTemplate.getForObject(BASE_URL, GutendexResponse.class);
        return response != null ? response.getResults() : List.of();
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class GutendexResponse {
        @JsonAlias("results")
        private List<Book> results;

        public List<Book> getResults() {
            return results;
        }

        public void setResults(List<Book> results) {
            this.results = results;
        }
    }
}
