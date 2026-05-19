package project.layers.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Document(collection = "Users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserEntity {

    @Id
    private String id;
    @Indexed(unique = true)
    private String username;
    private String firstname;
    private String lastname;
    private String mobilenumber;
    private String address;
    private String password;
    private String email;
    private Date CreatedAt;
    private Date UpdatedAt;
    private List<String> blogsId = new ArrayList<>();
}