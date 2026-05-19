package project.helpers.userdto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.util.Date;

@Getter
@Setter
public class UpdateUserDto {

    @Size(min=8,max=20)
    private String username;
    private String firstname;
    private String lastname;
    @Size(min = 10, max = 10, message = "Please Check Number")
    private String mobilenumber;

    private String address;
    @Length(min = 8, max = 20)
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$",
            message = "Password must be Unique")
    private String password;
    @Email
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@[Gg][Mm][Aa][Ii][Ll]\\.[Cc][Oo][Mm]$",
            message = "Only Gmail address is allowed"
    )
    private String email;
    private Date CreatedAt;
    private Date UpdatedAt;

}
