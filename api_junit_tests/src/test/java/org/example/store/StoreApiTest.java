package org.example.store;

import io.restassured.response.Response;
import org.example.petstore.StoreApi;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class StoreApiTest {

    private final StoreApi storeApi = new StoreApi();

    private static final long TEST_ORDER_ID = System.currentTimeMillis() % 1000000000L;

    /*
    Тест 1: cоздание нового заказа
     */
    @Test
    public void testCreateOrder() {
        String orderJson = """
                {
                  "id": %d,
                  "petId": 999888,
                  "quantity": 3,
                  "shipDate": "2025-12-31T23:59:59.000+00:00",
                  "status": "placed",
                  "complete": false
                }
                """.formatted(TEST_ORDER_ID);

        Response response = storeApi.createOrder(orderJson);

        response.then()
                .statusCode(200)
                .body("id", equalTo((int) TEST_ORDER_ID))
                .body("petId", equalTo(999888))
                .body("quantity", equalTo(3))
                .body("status", equalTo("placed"))
                .body("complete", equalTo(false));

        System.out.println("\nЗаказ успешно создан:");
        response.prettyPrint();
    }

    /*
    тест 2: получение заказа по ID + проверка ===

     */
    @Test
    public void testGetOrderById() {
        long orderId = TEST_ORDER_ID + 1;
        String orderJson = """
                {
                  "id": %d,
                  "petId": 999888,
                  "quantity": 1,
                  "shipDate": "2025-06-15T10:30:00.000Z",
                  "status": "approved",
                  "complete": true
                }
                """.formatted(orderId);

        storeApi.createOrder(orderJson).then().statusCode(200);

        Response getResponse = storeApi.getOrderById(orderId);

        getResponse.then()
                .statusCode(200)
                .body("id", equalTo((int) orderId))
                .body("petId", equalTo(999888))
                .body("quantity", equalTo(1))
                .body("status", equalTo("approved"))
                .body("complete", equalTo(true));

        System.out.println("\nПолученный заказ (данные совпадают с созданными):");
        getResponse.prettyPrint();

        storeApi.deleteOrder(orderId);
        System.out.println("Заказ удалён после теста.");
    }
}