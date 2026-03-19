package org.example.steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.example.models.Courier;
import org.example.models.CourierLogin;

import static io.restassured.RestAssured.given;

public class CourierSteps {

    @Step("Создать курьера")
    public Response createCourier(Courier courier) {
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .post("/api/v1/courier");
    }

    @Step("Логин курьера")
    public Response loginCourier(CourierLogin courierLogin) {
        return given()
                .header("Content-type", "application/json")
                .body(courierLogin)
                .post("/api/v1/courier/login");
    }

    @Step("Удалить курьера")
    public void deleteCourier(int id) {
        given()
                .delete("/api/v1/courier/" + id);
    }
}
