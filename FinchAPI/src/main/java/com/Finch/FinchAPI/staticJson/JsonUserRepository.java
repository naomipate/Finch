package com.Finch.FinchAPI.repositories;

import com.Finch.FinchAPI.config.DummyDataStore;
import com.Finch.FinchAPI.domain.User;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class JsonUserRepository implements UserRepository {
    private final DummyDataStore dataStore;

    public JsonUserRepository(DummyDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(dataStore.nextUserId());
        }
        dataStore.users().put(user.getId(), copy(user));
        return copy(dataStore.users().get(user.getId()));
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(dataStore.users().get(id)).map(this::copy);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return dataStore.users().values().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .map(this::copy);
    }

    @Override
    public List<User> findAll() {
        return dataStore.users().values().stream().map(this::copy).toList();
    }

    private User copy(User user) {
        return new User(user.getId(), user.getUsername(), user.getEmail(), user.getPassword());
    }
}
