package org.test.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.test.repository.model.UserDO;

import java.util.List;

public interface UserRepo extends MongoRepository<UserDO, String> {
    List<UserDO> findAll();
}
