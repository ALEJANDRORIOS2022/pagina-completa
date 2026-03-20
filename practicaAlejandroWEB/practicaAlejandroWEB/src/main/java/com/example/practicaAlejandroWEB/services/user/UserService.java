package com.example.practicaAlejandroWEB.services.user;

import com.example.practicaAlejandroWEB.dto.UserForClientDto;
import com.example.practicaAlejandroWEB.models.users.BeanUser;
import com.example.practicaAlejandroWEB.models.users.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    // trae todos los usuarios
    public List<UserForClientDto> getAll(){
        //estos son todos mis usuarios de mi base de datos
        List<BeanUser> users = userRepository.findAll();

        //lista para mis usuarios
        List<UserForClientDto> usersDto = new ArrayList<>();
        // mapear los datos de user a userdto
        for (BeanUser user: users){
            UserForClientDto userDto = new UserForClientDto();
            userDto.setUsername(user.getUsername());
            userDto.setEmail(user.getEmail());
            userDto.setEnabled(user.isEnabled());
            userDto.setRole(user.getRole());

            usersDto.add(userDto);

        }

        return usersDto;
    }

}
