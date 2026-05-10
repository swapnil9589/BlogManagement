package folders.layers.controllers;


import folders.Dtos.UserDto.NewUserDto;
import folders.Dtos.UserDto.UserDto;
import folders.layers.entities.UserEntity;
import folders.layers.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api-v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    @Value("%{blogDB}")
    String dbvalue;


    @GetMapping("/username/{username}")
    public ResponseEntity<UserDto> getUserByUsername(@PathVariable String username) {
        return ResponseEntity.ok(userService.findByUsername(username));
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@RequestBody @Valid NewUserDto user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.saveNewUserInDB(user));
    }

    @GetMapping
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @DeleteMapping
    public ResponseEntity<String> deleteAllUsers() {
        userService.deleteAllUsers();
        return ResponseEntity.ok("ALL USERS DELETED SUCCESSFULLY");
    }

    @PutMapping
    public Boolean updateUser(@PathVariable String username, UserDto user) {
        userService.updateUser(username, user);
        return true;
    }

}