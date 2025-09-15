package org.example.petstore;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.example.BaseRequestSpecification;

public class PetApi {

    private final RequestSpecification request;

    public PetApi() {
        this.request = new BaseRequestSpecification().getSpecification();
    }

    // создание
    public Response createPet(String body) {
        return request
                .header("Content-Type", "application/json")
                .body(body)
                .post("/v2/pet");
    }

    // удаление  по ID
    public Response deletePet(long petId) {
        return request.delete("/v2/pet/" + petId);
    }

    // питомец по ID
    public Response getPetById(long petId) {
        return request.get("/v2/pet/" + petId);
    }

    /*
    обновление питомца
    */
    public Response updatePet(String body) {
        return request
                .header("Content-Type", "application/json")
                .body(body)
                .put("/v2/pet");
    }
}