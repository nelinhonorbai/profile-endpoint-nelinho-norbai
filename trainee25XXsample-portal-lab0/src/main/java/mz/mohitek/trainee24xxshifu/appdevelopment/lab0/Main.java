package mz.mohitek.trainee24xxshifu.appdevelopment.lab0;

import java.sql.SQLException;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.UserEntity;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao.UserDAOImpl;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        System.out.println("Lab0 - Bem vindo ao Lab0");
        
        UserDAOImpl userDao = new UserDAOImpl();
        UserEntity user1 = userDao.readUserEntity("trainee");
        System.out.println(user1);
    }
}