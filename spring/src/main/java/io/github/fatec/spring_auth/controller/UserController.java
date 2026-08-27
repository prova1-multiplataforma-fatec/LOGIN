package io.github.fatec.spring_auth.controller;

import io.github.fatec.entity.User;
import io.github.fatec.repository.UserRepository;
import io.github.fatec.spring_auth.controller.adapter.UserControllerAdapter;
import io.github.fatec.spring_auth.controller.request.UserRequest;
import io.github.fatec.spring_auth.controller.response.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("user/save")
    public UserResponse save(@RequestBody UserRequest request) {
        User save = userRepository.save(UserControllerAdapter.cast(request));
        return new UserResponse(save.id(), save.email(), save.roles());
    }
}
