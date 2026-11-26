package edu.bbte.suma.backend.repository;

import edu.bbte.suma.backend.utils.PropertyProvider;
import edu.bbte.suma.backend.repository.jdbc.JdbcRepositoryFactory;
import edu.bbte.suma.backend.repository.memory.MemoryRepositoryFactory;

public abstract class RepositoryFactory {
    private static RepositoryFactory instance;

    public static synchronized RepositoryFactory getInstance() {
        if (instance == null) {
            instance = "memory".equalsIgnoreCase(PropertyProvider.get("repository"))
                    ? new MemoryRepositoryFactory()
                    : new JdbcRepositoryFactory();
        }
        return instance;
    }

    public abstract UserRepository getUserRepository();
}
