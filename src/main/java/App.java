import model.Author;
import service.AuthorService;
import service.impl.AuthorServiceImpl;

import java.time.LocalDate;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        AuthorService authorService = new AuthorServiceImpl();
        //authorService.createTable();

//        authorService.insertAuthor(
//                new Author("Ден Браун", "danBown@gmail.com",
//                        "USA", LocalDate.of(1911, 3, 2)));
        System.out.println(authorService.getById(1L));
    }
}
