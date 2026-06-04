package com.sliit.autocarepro.Repository;

import com.sliit.autocarepro.Model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    // Spring Data automatically provides: save, findAll, findById, deleteById
    Optional<User> findByEmail(String email);
}