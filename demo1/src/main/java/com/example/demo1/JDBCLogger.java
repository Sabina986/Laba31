package com.example.demo1;
import java.io.IOException;
import java.util.logging.*;

public class JDBCLogger {
    private static final Logger logger = Logger.getLogger(JDBCLogger.class.getName());

    // Method to configure logger
    public static void configure() throws IOException {
        // Reset default configuration
        LogManager.getLogManager().reset();

        // Set logger res
        logger.setLevel(Level.ALL);

        // Log to console
        //ConsoleHandler handler = new ConsoleHandler();
        FileHandler fileh = new FileHandler("DBlog.log", true);


        // Set handler res
        fileh.setLevel(Level.ALL);

        // Set log format
        fileh.setFormatter(new SimpleFormatter());
        fileh.setErrorManager(new ErrorManager());

        // Add handler to logger
        logger.addHandler(fileh);
    }

    // Method to log messages
    public static void log(Level lev, String message)
    {
        //logger.info(message);
        logger.log(lev, message);
    }
}
