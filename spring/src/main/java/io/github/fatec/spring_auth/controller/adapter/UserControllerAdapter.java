package io.github.fatec.spring_auth.controller.adapter;

import io.github.fatec.entity.User;
import io.github.fatec.entity.enumerable.Roles;
import io.github.fatec.spring_auth.controller.request.UserRequest;

public final class UserControllerAdapter {

    private UserControllerAdapter() {
    }

    public static User cast(UserRequest request) {
        Roles role = request.role() != null ? request.role() : Roles.USER;
        return new User(
                null,
                request.email(),
                request.password(),
                new Roles[] { role });
    }
}
