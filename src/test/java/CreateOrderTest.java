import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.BeforeClass;
import org.junit.Test;
import data.OrderData;
import data.UserData;
import model.Order;
import model.User;
import steps.OrderSteps;
import steps.UserSteps;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CreateOrderTest {

    private static List<String> validIngredientIds;
    private final UserSteps userSteps = new UserSteps();
    private final OrderSteps orderSteps = new OrderSteps();
    private User user;
    private String accessToken;

    @BeforeClass
    public static void fetchIngredients() {
        OrderSteps steps = new OrderSteps();
        io.restassured.response.Response response = steps.getIngredients();
        response.then().statusCode(200);
        validIngredientIds = steps.getIngredientIds(response);
    }

    private void registerUser() {
        user = UserData.getRandomUser();
        accessToken = userSteps.registerAndGetToken(user);
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами")
    @Description("Проверяем, что заказ создаётся с кодом 200 и возвращается success: true")
    public void createOrderWithAuthAndIngredientsSuccess() {
        registerUser();
        Order order = OrderData.getOrderWithIngredients(validIngredientIds);

        orderSteps.createOrderWithAuth(order, accessToken)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("order", notNullValue())
                .body("name", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации")
    @Description("Проверяем, что заказ создаётся без авторизации с кодом 200")
    public void createOrderWithoutAuthSuccess() {
        Order order = OrderData.getOrderWithIngredients(validIngredientIds);

        orderSteps.createOrderWithoutAuth(order)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("order", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без поля ingredients — ошибка 400")
    @Description("Если поле ingredients отсутствует в теле запроса, ответ должен быть 400")
    public void createOrderWithNullIngredientsReturns400() {
        registerUser();
        Order order = OrderData.getOrderWithNullIngredients();

        orderSteps.createOrderWithAuth(order, accessToken)
                .then()
                .statusCode(400)
                .body("success", equalTo(false));
    }

    @Test
    @DisplayName("Создание заказа с невалидным хешем — баг сервера 500")
    @Description("Невалидный хеш вызывает Internal Server Error — баг API")
    public void createOrderWithInvalidHashReturns500() {
        registerUser();
        Order order = OrderData.getOrderWithInvalidHash();
        orderSteps.createOrderWithAuth(order, accessToken)
                .then()
                .statusCode(500);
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
