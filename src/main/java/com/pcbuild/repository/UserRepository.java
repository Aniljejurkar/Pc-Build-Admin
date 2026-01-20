package com.pcbuild.repository;

import com.pcbuild.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

// This tells Spring to create all CRUD methods automatically
public interface UserRepository extends MongoRepository<User, String> {

    // Custom query method based on field "username"
    Optional<User> findByUsername(String username);
}
