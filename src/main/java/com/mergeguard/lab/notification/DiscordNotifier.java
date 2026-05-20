package com.mergeguard.lab.notification;

import org.springframework.stereotype.Component;

@Component
public class DiscordNotifier {

    public void send(String message) {

        System.out.println("[DISCORD] " + message);
    }
}