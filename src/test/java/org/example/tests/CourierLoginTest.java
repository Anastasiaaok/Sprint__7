package org.example.tests;

import org.example.models.Courier;
import org.example.models.CourierLogin;
import org.example.steps.CourierSteps;
import org.example.utils.BaseTest;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTest extends BaseTest {

    private CourierSteps courierSteps = new CourierSteps();
    private Courier courier;
    private String login;
    private String password;
    private Integer courierId;

    @Before
    public void setUp() {
        login = UUID.randomUUID().toString();
        password = "1234";

        courier = new Courier(login, password, "Test");
        courierSteps.createCourier(courier);

        CourierLogin courierLogin = new CourierLogin(login, password);
        courierId = courierSteps.loginCourier(courierLogin)
                .then()
                .extract()
                .path("id");
    }

    @Test
    public void loginCourierSuccess() {
        CourierLogin courierLogin = new CourierLogin(login, password);

        courierSteps.loginCourier(courierLogin)
                .then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    @Test
    public void loginWithoutPasswordShouldReturnError() {
        CourierLogin courierLogin = new CourierLogin(login, "");

        courierSteps.loginCourier(courierLogin)
                .then()
                .statusCode(400);
    }

    @Test
    public void loginWithWrongPasswordShouldReturnError() {
        CourierLogin courierLogin = new CourierLogin(login, "wrongPassword");

        courierSteps.loginCourier(courierLogin)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    public void loginWithWrongLoginShouldReturnError() {
        CourierLogin courierLogin = new CourierLogin("wrongLogin", password);

        courierSteps.loginCourier(courierLogin)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    public void loginNonExistingCourierShouldReturnError() {
        CourierLogin courierLogin = new CourierLogin("nonExistingLogin", "1234");

        courierSteps.loginCourier(courierLogin)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @After
    public void tearDown() {
        if (courierId != null) {
            courierSteps.deleteCourier(courierId);
        }
    }
}
