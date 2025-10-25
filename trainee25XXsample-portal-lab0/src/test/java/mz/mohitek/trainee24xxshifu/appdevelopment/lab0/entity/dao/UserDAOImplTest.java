package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao;

import java.sql.SQLException;
import org.junit.Test;

public class UserDAOImplTest {
    @Test
    public void testReadUserByAccount() throws ClassNotFoundException, SQLException {
        new UserDAOImpl().readUserEntity("trainee");
    }
}