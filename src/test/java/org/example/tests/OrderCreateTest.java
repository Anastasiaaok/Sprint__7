package org.example.tests;

import org.example.models.Order;
import org.example.steps.OrderSteps;
import org.example.utils.BaseTest;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class OrderCreateTest extends BaseTest {

    private OrderSteps orderSteps = new OrderSteps();
    private String[] color;

    public OrderCreateTest(String[] color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Object[][] getColorData() {
        return new Object[][]{
                {new String[]{"BLACK"}},
                {new String[]{"GREY"}},
                {new String[]{"BLACK", "GREY"}},
                {null}
        };
    }

    @Test
    public void createOrderTest() {

        Order order = new Order(
                "Иван",
                "Иванов",
                "Москва",
                "Черкизовская",
                "+79999999999",
                5,
                "2026-06-06",
                "Тест",
                color
        );

        orderSteps.createOrder(order)
                .then()
                .statusCode(201)
                .body("track", notNullValue());
    }
}
