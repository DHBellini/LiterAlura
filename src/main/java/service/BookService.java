package service;

import client.GutendexClient;
import model.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final GutendexClient gutendexClient;

    public BookService(GutendexClient gutendexClient) {
        this.gutendexClient = gutendexClient;
    }

    public List<Book> getAllBooks() {
        return gutendexClient.getBooks();
    }
}
