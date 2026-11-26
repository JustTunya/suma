package edu.bbte.suma.backend.repository.memory;

import edu.bbte.suma.backend.model.User;
import edu.bbte.suma.backend.repository.UserRepository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class MemoryUserRepository implements UserRepository {
    private final Map<String, User> usersByUid = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public void save(User user) {
        user.setId(nextId.getAndIncrement());
        usersByUid.put(user.getUid(), user);
    }

    @Override
    public Optional<User> findByUid(String uid) {
        return Optional.ofNullable(usersByUid.get(uid));
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return usersByUid.values().stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst();
    }
}
