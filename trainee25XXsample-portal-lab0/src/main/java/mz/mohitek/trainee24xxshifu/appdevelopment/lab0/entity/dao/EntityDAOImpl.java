package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public abstract class EntityDAOImpl<T extends Serializable, PK extends Serializable> implements EntityDAO<T, PK> {

    private Connection connection;
    protected PreparedStatement preparedStmt;
    protected String[] fieldNames;
    protected String parameters;
    private Class<T> clazz;
    private String tablename;

    public EntityDAOImpl(final String tablename, final Class<T> clazz, final String[] fieldNames)
            throws ClassNotFoundException, SQLException {
        this.clazz = clazz;
        this.tablename = tablename;
        this.fieldNames = fieldNames;
        Class.forName("com.mysql.cj.jdbc.Driver");
        this.connection = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/trainee25xxnelinhonorbai_db_v",
            "trainee25xxnelinhonorbai",
            "da");
    }

    @Override
    public ResultSet read(final PK id) throws SQLException {
        final String query = "SELECT * FROM ".concat(this.tablename)
                .concat(" WHERE ").concat(fieldNames[0]).concat(" = ?");
        this.preparedStmt = connection.prepareStatement(query, fieldNames);
        this.addParameter(id);
        return this.preparedStmt.executeQuery();
    }

    @Override
    public ResultSet read(final String value, final String clauses) throws SQLException {
        final String query = "SELECT * FROM ".concat(this.tablename)
                .concat(" WHERE ").concat(clauses);
        this.preparedStmt = connection.prepareStatement(query, fieldNames);
        this.addParameter(value);
        return this.preparedStmt.executeQuery();
    }

    @Override
    public ResultSet list(final String clauses) throws SQLException {
        final String query = "SELECT * FROM ".concat(this.tablename)
                .concat(" WHERE ").concat(clauses);
        this.preparedStmt = connection.prepareStatement(query, fieldNames);
        return this.preparedStmt.executeQuery();
    }

    @Override
    public void create(final T o, final String parameters) throws SQLException {
        String query = "INSERT INTO " + this.tablename + " VALUES (" + parameters + ")";
        this.preparedStmt = this.connection.prepareStatement(query);
        this.addParameter(o);
        this.preparedStmt.executeUpdate();
    }

    @Override
    public void update(T newO, T oldO) {
        try {
            String query = "UPDATE " + this.tablename + " SET active = ? WHERE " + fieldNames[0] + " = ?";
            this.preparedStmt = this.connection.prepareStatement(query);
            this.addParameter(newO);
            this.addParameter(oldO);
            this.preparedStmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean delete(PK id, T o) {
        try {
            String query = "DELETE FROM " + this.tablename + " WHERE " + fieldNames[0] + " = ?";
            this.preparedStmt = this.connection.prepareStatement(query);
            this.addParameter(id);
            int rows = this.preparedStmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    protected abstract <T> void addParameter(T o);
}