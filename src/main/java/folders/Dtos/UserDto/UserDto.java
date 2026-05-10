package folders.Dtos.UserDto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private String id;
    @Length(max = 10)
    @NotBlank
    private String username;
    private String email;
    private LocalDateTime CreatedAt;
    private LocalDateTime UpdatedAt;
    private String password;
}
