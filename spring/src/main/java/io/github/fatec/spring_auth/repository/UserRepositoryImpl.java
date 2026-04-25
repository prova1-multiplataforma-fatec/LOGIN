package io.github.fatec.spring_auth.repository;

import io.github.fatec.entity.User;
import io.github.fatec.repository.UserRepository;
import io.github.fatec.spring_auth.repository.adapter.UserRepositoryImplAdapter;
import io.github.fatec.spring_auth.repository.client.UserRepositoryWithMongodb;
import io.github.fatec.spring_auth.repository.orm.UserOrm;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final PasswordEncoder passwordEncoder;
    private final UserRepositoryWithMongodb repository;

    public UserRepositoryImpl(PasswordEncoder passwordEncoder, UserRepositoryWithMongodb repository) {
        this.passwordEncoder = passwordEncoder;
        this.repository = repository;
    }

    @Override
    public User save(User user) {
        UserOrm orm = repository.save(UserRepositoryImplAdapter.cast(user, passwordEncoder));
        return UserRepositoryImplAdapter.cast(orm);
    }

    @Override
    public User findByUsername(String username) {
        Optional<UserOrm> optional = repository.findByUsername(username);
        if (optional.isEmpty()) {
            throw new UsernameNotFoundException("Usuario nao encontrado");
        }
        return UserRepositoryImplAdapter.cast(optional.get());
    }
}
