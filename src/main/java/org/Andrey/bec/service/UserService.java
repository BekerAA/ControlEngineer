package org.Andrey.bec.service;

import org.Andrey.bec.entity.User;

import java.util.List;

public interface UserService {
    void save(User user);

    void update(Long id ,User newUser);

    void delete(Long id);

    User findById(Long id);

    List<User> findAll();

    List<User> fidByIdOrAll(Long id);
}
