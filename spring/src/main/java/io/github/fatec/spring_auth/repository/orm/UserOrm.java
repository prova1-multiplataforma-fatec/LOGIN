package io.github.fatec.spring_auth.repository.orm;

import io.github.fatec.entity.enumerable.Roles;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "user")
public record UserOrm(
        @Id
        String id,
        @Indexed(unique = true)
        String username,
        String password,
        Roles[] roles
) {
}
