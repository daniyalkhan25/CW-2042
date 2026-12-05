package com.comp2042.model;
import javafx.application.Platform;

/** 
 * Starts the JavaFX platform once so tests can create classes
 * that load JavaFX images, such as Snake and Coin.
 */

final class JavaFXTestSupport {

    private static boolean started = false;

    private JavaFXTestSupport() {

        //Helper class: no objects are created from it.

    }

    /** Starts JavaFX if it is not already running. Safe to call many times. */
    static synchronized void startJavaFX() {
         if (started) {
            return;
        }
        try {
            Platform.startup(() -> { });
                
        } 
        catch (IllegalStateException alreadyStarted){
            // JavaFX was already running, which is fine.

        }
        started = true;
    }
}
    

