package folders.layers.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "Blogs")
public class BlogsEntity {
    @Id
    private String id;
    private String content;
    private String title;
}




































