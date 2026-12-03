package classwork.sql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "";

        String selectAllFromUsers = "SELECT * FROM users";
        String selectFromUsersByEmail = "SELECT * FROM users WHERE email = ?";
        String selectFromUsersByEmailAndById = "SELECT * FROM users WHERE email = ? or id = ?";
        String insertIntoUsers = "INSERT INTO users (name, email) VALUES (?, ?)";
        String updateUsersEmailByEmail = "UPDATE users SET email = ? WHERE email = ?";
        String deleteFromUsersByEmail = "DELETE FROM users WHERE id = ?";
        String insertIntoUsersReturningId = "INSERT INTO users (name, email) VALUES (?, ?) RETURNING id";
        String selectFromUsersByEmailVulnerable = "SELECT * FROM users WHERE email = ? or '1' = '1'";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(selectFromUsersByEmailVulnerable);
//             ResultSet resultSet = statement.executeQuery();
        ) {
//            7. TRANSACTION
            connection.setAutoCommit(false); // после этого insert, update, delete запрос
                                             // не будут работать без connection.commit();
//            try {
                // withdraw(connection, fromId, amount);
                // deposit(connection, toId, amount);
                // connection.commit();
                // connection.setAutoCommit(true);
//            } catch (SQLException e) {
                // connection.rollback();
                // throw e;
//            }



//            6. INSERT INTO users (name, email) VALUES (?, ?) RETURNING id
//            statement.setString(1, "test1");
//            statement.setString(2, "test1@gmail.com");
//            ResultSet rs = statement.executeQuery();
//            if (rs.next()) {
//                System.out.println("ID : " + rs.getLong("id"));
//            }
//            rs.close();

//            5. DELETE FROM users WHERE email = ?
//            statement.setLong(1, 5);
//            int rowsAffected = statement.executeUpdate();
//            System.out.println("Rows affected : " + rowsAffected);

//            4. UPDATE users SET email = ? WHERE email = ?
//            statement.setString(1, "mariaSchwarz@gmail.com");
//            statement.setString(2, "sanzharIsCool@gmail.com");
//            int rowsAffected = statement.executeUpdate();
//            System.out.println("Rows affected : " + rowsAffected);

//            3. INSERT INTO users (name, email) VALUES (?, ?)
//            statement.setString(1, "Sanzhar");
//            statement.setString(2, "sanzharIsCool@gmail.com");
//            int rowsAffected = statement.executeUpdate();
//            System.out.println("Rows affected : " + rowsAffected);

//            2. SELECT * FROM users WHERE email = ?
//            statement.setString(1, "mariaSchwarz@gmail.com");
//            ResultSet resultSet = statement.executeQuery();
////            statement.setLong(2, 3);
//            if (resultSet.next()) {
//                User user = new User(
//                        resultSet.getLong("id"),
//                        resultSet.getString("name"),
//                        resultSet.getString("email")
//                );
//                System.out.println("User found : " + user);
//            } else {
//                System.out.println("User was not found(");
//            }
//            resultSet.close();

//            1. SELECT * FROM users
//            System.out.println("Connected!");
//            List<User> users = new ArrayList<>();
//
//            while (resultSet.next()) {
//                // Mapping
//                User user = new User(
//                        resultSet.getLong("id"),
//                        resultSet.getString("name"),
//                        resultSet.getString("email")
//                );
//                users.add(user);
//
////                long id = resultSet.getLong("id");
////                String name = resultSet.getString("name");
////                String email = resultSet.getString("email");
////                System.out.printf("%d | %s | %s\n", id, name, email);
//            }
//            System.out.println(users);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
