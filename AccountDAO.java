
package fakeaccount.dao;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import fakeaccount.model.SocialMediaAccount;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/project";

    private static final String USER = "root";

    private static final String PASSWORD = "sql123";

    public void saveAccount(SocialMediaAccount account,
            int score, String result) {

        String sql = "INSERT INTO social_media_accounts "
                + "(username, followers, following, total_posts, "
                + "account_age, has_profile_picture, "
                + "suspicious_score, detection_result) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL Driver loaded successfully!");

            try (Connection connection =
                    DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement statement =
                    connection.prepareStatement(sql)) {
            	System.out.println("MySQL database connected successfully!");

            	statement.setString(1, account.getUsername());
            	statement.setInt(2, account.getFollowers());
            	statement.setInt(3, account.getFollowing());
            	statement.setInt(4, account.getTotalPosts());
            	statement.setInt(5, account.getAccountAge());
            	statement.setBoolean(6, account.isHasProfilePicture());
            	statement.setInt(7, score);
            	statement.setString(8, result);

            	int rows = statement.executeUpdate();

            	System.out.println("Rows inserted: " + rows);
            	System.out.println("Account saved successfully!");
            } // Closes inner try-with-resources

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Database error: " + e.getMessage());

        } // Closes catch
        
    }
    public List<SocialMediaAccount> getAllAccounts() {

        List<SocialMediaAccount> accounts = new ArrayList<>();

        String sql = "SELECT * FROM social_media_accounts";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection =
                    DriverManager.getConnection(URL, USER, PASSWORD);

                 PreparedStatement statement =
                    connection.prepareStatement(sql);

                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    SocialMediaAccount account =
                        new SocialMediaAccount(
                            resultSet.getString("username"),
                            resultSet.getInt("followers"),
                            resultSet.getInt("following"),
                            resultSet.getInt("total_posts"),
                            resultSet.getInt("account_age"),
                            resultSet.getBoolean("has_profile_picture")
                        );

                    accounts.add(account);
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("History error: " + e.getMessage());
        }

        return accounts;
    }
}