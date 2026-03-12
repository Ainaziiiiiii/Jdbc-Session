package service.impl;

import dao.AuthorDao;
import dao.impl.AuthorDaoImpl;
import model.Author;
import service.AuthorService;

import java.util.List;

public class AuthorServiceImpl implements AuthorService {
    private final AuthorDao authorDao = new AuthorDaoImpl();
    @Override
    public void createTable() {
        authorDao.createTable();
    }

    @Override
    public void dropTable() {

    }

    @Override
    public String insertAuthor(Author author) {
        return authorDao.insertAuthor(author);
    }

    @Override
    public String updateAuthor(Long id, Author author) {
        return "";
    }

    @Override
    public String deleteAuthor(Long id) {
        return "";
    }

    @Override
    public Author getById(Long id) {
        return authorDao.getById(id);
    }

    @Override
    public List<Author> getAllAuthors() {
        return null;
    }
}
