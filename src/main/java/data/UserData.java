package data;

import com.github.javafaker.Faker;
import model.User;
import model.UserCredentials;

public class UserData {

    private static final Faker FAKER = new Faker();

    public static User getRandomUser() {
        return new User(
                FAKER.internet().emailAddress(),
                FAKER.internet().password(),
                FAKER.name().firstName()
        );
    }

    public static User getUserWithoutEmail() {
        return new User(
                null,
                FAKER.internet().password(),
                FAKER.name().firstName()
        );
    }

    public static User getUserWithoutPassword() {
        return new User(
                FAKER.internet().emailAddress(),
                null,
                FAKER.name().firstName()
        );
    }

    public static User getUserWithoutName() {
        return new User(
                FAKER.internet().emailAddress(),
                FAKER.internet().password(),
                null
        );
    }

    public static UserCredentials getCredentials(User user) {
        return new UserCredentials(user.getEmail(), user.getPassword());
    }

    public static UserCredentials getWrongCredentials() {
        return new UserCredentials(
                FAKER.internet().emailAddress(),
                FAKER.internet().password()
        );
    }
}
