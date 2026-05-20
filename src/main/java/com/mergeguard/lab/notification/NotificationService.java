package com.mergeguard.lab.notification;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final DiscordNotifier discordNotifier;

    public void sendLoginAlert(String loginId) {

        discordNotifier.send(
                "[LOGIN ALERT] " + loginId
        );
    }
}