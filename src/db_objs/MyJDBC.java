package db_objs;
/*
    JDBC is used to interact with our MySql Database to perform activities such as retrieving and updating our db
 */

import java.math.BigDecimal;
import java.sql.*;

public class MyJDBC {
    // Database configurations
    private static final String  DB_URL = "jdbc:mysql://127.0.0.1:3306/bankapp";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "7w899a9ad13";

    public static User validateLogin(String username,String password){
        try {
            // Establish connection to the database using configurations
            Connection connection = DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD);

            // create sql query
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT * FROM users WHERE username = ? AND password = ? "
            );

            // Replace the ? with values
            // Parameter Index referring to the iteration of the ? so 1 is the  first ? and the 2 is the second
            preparedStatement.setString(1,"username");
            preparedStatement.setString(2,"password");

            // execute query and store into a result set
            ResultSet resultSet = preparedStatement.executeQuery();

            // next() returns true or false .
            // true - query returned data and result set now points to the first row.
            // false - query returned no data and result set equals to null.
            if (resultSet.next()){
                // success
                // get id
                int userId = resultSet.getInt("id");

                // Get current balance
                BigDecimal currentBalance = resultSet.getBigDecimal("current_balance");

                // Return user object
                return  new User(userId,username,password,currentBalance);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        // not valid user
        return null;
    }

    public static boolean register(String username,String password){
        try {
            // First we need to check if the username has already been taken
            if (!checkUser(username)){
                Connection connection = DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD);

                PreparedStatement preparedStatement = connection.prepareStatement(
                        "INSERT INTO users(username,password)"+
                                "VALUES(?,?"
                );

                preparedStatement.setString(1,username);
                preparedStatement.setString(2,password);

                preparedStatement.executeUpdate();
                return true;

            }
        }catch (SQLException e){
            e.printStackTrace(); // τα ιχνει του στακ
        }
        return false;
    }
        // Check if already exist in the db
        // true user exist
        // false user doesn't exist
    public static boolean checkUser(String username){
        try{
            Connection connection = DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD);

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT * FROM users WHERE username = ?"
            );

            preparedStatement.setString(1,username);
            ResultSet resultSet = preparedStatement.executeQuery();

            // This means that the query returned no data meaning that the username is available
            if (!resultSet.next()){
                return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return true;
    }
}
