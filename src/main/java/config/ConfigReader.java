package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties configProperties =
            new Properties();

    private static final Properties sauceProperties =
            new Properties();

    static {

        try {

            // Load config.properties
            InputStream configFile =
                    ConfigReader.class
                            .getClassLoader()
                            .getResourceAsStream(
                                    "config.properties");

            if (configFile == null) {
                throw new RuntimeException(
                        "config.properties not found");
            }

            configProperties.load(configFile);

            // Load sauce.properties
            InputStream sauceFile =
                    ConfigReader.class
                            .getClassLoader()
                            .getResourceAsStream(
                                    "sauce.properties");

            if (sauceFile == null) {
                throw new RuntimeException(
                        "sauce.properties not found");
            }

            sauceProperties.load(sauceFile);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load configuration files",
                    e);
        }
    }

    public static String get(String key) {

        String value =
                configProperties.getProperty(key);

        return resolveEnvironmentVariable(value);
    }

    public static String getSauce(String key) {

        String value =
                sauceProperties.getProperty(key);

        return resolveEnvironmentVariable(value);
    }

    private static String resolveEnvironmentVariable(
            String value) {

        if (value == null) {
            return null;
        }

        if (value.startsWith("${")
                && value.endsWith("}")) {

            String environmentVariable =
                    value.substring(
                            2,
                            value.length() - 1);

            String environmentValue =
                    System.getenv(
                            environmentVariable);

            if (environmentValue == null) {

                throw new RuntimeException(
                        "Environment variable not found: "
                                + environmentVariable);
            }

            return environmentValue;
        }

        return value;
    }
}