package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.domain.User;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryUserRepository implements UserRepository {
    private final ConcurrentHashMap<Long, User> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(sequence.getAndIncrement());
        }
        storage.put(user.getId(), copy(user));
        return copy(storage.get(user.getId()));
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(storage.get(id)).map(this::copy);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return storage.values().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .map(this::copy);
    }

    @Override
    public List<User> findAll() {
        return storage.values().stream().map(this::copy).toList();
    }

    private User copy(User user) {
        return new User(user.getId(), user.getUsername(), user.getEmail(), user.getPassword());
    }
}
