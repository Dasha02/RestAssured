package org.example.petstore;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.example.BaseRequestSpecification;

/*
Класс содержащий описание методов из petstore api
Методы из раздела Store
 */
public class StoreApi {

    /*
    Используем базовую спецификацию для отправки запросов
     */
    RequestSpecification request = new BaseRequestSpecification().getSpecification();

    /*
    Метод отправляющий запрос на получение инвентаря
    https://petstore.swagger.io/#/store/getInventory
     */
    public Response getInventory() {
        return request.get("/v2/store/inventory");
    }


    /*
    создание нового заказа
     */
    public Response createOrder(String body) {
        return request
                .header("Content-Type", "application/json")
                .body(body)
                .post("/v2/store/order");
    }

    /*
    получение заказа по Id
     */
    public Response getOrderById(long orderId) {
        return request.get("/v2/store/order/" + orderId);
    }

    /*
    удаление заказа по Id
     */
    public Response deleteOrder(long orderId) {
        return request.delete("/v2/store/order/" + orderId);
    }

}
