package edu.bbte.suma.backend.repository.memory;

import edu.bbte.suma.backend.repository.RepositoryFactory;
import edu.bbte.suma.backend.repository.UserRepository;

public class MemoryRepositoryFactory extends RepositoryFactory {
    private final UserRepository userRepository = new MemoryUserRepository();

    @Override
    public UserRepository getUserRepository() {
        return userRepository;
    }
}
