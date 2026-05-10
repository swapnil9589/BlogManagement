package folders.layers.repositories;

import folders.layers.entities.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<UserEntity, String> {
    public UserEntity findUserByUsername(String id);
}