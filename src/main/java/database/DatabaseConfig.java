package database;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class DatabaseConfig{
    private static final Properties properties = new Properties();

    static {
        try(FileInputStream file = new FileInputStream("src/main/java/.env")){
            properties.load(file);
        }catch(IOException ex){
            throw new RuntimeException("Unable to load .env file");
        }
    }

    public static String getUrl(){
        return properties.getProperty("DB_URL");
    }

    public static String getUsername(){
        return properties.getProperty("DB_USERNAME");
    }

    public static String getPassword(){
        return properties.getProperty("DATABASE_PASSWORD");
    }

}
