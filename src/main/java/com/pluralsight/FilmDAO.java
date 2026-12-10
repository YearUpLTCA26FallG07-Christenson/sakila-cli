package com.pluralsight;

import com.pluralsight.models.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmDAO {

    public List<Film> getFilms() throws SQLException {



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


        Connection connection = null;
        List<Film> films = null;
        try{

            connection  = basicDataSource.getConnection();

            PreparedStatement statement = null;

            try{

                statement = connection.prepareStatement(sqlAllFilms);

                ResultSet resultset = null;
                try{

                    resultset = statement.executeQuery();

                    films = new ArrayList<>();

                    while(resultset.next()){
                        int filmId = resultset.getInt(1);
                        String title = resultset.getString(2);
                        String description = resultset.getString(3);
                        int length = resultset.getInt(4);
                        String rating = resultset.getString(5);

                        Film film = new Film(filmId, title, description, length, rating);

                        films.add(film);

                      //  throw new SQLException();


                    }
                }
                finally{
                    if (resultset != null){
                        resultset.close();
                    }
                }

            }
            finally {
                if (statement != null){
                    statement.close();
                }
            }
        }
        finally {
            if (connection != null){
                connection.close();
            }
        }
        return films;
    }
}
