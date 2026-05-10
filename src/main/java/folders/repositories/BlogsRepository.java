package folders.repositories;

import folders.entities.BlogsEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogsRepository extends MongoRepository<BlogsEntity, String> {
//    public BlogsEntity FindUserById(String id);
}

