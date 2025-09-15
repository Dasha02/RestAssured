package org.example.store;

import io.restassured.response.Response;
import org.example.petstore.PetApi;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class PetApiTest {

    private final PetApi petApi = new PetApi();
    private static final int TEST_PET_ID = 999888;

    /*
    тест 1: создание питомца
    */
    @Test
    public void testCreatePet() {
        String petJson = """
                {
                  "id": %d,
                  "category": {
                    "id": 1,
                    "name": "dogs"
                  },
                  "name": "Buddy",
                  "tags": [
                    {
                      "id": 0,
                      "name": "pet-tag", 
                      "photoUrls": [
                      "string"
                    ]
                    }
                  ],
                  "status": "available"
                }
                """.formatted(TEST_PET_ID);

        Response response = petApi.createPet(petJson);

        response.then()
                .statusCode(200)
                .body("id", equalTo(TEST_PET_ID))
                .body("name", equalTo("Buddy"))
                .body("status", equalTo("available"));

        System.out.println("Питомец успешно создан:");
        response.prettyPrint();
    }

    /*
    тест 2: удаление питомца
     */
    @Test
    public void testDeletePet() {
        Response deleteResponse = petApi.deletePet(TEST_PET_ID);

        deleteResponse.then()
                .statusCode(anyOf(is(200), is(404)));

        System.out.println("Результат удаления:");
        deleteResponse.prettyPrint();

        Response getResponse = petApi.getPetById(TEST_PET_ID);
        getResponse.then()
                .statusCode(404);

        System.out.println("Попытка получить удалённого питомца — ожидаем 404:");
        getResponse.prettyPrint();
    }



    /*
    тест 3 - обновление питомца
     */
    @Test
    public void testUpdatePet() {
        int petId = (int) (System.currentTimeMillis() % 1000000);

        String createJson = """
            {
              "id": %d,
              "category": {
                "id": 1,
                "name": "dogs"
              },
              "name": "Rex",
              "photoUrls": [
                "string"
              ],
              "tags": [
                {
                  "id": 0,
                  "name": "pet"
                }
              ],
              "status": "available"
            }
            """.formatted(petId);

        petApi.createPet(createJson).then().statusCode(200);

        System.out.println("\nПитомец создан со статусом 'available'");

        // обновление питомца - статус и имя
        String updateJson = """
            {
              "id": %d,
              "category": {
                "id": 1,
                "name": "dogs"
              },
              "name": "Rex the Champion",
              "photoUrls": [
                "string"
              ],
              "tags": [
                {
                  "id": 0,
                  "name": "updated"
                }
              ],
              "status": "sold"
            }
            """.formatted(petId);

        Response updateResponse = petApi.updatePet(updateJson);

        updateResponse.then()
                .statusCode(200)
                .body("id", equalTo(petId))
                .body("name", equalTo("Rex the Champion"))
                .body("status", equalTo("sold"));

        System.out.println("Ответ после обновления:");
        updateResponse.prettyPrint();

        // изменения применились?
        Response getResponse = petApi.getPetById(petId);

        getResponse.then()
                .statusCode(200)
                .body("name", equalTo("Rex the Champion"))
                .body("status", equalTo("sold"));

        System.out.println("Проверка через GET — изменения сохранены:");
        getResponse.prettyPrint();
    }
}