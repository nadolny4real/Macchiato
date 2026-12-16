package com.macchiato;
import java.io.IOException;
import java.sql.SQLException;

import com.macchiato.repository.DatabaseInitializer;
public class Main {
    public static void main(String[] args) throws SQLException, IOException {

    DatabaseInitializer.initialize();

}
}
