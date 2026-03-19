package org.example.tests;

import org.example.models.Courier;
import org.example.models.CourierLogin;
import org.example.steps.CourierSteps;
import org.example.utils.BaseTest;
import org.junit.After;
import org.junit.Test;

import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;

public class CourierCreateTest extends BaseTest {

    private CourierSteps courierSteps = new CourierSteps();
    private Courier courier;
    private Integer courierId;

    @Test
    public void createCourierSuccess() {

        String login = UUID.randomUUID().toString();
        String password = "1234";
        String firstName = "Test";

        courier = new Courier(login, password, firstName);

        courierSteps.createCourier(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));

        CourierLogin courierLogin = new CourierLogin(login, password);

        courierId = courierSteps.loginCourier(courierLogin)
                .then()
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