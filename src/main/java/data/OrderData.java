package data;

import model.Order;

import java.util.List;

public class OrderData {

    public static Order getOrderWithIngredients(List<String> ingredientIds) {
        return new Order(ingredientIds);
    }

    public static Order getOrderWithNullIngredients() {
        return new Order(null);
    }

    public static Order getOrderWithInvalidHash() {
        return new Order(List.of(Constants.INVALID_INGREDIENT_HASH));
    }

}
