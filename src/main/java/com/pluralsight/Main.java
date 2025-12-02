package com.pluralsight;

import com.pluralsight.db.DataManager;
import com.pluralsight.model.Actor;
import com.pluralsight.model.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("User and Password are needed to connect to the database!");
            System.exit(1);
        }

        String username = args[0];
        String password = args[1];

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        DataManager dataManager = new DataManager(dataSource);

        Scanner scanner = new Scanner(System.in);
        System.out.print("What is the last name of the actor: ");
        String lastNameToSearch = scanner.nextLine();

        List<Actor> actorList = dataManager.getActorByLastName(lastNameToSearch);
        actorList.forEach(System.out::println);

        System.out.print("What is the first name of the actor you want the movies for: ");
        String firstNameToSearch = scanner.nextLine();

        List<Film> filmList = dataManager.getFilmByName(firstNameToSearch, lastNameToSearch);
        filmList.forEach(System.out::println);
    }
}
