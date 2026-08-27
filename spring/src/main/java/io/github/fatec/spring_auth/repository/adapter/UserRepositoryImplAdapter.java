package io.github.fatec.spring_auth.repository.adapter;

import io.github.fatec.entity.User;
import io.github.fatec.spring_auth.repository.orm.UserOrm;
import org.springframework.security.crypto.password.PasswordEncoder;

public final class UserRepositoryImplAdapter {

    private UserRepositoryImplAdapter() {
    }

    public static UserOrm cast(User user, PasswordEncoder encoder) {
        return new UserOrm(
                user.id(),
                user.email(),
                encoder.encode(user.password()),
                user.roles());
    }

    public static User cast(UserOrm orm) {
        return new User(
                orm.id(),
                orm.username(),
                orm.password(),
                orm.roles());
    }
}
