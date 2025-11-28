package com.ap.service;

import com.ap.config.LogConfig;
import com.ap.constant.LogLevel;
import com.ap.handler.LogHandler;

public class Logger {
    private final LogLevel rootLevel;
    private LogHandler logHandler;

    public Logger() {
        // Get root log level from config
        this.rootLevel = LogConfig.getInstance().getLogLevel("root");
    }

    public void setLogHandler(LogHandler logHandler) {
        this.logHandler = logHandler;
    }

    public void log(LogLevel level, String message) {
        if (logHandler == null) {
            throw new IllegalStateException("No Handler Found");
        }

        // Check against root log level
        if (level.ordinal() >= rootLevel.ordinal()) {
            logHandler.writeLog(level, message);
        }
    }

    public void debug(String message) {
        log(LogLevel.DEBUG, message);
    }

    public void info(String message) {
        log(LogLevel.INFO, message);
    }

    public void warn(String message) {
        log(LogLevel.WARN, message);
    }

    public void error(String message) {
        log(LogLevel.ERROR, message);
    }
}
