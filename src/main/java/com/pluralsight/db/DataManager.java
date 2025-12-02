package com.pluralsight.db;

import com.pluralsight.model.Actor;
import com.pluralsight.model.Film;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private DataSource dataSource;

    public DataManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Actor> getActorByLastName(String lastNameToSearch){
        List<Actor> actors = new ArrayList<>();
        String actorQuery = "SELECT actor_id, first_name, last_name \n" +
                "FROM sakila.actor\n" +
                "where last_name = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(actorQuery)){

            preparedStatement.setString(1, lastNameToSearch);
            try (ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()){
                    do {
                        int actorIDToSearch = resultSet.getInt("actor_id");
                        String actorFirstName = resultSet.getString("first_name");
                        String actorLastName = resultSet.getString("last_name");

                        actors.add(new Actor(actorIDToSearch, actorFirstName, actorLastName));
                    }while (resultSet.next());
                } else {
                    System.out.println("No Actors found");
                }
            }
        } catch (Exception ex) {
            System.err.println("An error has occurred!");
            ex.printStackTrace();
        }
        return actors;
    }

    public List<Film> getFilmByName (String firstNameToSearch, String lastNameToSearch){
        List<Film> films = new ArrayList<>();
        String filmQuery = """
                SELECT f.film_id, f.title, f.`description`, f.release_year, f.length
                FROM actor a
                join film_actor fa on a.actor_id = fa.actor_id
                join film f on fa.film_id = f.film_id
                where last_name like ?
                and first_name like ?
                """;


        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(filmQuery)){

            preparedStatement.setString(1, lastNameToSearch);
            preparedStatement.setString(2, firstNameToSearch);

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()){

                    do {
                        int filmID = resultSet.getInt("film_id");
                        String title = resultSet.getString("title");
                        String description = resultSet.getString("description");
                        int releaseYear = resultSet.getInt("release_year");
                        int length = resultSet.getInt("length");

                        films.add(new Film(filmID, title, description, releaseYear, length));
                    } while (resultSet.next());

                } else {
                    System.out.println("Film not found!");
                }
            }

        } catch (Exception ex) {
            System.err.println("An error has occurred!");
            ex.printStackTrace();
        }
        return films;
    }
}
