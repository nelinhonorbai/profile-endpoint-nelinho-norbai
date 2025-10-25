package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao.ProfileDAOImpl;

public class ProfileDAOImplTest {

    private Connection connection;
        
    @Before
    public void setUp() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        this.connection = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/trainee25xxnelinhonorbai_db_v", 
            "trainee25xxnelinhonorbai", 
            "da"
        );
    } 
        
    @Test
    public void testReadProfileByCode() throws ClassNotFoundException, SQLException {
        new ProfileDAOImpl().readProfileEntity("ADMIN"); // ← CORRIGIDO: Use "ADMIN" que existe
    }
    
    @After
    public void onClose() throws SQLException {
        if (this.connection != null && !this.connection.isClosed()) {
            this.connection.close();
        }
    }
}