package org.test.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.test.model.User;
import org.test.repository.model.UserDO;

@Service
public class UserMapper {
    public User convertDOtoDTO(UserDO userDO) {
        User user = new User();
        BeanUtils.copyProperties(userDO, user);
        return user;
    }
}
