package com.example.eventhandling_sec001dc;

import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        Application.launch(HelloApplication.class, args);
    } // every method is a thread. Every application can have many threads
    // stacked memory = lifo
}
