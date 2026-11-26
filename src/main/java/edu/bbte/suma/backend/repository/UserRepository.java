package edu.bbte.suma.backend.repository;

import edu.bbte.suma.backend.model.User;

import java.util.Optional;

public interface UserRepository extends BaseRepository<User> {
    Optional<User> findByUsername(String username);
}
