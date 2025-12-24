package utils;/*
 * @created 23/12/2025 - 9:27 AM
 * @author Dinu
 */

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigManager {
    private static Properties prop;
    static {
        try{
            prop = new Properties();
            prop.load(new FileInputStream("src/test/resources/config.properties"));
        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public static String get(String key){
        return prop.getProperty(key);
    }
}
