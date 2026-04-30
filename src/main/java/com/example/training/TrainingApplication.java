package com.example.training;

import com.example.training.model.User;
import com.example.training.service.GreetingService;

/**
 * Einstiegspunkt für das Training-Projekt.
 */
public class TrainingApplication {

    public static void main(String[] args) {
        GreetingService service = new GreetingService();
        User alice = new User("alice", "alice@example.com");
        User bob = new User("bob", "bob@example.com");

        System.out.println(service.greet(alice));
        System.out.println(service.greet(bob));
        System.out.println(service.greetFormal(alice));
    }
}
