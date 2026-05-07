package Myproject.UserController;

import Myproject.userentity.UserEntity;
import Myproject.userrepo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1")
public class UserController {
    private final UserRepo users;

    private final BCryptPasswordEncoder passencoder;

    @GetMapping
    public List<UserEntity> getuser() {
        List<UserEntity> all = users.findAll();
        if (all != null && !all.isEmpty()) return all;
        throw new NullPointerException("");
    }

    @PostMapping
    public String userCreat(@RequestBody UserEntity user) {
        user.setDateandtime(LocalDateTime.now());
        user.setPassword(passencoder.encode(user.getPassword()));
        users.save(user);
        return "user created successfully";
    }
}
