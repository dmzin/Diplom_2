package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.User;
import model.UserCredentials;

import static data.Constants.*;
import static io.restassured.RestAssured.given;

public class UserSteps {

    @Step("Зарегистрировать пользователя")
    public Response register(User user) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(AUTH_REGISTER_PATH);
    }

    @Step("Зарегистрировать пользователя и получить accessToken")
    public String registerAndGetToken(User user) {
        return register(user)
                .then()
                .extract()
                .path("accessToken");
    }

    @Step("Авторизоваться как пользователь")
    public Response login(UserCredentials credentials) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(credentials)
                .when()
                .post(AUTH_LOGIN_PATH);
    }

    @Step("Извлечь accessToken из ответа")
    public String extractAccessToken(Response response) {
        return response
                .then()
                .extract()
                .path("accessToken");
    }

    @Step("Удалить пользователя")
    public Response deleteUser(String accessToken) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .header("Authorization", accessToken)
                .when()
                .delete(AUTH_USER_PATH);
    }
}
