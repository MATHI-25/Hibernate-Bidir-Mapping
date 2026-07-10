package jdbc.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import jdbc.exception.InternalServiceException;
public class PropertiesConfig {
    private static final Properties PROPERTIES = new Properties();
    private static final PropertiesConfig INSTANCE = new PropertiesConfig();
    private PropertiesConfig() {
        List<String> filesToLoad = Arrays.asList("message.properties");
        for (String fileName : filesToLoad) {
            try (InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream(fileName)) {
                if (inputStream != null) {
                    PROPERTIES.load(inputStream);
                } else {

                    throw new InternalServiceException("Failed to load " + fileName);
                }
            } catch (IOException e) {
                throw new InternalServiceException(e.getMessage());
            }
        }
    }
    public static PropertiesConfig getInstance() {
        return INSTANCE;
    }

    public String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }

}