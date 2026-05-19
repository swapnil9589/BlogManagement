package project.layers.controllers;


import project.helpers.userdto.NewUserDto;
import project.helpers.userdto.UpdateUserDto;
import project.helpers.userdto.UserDto;
import project.layers.entities.UserEntity;
import project.layers.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api-v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<UserDto> getUserByUsername(Authentication authorization) {
        String username = authorization.getName();
        UserDto byUsername = userService.findByUsername(username);
        return ResponseEntity.ok(byUsername);
    }


    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@RequestBody @Valid NewUserDto user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.saveNewUserInDB(user));
    }


    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request, HttpServletResponse response) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            new SecurityContextLogoutHandler().logout(request, response, authentication);
        }
        return ResponseEntity.ok("Logged out successfully");
    }

    @GetMapping("/getall")
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @DeleteMapping
    public ResponseEntity<String> deleteAllUsers() {
        userService.deleteAllUsers();
        return ResponseEntity.ok("ALL USERS DELETED SUCCESSFULLY");
    }

    @PutMapping
    public String updateuserDetail(Authentication authentication, @RequestBody @Valid UpdateUserDto user) {
        String username = authentication.getName();
        return userService.updateUser(username, user);
    }
}