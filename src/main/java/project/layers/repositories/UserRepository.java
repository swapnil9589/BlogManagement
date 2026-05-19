package project.layers.repositories;

import project.layers.entities.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<UserEntity, String> {
    UserEntity findUserByUsername(String id);
    Boolean existsByusername(String id);
}