package folders.layers.repositories;

import folders.layers.entities.BlogsEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogsRepository extends MongoRepository<BlogsEntity, String> {

}
