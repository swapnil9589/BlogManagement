package project.layers.repositories;

import project.layers.entities.BlogsEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogsRepository extends MongoRepository<BlogsEntity, String> {

}
