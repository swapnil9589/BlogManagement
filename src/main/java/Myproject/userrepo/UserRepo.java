package Myproject.userrepo;

import Myproject.userentity.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends MongoRepository<UserEntity, String> {
    public UserEntity findUserByusername(String id);
}