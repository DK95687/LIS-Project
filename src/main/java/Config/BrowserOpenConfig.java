
package com.lis.lisproject.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.awt.Desktop;
import java.net.URI;

@Component
public class BrowserOpenConfig {

    @EventListener(ApplicationReadyEvent.class)
    public void openBrowser() {

        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(
                        URI.create("http://localhost:8080/lis")
                );
            }
        } catch (Exception e) {
            System.err.println(
                    "Browser could not be opened: "
                            + e.getMessage()
            );
        }
    }
}
