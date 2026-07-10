import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import data.UserData;
import model.User;
import model.UserCredentials;
import steps.UserSteps;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CreateUserTest {

    private final UserSteps userSteps = new UserSteps();
    private User user;

    @Before
    public void setUp() {
        user = UserData.getRandomUser();
    }

    @Test
    @DisplayName("Создание уникального пользователя")
    @Description("Проверяем, что уникальный пользователь создаётся и возвращается код 200 и success: true")
    public void createUserSuccess() {
        userSteps.register(user)
                .then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("user", notNullValue())
                .body("accessToken", notNullValue());
    }

    @Test
    @DisplayName("Создание уже зарегистрированного пользователя")
    @Description("При попытке создать пользователя с уже существующим email возвращается 403")
    public void createDuplicateUserReturns403() {
        userSteps.register(user);

        userSteps.register(user)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    @DisplayName("Создание пользователя без email — ошибка 403")
    @Description("Если не передать email, ответ должен быть 403")
    public void createUserWithoutEmailReturns403() {
        User noEmail = UserData.getUserWithoutEmail();

        userSteps.register(noEmail)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без пароля — ошибка 403")
    @Description("Если не передать password, ответ должен быть 403")
    public void createUserWithoutPasswordReturns403() {
        User noPassword = UserData.getUserWithoutPassword();

        userSteps.register(noPassword)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без имени — ошибка 403")
    @Description("Если не передать name, ответ должен быть 403")
    public void createUserWithoutNameReturns403() {
        User noName = UserData.getUserWithoutName();

        userSteps.register(noName)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @After
    public void tearDown() {
        try {
            UserCredentials credentials = UserData.getCredentials(user);
            String token = userSteps.extractAccessToken(userSteps.login(credentials));
            if (token != null) {
                userSteps.deleteUser(token);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
