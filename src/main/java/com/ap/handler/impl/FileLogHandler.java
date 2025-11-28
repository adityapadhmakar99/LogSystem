package com.ap.handler.impl;

import com.ap.config.LogConfig;
import com.ap.constant.LogLevel;
import com.ap.handler.LogHandler;

import java.io.File;
import java.io.FileWriter;

public class FileLogHandler implements LogHandler {
    private LogHandler nextHandler;
    private final String filePath;
    private final LogLevel minLevel;

    public FileLogHandler() {
        LogConfig config = LogConfig.getInstance();
        this.filePath = config.getLogFile();
        this.minLevel = config.getLogLevel("file");

        // Create parent directories if they don't exist
        try {
            File file = new File(filePath);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
        } catch (Exception e) {
            System.err.println("Error creating log directory: " + e.getMessage());
        }
    }

    @Override
    public void setNextHandler(LogHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void writeLog(LogLevel logLevel, String message) {
        if (logLevel.ordinal() >= minLevel.ordinal()) {
            try (FileWriter writer = new FileWriter(filePath, true)) {
                String logEntry = String.format("[%s] %-5s - %s%n",
                        java.time.LocalDateTime.now(),
                        logLevel,
                        message);
                writer.write(logEntry);
            } catch (Exception e) {
                System.err.println("Error writing to log file: " + e.getMessage());
            }
        }

        // Pass to next handler in chain if exists
        if (nextHandler != null) {
            nextHandler.writeLog(logLevel, message);
        }
    }
}
