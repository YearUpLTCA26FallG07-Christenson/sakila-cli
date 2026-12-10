package com.pluralsight;

import com.pluralsight.models.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.io.FileWriter;
import java.sql.*;

public class Program {

    public static void main(String[] args) throws SQLException {

        String sqlAllFilms = """
                SELECT
                film_id,
                title, 
                description,
                length, 
                rating
                
                FROM sakila.film;""";

        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");
//        basicDataSource.setUsername("user1");
//        basicDataSource.setPassword("testpass123");


        Connection connection = basicDataSource.getConnection();

        PreparedStatement statement = connection.prepareStatement(sqlAllFilms);

        ResultSet resultset = statement.executeQuery();

        while(resultset.next()){
            int filmId = resultset.getInt(1);
            String title = resultset.getString(2);
            String description = resultset.getString(3);
            int length = resultset.getInt(4);
            String rating = resultset.getString(5);

            Film film = new Film(filmId, title, description, length, rating);

            System.out.println(film);

        }

    }
}
