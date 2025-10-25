package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao;

import java.sql.*;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.ProfileEntity;

public class ProfileDAOImpl implements ProfileDAO {
    private Connection connection;

    public ProfileDAOImpl() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        this.connection = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/trainee25xxnelinhonorbai_db_v",
            "trainee25xxnelinhonorbai",
            "da");
    }

    @Override
    public ProfileEntity readProfileEntity(String code) throws SQLException {
        String query = "SELECT * FROM profile WHERE code = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, code);
        ResultSet rSet = stmt.executeQuery();
        
        if (rSet.next()) {
            return new ProfileEntity(rSet.getString("code"), true);
        } else {
            throw new SQLException("Profile not found with code: " + code);
        }
    }

    @Override
    public void create(ProfileEntity o) {
        try {
            String query = "INSERT INTO profile (code, active) VALUES (?, ?)";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, o.getCode());
            stmt.setBoolean(2, true);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(ProfileEntity newO, ProfileEntity oldO) {
        try {
            String query = "UPDATE profile SET active = ? WHERE code = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setBoolean(1, true);
            stmt.setString(2, oldO.getCode());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean delete(String code, ProfileEntity o) {
        try {
            String query = "DELETE FROM profile WHERE code = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, code);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}