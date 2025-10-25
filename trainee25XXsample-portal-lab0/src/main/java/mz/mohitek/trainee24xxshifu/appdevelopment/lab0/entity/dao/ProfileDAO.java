package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao;

import java.sql.SQLException;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.ProfileEntity;

public interface ProfileDAO {
    ProfileEntity readProfileEntity(String code) throws SQLException;
    void create(ProfileEntity o);
    void update(ProfileEntity newO, ProfileEntity oldO);
    boolean delete(String code, ProfileEntity o);
}