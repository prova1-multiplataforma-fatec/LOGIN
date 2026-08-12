package io.github.fatec.spring_auth.repository.orm;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "stats")
public record StatsOrm(
        @Id
        String id,
        @Indexed(unique = true)
        String userId,
        int level,
        int vitorias,
        int derrotas
) {
}
