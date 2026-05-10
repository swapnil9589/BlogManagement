package folders.utils;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewUserDto {

    @NotBlank(message = "USERNAME MUST BE REQUIRED")
    @Length(min = 8, max = 20)
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$",
            message = "USERNAME MUST BE INCLUDING UPPERCASE,SPECIAL CHRACTOR,NUMBER "
    )
    private String username;


    @NotBlank(message = "PASSWORD MUST BE REQUIRED")
    @Length(min = 8, max = 20)
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$",
            message = "PASSWORD MUST BE INCLUDING UPPERCASE,SPECIAL CHRACTOR,NUMBER"
    )
    private String password;

    @Email()
    private String email;

    private LocalDateTime CreatedAt;
    private LocalDateTime UpdatedAt;
}
