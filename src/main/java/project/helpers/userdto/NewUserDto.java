package project.helpers.userdto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewUserDto {

    @NotBlank(message = "USERNAME MUST BE REQUIRED")
    @Length(min = 8, max = 20)
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$"
            , message = "USERNAME MUST BE INCLUDING UPPERCASE,SPECIAL CHRACTOR,NUMBER ")
    private String username;
    private String firstname;
    private String lastname;
    private String address;
    @NotBlank(message = "PASSWORD MUST BE REQUIRED")
    @Length(min = 8, max = 20)
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$"
            , message = "PASSWORD MUST BE INCLUDING UPPERCASE,SPECIAL CHRACTOR,NUMBER")
    private String password;

    @Email()
    private String email;

    @Length(min = 10, max = 10)
    private String mobilenumber;

    @DateTimeFormat
    private Date CreatedAt;

    @DateTimeFormat
    private Date UpdatedAt;
}
