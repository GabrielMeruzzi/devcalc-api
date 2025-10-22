package org.example.devcalc;

import io.javalin.Javalin;

public class CalculatorController {
    public CalculatorController(Javalin app) {
        app.get("/add", ctx -> {
            try {
                double res = CalculatorService.add(
                        Double.parseDouble(ctx.queryParam("a")),
                        Double.parseDouble(ctx.queryParam("b"))
                );
                ctx.result(String.valueOf(res));
            } catch (Exception e) {
                ctx.status(400).result("Erro: " + e.getMessage());
            }
        });

        app.get("/subtract", ctx -> {
            try {
                double res = CalculatorService.subtract(
                        Double.parseDouble(ctx.queryParam("a")),
                        Double.parseDouble(ctx.queryParam("b"))
                );
                ctx.result(String.valueOf(res));
            } catch (Exception e) {
                ctx.status(400).result("Erro: " + e.getMessage());
            }
        });

        app.get("/multiply", ctx -> {
            try {
                double res = CalculatorService.multiply(
                        Double.parseDouble(ctx.queryParam("a")),
                        Double.parseDouble(ctx.queryParam("b"))
                );
                ctx.result(String.valueOf(res));
            } catch (Exception e) {
                ctx.status(400).result("Erro: " + e.getMessage());
            }
        });

        app.get("/divide", ctx -> {
            try {
                double res = CalculatorService.divide(
                        Double.parseDouble(ctx.queryParam("a")),
                        Double.parseDouble(ctx.queryParam("b"))
                );
                ctx.result(String.valueOf(res));
            } catch (Exception e) {
                ctx.status(400).result("Erro: " + e.getMessage());
            }
        });
    }
}
