package io.github.fatec.spring_auth.controller.adapter;

import io.github.fatec.entity.Login;
import io.github.fatec.spring_auth.controller.request.LoginRequest;

public final class AuthControllerAdapter {

    private AuthControllerAdapter() {
    }

    public static Login cast(LoginRequest request) {
        return new Login(request.email(), request.password());
    }
}
