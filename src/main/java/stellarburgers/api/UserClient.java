package stellarburgers.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import stellarburgers.model.User;

import static io.restassured.RestAssured.given;

public class UserClient {

    private static final String BASE_URL =
            "https://stellarburgers.education-services.ru";

    private static final String REGISTER_PATH =
            "/api/auth/register";

    private static final String LOGIN_PATH =
            "/api/auth/login";

    private static final String USER_PATH =
            "/api/auth/user";

    @Step("Создать пользователя через API")
    public Response createUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(REGISTER_PATH);
    }

    @Step("Авторизовать пользователя через API")
    public Response loginUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(LOGIN_PATH);
    }

    @Step("Удалить пользователя через API")
    public Response deleteUser(String accessToken) {
        return given()
                .baseUri(BASE_URL)
                .header("Authorization", accessToken)
                .when()
                .delete(USER_PATH);
    }

    @Step("Удалить тестового пользователя, если он существует")
    public void deleteUserIfExists(User user) {

        Response response = loginUser(user);

        if (response.statusCode() == 200) {

            String accessToken =
                    response.jsonPath()
                            .getString("accessToken");

            deleteUser(accessToken);
        }
    }
}
