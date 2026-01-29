package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Utils {
    public static String getpfdata(String key) throws IOException {
        FileInputStream file=new FileInputStream("C:\\Users\\admin\\IdeaProjects\\Avdhut\\src\\main\\java\\Config\\prop.properties");
        Properties prop=new Properties();
        prop.load(file);
        String value=prop.getProperty(key);
        return value;
    }
}
