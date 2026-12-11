package com.pokemon_backend.infraestructura;

import com.pokemon_backend.domain.Operation;
import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OperationRepository {

    private final JdbcTemplate jdbcTemplate;

    public OperationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Crea la tabla automáticamente al arrancar si no existe
    @PostConstruct
    public void init() {
        jdbcTemplate.execute("""
            CREATE TABLE IF NOT EXISTS operations (
                id TEXT,
                sign TEXT NOT NULL,
                left_operator REAL NOT NULL,
                right_operator REAL NOT NULL,
                result REAL NOT NULL
            )
        """);
    }

    public List<Operation> getAll() {
        String sql = "SELECT id, sign, left_operator, right_operator, result FROM operations";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Operation(
                rs.getString("id"),
                rs.getString("sign"),
                rs.getDouble("left_operator"),
                rs.getDouble("right_operator"),
                rs.getDouble("result")
        ));
    }

    public void insert(Operation operation) {
        String sql = "INSERT INTO operations (id, sign, left_operator, right_operator, result) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(
                sql,
                operation.getId(),
                operation.getSign(),
                operation.getLeft_operator(),
                operation.getRight_operator(),
                operation.getResult()
        );
    }
}
