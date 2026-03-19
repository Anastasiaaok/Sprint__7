package org.example.tests;

import org.example.models.Courier;
import org.example.models.CourierLogin;
import org.example.steps.CourierSteps;
import org.example.utils.BaseTest;
import org.junit.After;
import org.junit.Test;

import java.util.UUID;

import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTest extends BaseTest {

    private CourierSteps courierSteps = new CourierSteps();
    private Integer courierId;

    @Test
    public void loginCourierSuccess() {

        String login = UUID.randomUUID().toString();
        String password = "1234";

        Courier courier = new Courier(login, password, "Test");
        courierSteps.createCourier(courier);

        CourierLogin courierLogin = new CourierLogin(login, password);

        courierId = courierSteps.loginCourier(courierLogin)
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .extract()
                .path("id");
    }

    @After
    public void tearDown() {
        if (courierId != null) {
            courierSteps.deleteCourier(courierId);
        }
    }
}
