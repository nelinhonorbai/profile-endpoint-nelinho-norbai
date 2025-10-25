package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao;

import java.sql.SQLException;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.UserEntity;

public interface UserDAO {
    UserEntity readUserEntity(String username) throws SQLException;
    void create(UserEntity o);
    void update(UserEntity newO, UserEntity oldO);
    boolean delete(String username, UserEntity o);
}