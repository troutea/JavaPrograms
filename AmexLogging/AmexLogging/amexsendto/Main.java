package org.five9testing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {




    public static void main(String[] args) {
        Logger logger = LoggerFactory.getLogger(Main.class);
        System.out.println("Hello world!");
        Integer t = 1;
        Integer oldT;
        Integer temperature = 0;
        oldT = t;
        t = temperature;

       // logger.info("Hello World");
//        logger.debug("Temperature set to {}. Old value was {}.", t, oldT);
//        logger.debug("I am debugging now");
//        logger.atInfo().log("Hello world.");
//        logger.atDebug().setMessage("Temperature set to {}");
//        logger.info("Application started");
//        logger.debug("Debug message");
//        logger.warn("Warning message");
//        logger.error("Error message");
        logger.trace("Trace message");
        logger.debug("Debug message");
        logger.info("Info message");
        logger.warn("Warning message");
        logger.error("Error message");


    }
}
