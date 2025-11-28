package com.ap;

import com.ap.handler.LogHandler;
import com.ap.handler.impl.ConsoleLogHandler;
import com.ap.handler.impl.FileLogHandler;
import com.ap.service.Logger;

public class Main {
    public static void main(String[] args) {
        try {
            // Set up the logging chain
            LogHandler consoleLogHandler = new ConsoleLogHandler();
            LogHandler fileLogHandler = new FileLogHandler();
            
            // Chain the handlers
            consoleLogHandler.setNextHandler(fileLogHandler);
            
            // Create logger (reads root log level from application.yml)
            Logger logger = new Logger();
            logger.setLogHandler(consoleLogHandler);

            // Test logging at different levels
            logger.debug("This is a debug message");
            logger.info("This is an info message");
            logger.warn("This is a warning message");
            logger.error("This is an error message");
            
            // Log an exception
            try {
                throw new RuntimeException("Something went wrong!");
            } catch (Exception e) {
                logger.error("An error occurred: " + e.getMessage());
                // In a real app, you might log the stack trace
                // logger.error("Stack trace:", e);
            }
            
        } catch (Exception e) {
            System.err.println("Failed to initialize logging: " + e.getMessage());
            e.printStackTrace();
        }
    }
}