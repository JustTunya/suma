package edu.bbte.suma.backend.repository.jdbc;

import edu.bbte.suma.backend.model.User;
import edu.bbte.suma.backend.repository.RepositoryException;
import edu.bbte.suma.backend.repository.UserRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class JdbcUserRepository implements UserRepository {
    private static final String INSERT_SQL = "INSERT INTO users (uid, username, password) VALUES (?, ?, ?)";
    private static final String SELECT_SQL = "SELECT id, uid, username, password FROM users WHERE ";

    @Override
    public void save(User user) {
        Connection connection = borrow();
        try (PreparedStatement statement =
                     connection.prepareStatement(INSERT_SQL, PreparedStatement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, user.getUid());
            statement.setString(2, user.getUsername());
            statement.setString(3, user.getPassword());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    user.setId(keys.getLong("id"));
                }
            }
        } catch (SQLException e) {
            throw new RepositoryException("Could not save user", e);
        } finally {
            ConnectionManager.getInstance().release(connection);
        }
    }

    @Override
    public Optional<User> findByUid(String uid) {
        return findBy("uid", uid);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return findBy("username", username);
    }

    private Optional<User> findBy(String column, String value) {
        Connection connection = borrow();
        try (PreparedStatement statement = connection.prepareStatement(SELECT_SQL + column + " = ?")) {
            statement.setString(1, value);
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setUid(rs.getString("uid"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                return Optional.of(user);
            }
        } catch (SQLException e) {
            throw new RepositoryException("Could not query user", e);
        } finally {
            ConnectionManager.getInstance().release(connection);
        }
    }

    private Connection borrow() {
        try {
            return ConnectionManager.getInstance().getConnection();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RepositoryException("Interrupted while waiting for a connection", e);
        }
    }
}
