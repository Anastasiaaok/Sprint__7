package org.example.tests;

import org.example.steps.OrderSteps;
import org.example.utils.BaseTest;
import org.junit.Test;

import static org.hamcrest.Matchers.notNullValue;

public class OrderListTest extends BaseTest {

    private OrderSteps orderSteps = new OrderSteps();

    @Test
    public void getOrderListTest() {

        orderSteps.getOrders()
                .then()
                .statusCode(200)
                .body("orders", notNullValue());
    }
}
