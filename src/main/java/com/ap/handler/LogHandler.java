package com.ap.handler;

import com.ap.constant.LogLevel;

public interface LogHandler {
    void setNextHandler(LogHandler logHandler);

    void writeLog(LogLevel logLevel, String message);
}
