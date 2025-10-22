package org.example;

import io.javalin.Javalin;
import org.example.devcalc.CalculatorController;

public class App {
    public static void main(String[] args) {
        Javalin app = Javalin.create(config -> {
                }).start(7070);
        new CalculatorController(app);
    }
}
