package Myproject.userentity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
@Data
public class UserEntity {
    @Id
    String id;
    @Indexed(unique = true)
    String username;
    String password;
    String email;
    LocalDateTime dateandtime;

}