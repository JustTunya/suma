package edu.bbte.suma.backend.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class PropertyProvider {
    private static final Properties PROPS = load("/suma.properties");
    private static final Properties DOT_ENV = loadDotEnv();

    private PropertyProvider() {
    }

    /** Lookup order: env var SUMA_KEY, ./.env, suma.properties. */
    public static String get(String key) {
        String envKey = "SUMA_" + key.toUpperCase().replace('.', '_');
        String value = System.getenv(envKey);
        if (value == null) {
            value = DOT_ENV.getProperty(envKey);
        }
        return value != null ? value : PROPS.getProperty(key);
    }

    public static int getInt(String key) {
        String value = get(key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Property '" + key + "' must be an integer, got: " + value, e);
        }
    }

    private static Properties load(String resource) {
        Properties props = new Properties();
        try (InputStream in = PropertyProvider.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException(resource + " not found on classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + resource, e);
        }
        return props;
    }

    private static Properties loadDotEnv() {
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(Path.of(".env"))) {
            props.load(in);
        } catch (IOException e) {
            // no .env file: env vars and suma.properties still apply
        }
        return props;
    }
}
