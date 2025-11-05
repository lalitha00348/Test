package org.test.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.test.mapper.UserMapper;
import org.test.model.User;
import org.test.repository.UserRepo;
import org.test.repository.model.UserDO;
import org.test.service.UserService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private UserMapper userMapper;

    @Override
    public User createUser(User user) {
        return null;
    }

    @Override
    public List<User> fetchUsers() {
        List<UserDO> users = userRepo.findAll();
        return users.stream().map(u -> userMapper.convertDOtoDTO(u)).collect(Collectors.toList());
    }
}
