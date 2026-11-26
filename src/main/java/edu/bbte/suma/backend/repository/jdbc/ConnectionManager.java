package edu.bbte.suma.backend.repository.jdbc;

import edu.bbte.suma.backend.repository.RepositoryException;
import edu.bbte.suma.backend.utils.PropertyProvider;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.LinkedList;

public class ConnectionManager {
    private static final String DRIVER = PropertyProvider.get("db.driver");
    private static final String URL = PropertyProvider.get("db.url");
    private static final String USER = PropertyProvider.get("db.user");
    private static final String PASSWORD = PropertyProvider.get("db.password");
    private static final int POOL_SIZE = PropertyProvider.getInt("db.pool.size");

    private static ConnectionManager instance;
    private final LinkedList<Connection> pool = new LinkedList<>();

    private ConnectionManager() {
        try {
            Class.forName(DRIVER);
            for (int i = 0; i < POOL_SIZE; i++) {
                pool.add(DriverManager.getConnection(URL, USER, PASSWORD));
            }
        } catch (ClassNotFoundException | SQLException e) {
            pool.forEach(ConnectionManager::closeQuietly);
            throw new RepositoryException("Could not open database connections (check db.* settings): "
                    + e.getMessage(), e);
        }
    }

    public static synchronized ConnectionManager getInstance() {
        if (instance == null) {
            instance = new ConnectionManager();
        }
        return instance;
    }

    public synchronized Connection getConnection() throws InterruptedException {
        while (pool.isEmpty()) {
            wait();
        }
        return pool.removeFirst();
    }

    public synchronized void release(Connection connection) {
        pool.addLast(connection);
        notify();
    }

    private static void closeQuietly(Connection connection) {
        try {
            connection.close();
        } catch (SQLException ignored) {
            // already failing; nothing useful to do
        }
    }
}
