package config;

import org.yaml.snakeyaml.Yaml;
import java.io.InputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigLoader {

    private static EnvironmentConfig config;
    private static final Logger logger = LoggerFactory.getLogger(ConfigLoader.class);
    static {
        load();
    }

    public static void load() {


        String env = System.getProperty("env", "qa").toLowerCase();
        logger.info("Cargando ambiente: {}", env);

        String fileName = "config/" + env + ".yaml";

        Yaml yaml = new Yaml();

        try (InputStream input =
                     ConfigLoader.class
                             .getClassLoader()
                             .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new RuntimeException("Archivo YAML no encontrado: " + fileName);
            }

            config = yaml.loadAs(input, EnvironmentConfig.class);

        } catch (Exception e) {
            throw new RuntimeException("Error cargando configuración para entorno: " + env, e);
        }
    }

    public static EnvironmentConfig getConfig() {
        return config;
    }
}
