package com.ap.handler.impl;

import com.ap.config.LogConfig;
import com.ap.constant.LogLevel;
import com.ap.handler.LogHandler;

public class ConsoleLogHandler implements LogHandler {
    private LogHandler nextHandler;
    private final LogLevel minLevel;

    public ConsoleLogHandler() {
        LogConfig config = LogConfig.getInstance();
        this.minLevel = config.getLogLevel("console");
    }

    @Override
    public void setNextHandler(LogHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void writeLog(LogLevel logLevel, String message) {
        if (logLevel.ordinal() >= minLevel.ordinal()) {
            String timestamp = java.time.LocalDateTime.now().toString();
            String logEntry = String.format("[%s] %-5s - %s",
                    timestamp,
                    logLevel,
                    message);

            if (logLevel.ordinal() >= LogLevel.WARN.ordinal()) {
                System.err.println(logEntry);
            } else {
                System.out.println(logEntry);
            }
        }

        if (nextHandler != null) {
            nextHandler.writeLog(logLevel, message);
        }
    }
}
