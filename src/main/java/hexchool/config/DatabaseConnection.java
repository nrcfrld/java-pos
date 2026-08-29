package hexchool.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    private final String url = "jdbc:postgresql://localhost:5432/pos_java?user=postgres&password=";
    private Connection conn;

    public String getUrl() {
        return url;
    }

    public DatabaseConnection(){
        try{
            Connection conn = DriverManager.getConnection(this.url);
            this.conn = conn;
        } catch (Exception e) {
             throw new RuntimeException("Error connecting to database", e);
        }
    }

    public Connection getConnection(){
        return this.conn;
    }
}
