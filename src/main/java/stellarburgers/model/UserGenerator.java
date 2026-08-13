package stellarburgers.model;

import java.util.UUID;

public class UserGenerator {

    public static User randomUser() {

        String uniqueValue = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10);

        String email = "test_" + uniqueValue + "@yandex.ru";
        String password = "password123";
        String name = "Anna";

        return new User(email, password, name);
    }
}