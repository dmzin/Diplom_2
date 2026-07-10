package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Order;

import java.util.List;

import static data.Constants.*;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Создать заказ с авторизацией")
    public Response createOrderWithAuth(Order order, String accessToken) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .header("Authorization", accessToken)
                .body(order)
                .when()
                .post(ORDERS_PATH);
    }

    @Step("Создать заказ без авторизации")
    public Response createOrderWithoutAuth(Order order) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post(ORDERS_PATH);
    }

    @Step("Получить список ингредиентов")
    public Response getIngredients() {
        return given()
                .baseUri(BASE_URL)
                .when()
                .get(INGREDIENTS_PATH);
    }

    @Step("Извлечь ID ингредиентов из ответа")
    public List<String> getIngredientIds(Response response) {
        return response
                .then()
                .extract()
                .jsonPath()
                .getList("data._id", String.class);
    }
}
