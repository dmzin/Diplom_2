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

public class LoginUserTest {

    private final UserSteps userSteps = new UserSteps();
    private User user;
    private String accessToken;

    @Before
    public void setUp() {
        user = UserData.getRandomUser();
        accessToken = userSteps.registerAndGetToken(user);
    }

    @Test
    @DisplayName("Успешный вход под существующим пользователем")
    @Description("При верных email и пароле возвращается 200 и success: true")
    public void loginUserSuccess() {
        UserCredentials credentials = UserData.getCredentials(user);

        userSteps.login(credentials)
                .then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("user", notNullValue())
                .body("accessToken", notNullValue());
    }

    @Test
    @DisplayName("Вход с неверным логином — ошибка 401")
    @Description("При неверном email возвращается 401")
    public void loginWithWrongEmailReturns401() {
        UserCredentials wrongCredentials = new UserCredentials("wrong_" + user.getEmail(), user.getPassword());

        userSteps.login(wrongCredentials)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Вход с неверным паролем — ошибка 401")
    @Description("При неверном пароле возвращается 401")
    public void loginWithWrongPasswordReturns401() {
        UserCredentials wrongCredentials = new UserCredentials(user.getEmail(), "wrong_password_xyz");

        userSteps.login(wrongCredentials)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Вход с неверным логином и паролем — ошибка 401")
    @Description("Если пользователя нет в системе, возвращается 401")
    public void loginWithNonExistentCredentialsReturns401() {
        UserCredentials nonExistent = UserData.getWrongCredentials();

        userSteps.login(nonExistent)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            try {
                userSteps.deleteUser(accessToken);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
