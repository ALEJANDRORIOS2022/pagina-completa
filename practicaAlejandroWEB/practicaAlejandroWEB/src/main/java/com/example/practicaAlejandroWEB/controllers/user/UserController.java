package com.example.practicaAlejandroWEB.controllers.user;

import com.example.practicaAlejandroWEB.dto.UserForClientDto;
import com.example.practicaAlejandroWEB.models.users.BeanUser;
import com.example.practicaAlejandroWEB.models.users.UserRepository;
import com.example.practicaAlejandroWEB.services.user.UserService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin({"*"})
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserForClientDto> getAll(){
        return userService.getAll();
    }

}
