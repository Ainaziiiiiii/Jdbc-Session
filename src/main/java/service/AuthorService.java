package service;

import model.Author;

import java.util.List;

public interface AuthorService {
    void createTable();
    void dropTable();
    // TODO жаны авторду кошуу
    String insertAuthor(Author author);
    // TODO авторду id аркылуу издеп, маалыматтарын озгортуу
    String updateAuthor(Long id, Author author);
    // TODO авторду id аркылуу издеп,очуруу
    String deleteAuthor(Long id);
    // TODO авторду id аркылуу издеп, алып алуу
    Author getById(Long id);
    // TODO авторлордун баарын алып алуу
    List<Author> getAllAuthors();
}
