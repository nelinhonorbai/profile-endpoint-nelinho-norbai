package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao;

import java.sql.*;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.UserEntity;

public class UserDAOImpl {
    
    public UserEntity readUserEntity(String username) throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/trainee25xxnelinhonorbai_db_v",
            "trainee25xxnelinhonorbai",
            "da");
            
        String query = "SELECT * FROM users WHERE username = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, username);
        ResultSet rSet = stmt.executeQuery();
        
        if (rSet.next()) {
            connection.close();
            return new UserEntity(1L, true); // ← CORRIGIDO: Use Long
        } else {
            connection.close();
            throw new SQLException("User not found with username: " + username);
        }
    }
}