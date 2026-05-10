package folders.layers.services;

import folders.Dtos.UserDto.NewUserDto;
import folders.Dtos.UserDto.UserDto;
import folders.layers.entities.UserEntity;
import folders.layers.repositories.UserRepository;
import folders.utilitiesConfigrations.utils.RunTimeExceptionManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {


    //dependencie Injection
    private final ModelMapper modelMapper;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    //New user save in DB
    public String saveNewUserInDB(NewUserDto user) {
        UserEntity existingUser = userRepository.findUserByUsername(user.getUsername());

        if (existingUser != null) {
            throw new RunTimeExceptionManager("USER ALREADY EXISTS");
        }

        UserEntity newUser = modelMapper.map(user, UserEntity.class);
        newUser.setCreatedAt(new Date());
        System.out.println(newUser.getCreatedAt());
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));

        userRepository.save(newUser);
        return "USER REGISTERED SUCCESSFULLY";
    }


    //Find user in DB
    public UserDto findByUsername(String username) {
        UserEntity dbUser = userRepository.findUserByUsername(username);
        if (dbUser == null) {
            throw new RunTimeExceptionManager("USER NOT FOUND");
        }
        return modelMapper.map(dbUser, UserDto.class);
    }

    //Update User Details
    public void updateUser(String username, UserDto userDto) {
        String usernam;
        UserEntity userByUsername = userRepository.findUserByUsername(username);
        if (userDto == null || userByUsername == null && userByUsername.getId().isEmpty()) {
            throw new RunTimeExceptionManager("userName Not Found");
        }
        userByUsername.setUsername(userDto.getUsername());
        userByUsername.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userByUsername.setEmail(userDto.getEmail());
        userByUsername.setUpdatedAt(new Date());
        UserEntity map = modelMapper.map(userDto, UserEntity.class);
        userRepository.save(map);
    }

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteAllUsers() {
        userRepository.deleteAll();
    }
}