package org.test.service;

import org.springframework.stereotype.Service;
import org.test.model.User;

import java.util.List;

@Service
public interface UserService {
    public User createUser(User user);

    List<User> fetchUsers();
}
