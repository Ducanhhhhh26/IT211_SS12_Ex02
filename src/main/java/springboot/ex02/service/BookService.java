package springboot.ex02.service;

import org.springframework.stereotype.Service;
import springboot.ex02.exception.ResourceNotFoundException;
import springboot.ex02.model.Book;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final List<Book> books = Collections.synchronizedList(new ArrayList<>());
    private long nextId = 1L;

    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    public Book findById(Long id) {
        Optional<Book> b = books.stream().filter(x -> x.getId().equals(id)).findFirst();
        return b.orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    public Book save(Book book) {
        book.setId(nextId++);
        books.add(book);
        return book;
    }

    public Book update(Long id, Book book) {
        synchronized (books) {
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getId().equals(id)) {
                    book.setId(id);
                    books.set(i, book);
                    return book;
                }
            }
        }
        throw new ResourceNotFoundException("Book not found with id: " + id);
    }

    public void delete(Long id) {
        boolean removed = books.removeIf(b -> b.getId().equals(id));
        if (!removed) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
    }
}

