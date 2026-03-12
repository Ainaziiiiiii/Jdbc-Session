package dao.impl;

import config.JdbcConfig;
import dao.AuthorDao;
import model.Author;

import java.sql.*;
import java.util.List;

public class AuthorDaoImpl implements AuthorDao {
    private final Connection connection = JdbcConfig.getConnection();
    @Override
    public void createTable() {
        String sql="create table if not exists authors(" +
                "id serial primary key, " +
                "full_name varchar(50)," +
                "country varchar(50)," +
                "email varchar(50) unique," +
                "birth_date date)";
        try (Statement statement = connection.createStatement()){
          int i =  statement.executeUpdate(sql);
            System.out.println("Success " + i);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println("ERROR");
        }
    }

    @Override
    public void dropTable() {

    }

    @Override
    public String insertAuthor(Author author) {
        String sql = "insert into authors(full_name, email, country, birth_date) " +
                "values (?,?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1,author.getFullName());
            preparedStatement.setString(2,author.getEmail());
            preparedStatement.setString(3,author.getCountry());
            preparedStatement.setDate(4, Date.valueOf(author.getBirthDate()));
            preparedStatement.executeUpdate();
            return "Successfully inserted!";
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "Error!";
        }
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
        String sql = "select * from authors where id = ?";
        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setLong(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            Author author = new Author();
            while (resultSet.next()) {
                author.setId(resultSet.getLong("id"));
                author.setFullName(resultSet.getString("full_name"));
                author.setEmail(resultSet.getString("email"));
                author.setCountry(resultSet.getString("country"));
                author.setBirthDate(resultSet.getDate("birth_date").toLocalDate());
            }
            return author;
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Author> getAllAuthors() {
        return null;
    }
}
