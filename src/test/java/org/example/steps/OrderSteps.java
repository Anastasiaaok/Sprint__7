package org.example.steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.example.models.Order;

import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Создать заказ")
    public Response createOrder(Order order) {
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .post("/api/v1/orders");
    }

    @Step("Получить список заказов")
    public Response getOrders() {
        return given()
                .get("/api/v1/orders");
    }
}