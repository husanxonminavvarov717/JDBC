package org.example;

import java.sql.*;

public class Database {

    String url = "jdbc:postgresql://localhost:5432/class9b25";
    String username = "postgres";
    String password = "root";

    public void createUser(Users users){

        try {
            Connection connection = DriverManager.getConnection(url , username, password);
            Statement statement = connection.createStatement();

            String query ="insert into users( id, firstname , lastname) values ( "
                    +users.getId()+",'"+
                    users.getFirstname()+"','"+
                    users.getLastname()+"');";

            statement.execute(query);
            System.out.println(" Saqlandi O`mruuum !!! ");



        } catch (SQLException e) {
            throw   new RuntimeException(e);
        }


    }

    public void readUser(){

        try {
            Connection connection = DriverManager.getConnection(url , username, password);
            Statement statement = connection.createStatement();

            String quary = " select * from users ";

            ResultSet resultSet = statement.executeQuery(quary);
            while (resultSet.next()){
                long id = resultSet.getLong(1);
                String firstname = resultSet.getString(2);
                String lastname = resultSet.getString(3);

                Users users = new Users(id , firstname, lastname);
                System.out.println(users);


            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }


}
