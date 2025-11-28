# Java Logging Service

A lightweight, configurable logging service for Java applications, implementing the Chain of Responsibility pattern with YAML-based configuration.

## Features

- 🎯 **Multiple Log Levels**: DEBUG, INFO, WARN, ERROR
- 📝 **Multiple Output Handlers**: Console and File logging
- ⚙️ **YAML Configuration**: External configuration via `application.yml`
- 🕒 **Timestamps**: Automatic timestamp inclusion in all log messages
- 🔗 **Chain of Responsibility Pattern**: Flexible handler chaining
- 🛠️ **Configurable Log Levels**: Different levels for different handlers
- 📁 **Auto-Created Log Directories**: No need to manually create log directories
- 🧩 **Singleton Configuration**: Centralized configuration management with `LogConfig`

## 🚀 Getting Started

### Prerequisites

- Java 21 or later
- Maven 3.6.0 or later
- SnakeYAML (included via Maven dependencies)

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/LogSystem.git
   cd LogSystem
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

## 🛠️ Configuration

### YAML Configuration
Edit `src/main/resources/application.yml` to configure logging behavior:

```yaml
logging:
  level:
    root: INFO    # Global minimum log level
    console: INFO # Console log level
    file: WARN    # File log level
  file: logs/application.log  # Log file path (relative to working directory)
```

### LogConfig

The `LogConfig` class provides a singleton instance to access the logging configuration:

```java
LogConfig config = LogConfig.getInstance();
LogLevel consoleLevel = config.getLogLevel("console");
LogLevel fileLevel = config.getLogLevel("file");
```

### Log Levels

- `DEBUG`: Detailed information for debugging purposes
- `INFO`: General information about application progress
- `WARN`: Indicates potential issues
- `ERROR`: Error events that might still allow the application to continue

### Defaults
- If no configuration is found, the system defaults to `INFO` level
- Configuration is loaded once when `LogConfig` is first instantiated

## 💻 Usage

### Basic Example

```java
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
```

### Log Output

**Console Output** (for INFO level and above):
```
[2025-11-28T23:45:01.123] INFO  - Application started
[2025-11-28T23:45:01.124] WARN  - This is a warning
[2025-11-28T23:45:01.125] ERROR - An error occurred
```

**File Output** (in `logs/application.log`, for WARN level and above):
```
[2025-11-28T23:45:01.124] WARN  - This is a warning
[2025-11-28T23:45:01.125] ERROR - An error occurred
```

## 🏗️ Project Structure

```
src/main/java/com/ap/
├── config/
│   └── LogConfig.java        # Configuration loader
├── constant/
│   └── LogLevel.java         # Log level enum
├── handler/
│   ├── LogHandler.java       # Handler interface
│   └── impl/
│       ├── ConsoleLogHandler.java
│       └── FileLogHandler.java
└── service/
    └── Logger.java           # Main logger class
```

## 📚 Design Patterns Used

- **Chain of Responsibility**: For flexible log handler chaining
- **Singleton**: For configuration management
- **Strategy**: For different log levels and handlers

