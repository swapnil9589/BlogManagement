package folders.services;

import folders.entities.UserEntity;
import folders.repositories.UserRepository;
import folders.utils.NewUserDto;
import folders.utils.RunTimeExceptionManager;
import folders.utils.UserDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final ModelMapper modelMapper;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public UserDto findByUsername(String username) {
        UserEntity dbUser = userRepository.findUserByUsername(username);
        if (dbUser == null) {
            throw new RunTimeExceptionManager("USER NOT FOUND");
        }
        return modelMapper.map(dbUser, UserDto.class);
    }

    public String saveUserInDB(NewUserDto user) {
        UserEntity newUser = modelMapper.map(user, UserEntity.class);
        UserEntity existingUser = userRepository.findUserByUsername(newUser.getUsername());
        if (existingUser != null) {
            throw new RunTimeExceptionManager("USER ALREADY EXISTS");
        }
        newUser.setCreatedAt(LocalDateTime.now());
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));

        userRepository.save(newUser);
        return "USER REGISTERED SUCCESSFULLY";
    }

    public String updateUser(String username, UserDto userDto) {
        String usernam;
        UserEntity userByUsername = userRepository.findUserByUsername(username);
        if (userDto == null || userByUsername == null && userByUsername.getId().isEmpty()) {
            throw new RunTimeExceptionManager("userName Not Found");
        }
        userByUsername.setUsername(userDto.getUsername());
        userByUsername.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userByUsername.setEmail(userDto.getEmail());
        userByUsername.setUpdatedAt(LocalDateTime.now());
        UserEntity map = modelMapper.map(userDto, UserEntity.class);
        userRepository.save(map);
        return "User Update Successfully";
    }

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteAllUsers() {
        userRepository.deleteAll();
    }
}