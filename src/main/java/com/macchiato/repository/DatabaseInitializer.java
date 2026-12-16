package com.macchiato.repository;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
public class DatabaseInitializer {
    public static void initialize() throws SQLException, IOException{
        Path caminho = Path.of("db/migration/V1__create_usuarios.sql");
        String sql = Files.readString(caminho);
        try (Connection conn = ConnectionFactory.getConnection();
        Statement sttm = conn.createStatement();){
        sttm.execute(sql);
        }
    }
}
