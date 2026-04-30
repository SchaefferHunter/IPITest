package com.example.training.service;

import com.example.training.model.User;
import com.example.training.util.StringUtils;

import java.time.LocalTime;

/**
 * Service zum Erzeugen von Begrüßungsnachrichten für Nutzer.
 */
public class GreetingService {

    /**
     * Erzeugt eine zur Tageszeit passende Begrüßung.
     *
     * @param user der zu begrüßende Nutzer
     * @return formatierte Begrüßung
     */
    public String greet(User user) {
        String timeGreeting = getTimeBasedGreeting();
        return timeGreeting + ", " + StringUtils.capitalize(user.getName()) + "!";
    }

    /**
     * Erzeugt eine formelle Begrüßung mit E-Mail-Adresse.
     *
     * @param user der zu begrüßende Nutzer
     * @return formelle Begrüßung
     */
    public String greetFormal(User user) {
        return "Sehr geehrte/r " + StringUtils.capitalize(user.getName())
                + " (" + user.getEmail() + "),";
    }

    private String getTimeBasedGreeting() {
        int hour = LocalTime.now().getHour();
        if (hour < 11) return "Guten Morgen";
        if (hour < 18) return "Guten Tag";
        return "Guten Abend";
    }
}
