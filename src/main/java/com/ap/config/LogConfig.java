package com.ap.config;

import com.ap.constant.LogLevel;

import java.io.InputStream;
import java.util.Map;

public class LogConfig {
    private static LogConfig instance;
    private Map<String, Object> config;
    
    private LogConfig() {
        loadConfig();
    }
    
    public static synchronized LogConfig getInstance() {
        if (instance == null) {
            instance = new LogConfig();
        }
        return instance;
    }
    
    @SuppressWarnings("unchecked")
    private void loadConfig() {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("application.yml")) {
            if (inputStream == null) {
                throw new RuntimeException("application.yml not found in classpath");
            }
            org.yaml.snakeyaml.Yaml yaml = new org.yaml.snakeyaml.Yaml();
            config = yaml.loadAs(inputStream, Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load configuration", e);
        }
    }
    
    public LogLevel getLogLevel(String handlerName) {
        try {
            Map<String, Object> logging = (Map<String, Object>) config.get("logging");
            if (logging == null) return LogLevel.INFO; // Default level
            
            Map<String, String> level = (Map<String, String>) logging.get("level");
            if (level == null) return LogLevel.INFO; // Default level
            
            String levelStr = level.get(handlerName);
            if (levelStr == null) return LogLevel.INFO; // Default level
            
            return LogLevel.valueOf(levelStr.toUpperCase());
        } catch (Exception e) {
            return LogLevel.INFO; // Default level in case of any error
        }
    }
    
    public String getLogFile() {
        try {
            Map<String, Object> logging = (Map<String, Object>) config.get("logging");
            if (logging == null) return "app.log";
            
            String file = (String) logging.get("file");
            return file != null ? file : "app.log";
        } catch (Exception e) {
            return "app.log";
        }
    }
}
