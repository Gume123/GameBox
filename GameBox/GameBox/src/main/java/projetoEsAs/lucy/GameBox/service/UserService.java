package projetoEsAs.lucy.GameBox.service;

import org.springframework.stereotype.Service;
import projetoEsAs.lucy.GameBox.entity.User;


import projetoEsAs.lucy.GameBox.controller.CreateUserDto;
import projetoEsAs.lucy.GameBox.entity.User;
import projetoEsAs.lucy.GameBox.repository.UserRepository;

import java.time.Instant;
import java.util.UUID;


@Service
public class UserService {

    private UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(CreateUserDto createUserDto) {
        //DTO -> entity
        var entity = new User(
                UUID.randomUUID(),
                createUserDto.username(),
                createUserDto.email(),
                createUserDto.password(),
                Instant.now(),
                null);

        userRepository.save(entity);
    }

}
