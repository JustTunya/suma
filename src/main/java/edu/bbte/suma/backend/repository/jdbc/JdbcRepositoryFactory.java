package edu.bbte.suma.backend.repository.jdbc;

import edu.bbte.suma.backend.repository.RepositoryFactory;
import edu.bbte.suma.backend.repository.UserRepository;

public class JdbcRepositoryFactory extends RepositoryFactory {
    private final UserRepository userRepository = new JdbcUserRepository();

    @Override
    public UserRepository getUserRepository() {
        return userRepository;
    }
}
