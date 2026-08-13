package stellarburgers.api;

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

    public Response createUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(REGISTER_PATH);
    }

    public Response loginUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(LOGIN_PATH);
    }

    public Response deleteUser(String accessToken) {
        return given()
                .baseUri(BASE_URL)
                .header("Authorization", accessToken)
                .when()
                .delete(USER_PATH);
    }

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