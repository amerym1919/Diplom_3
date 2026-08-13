package stellarburgers;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import stellarburgers.api.UserClient;
import stellarburgers.model.User;
import stellarburgers.model.UserGenerator;
import stellarburgers.page.ForgotPasswordPage;
import stellarburgers.page.LoginPage;
import stellarburgers.page.MainPage;
import stellarburgers.page.RegisterPage;

public class LoginTest extends BaseTest {

    private User user;
    private UserClient userClient;
    private String accessToken;

    @Before
    public void createUser() {

        user = UserGenerator.randomUser();
        userClient = new UserClient();

        Response response = userClient.createUser(user);

        accessToken = response.jsonPath()
                .getString("accessToken");
    }

    @After
    public void deleteUser() {

        if (accessToken != null) {
            userClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Вход через кнопку «Войти в аккаунт»")
    public void loginThroughLoginAccountButton() {

        MainPage mainPage = new MainPage(driver);

        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                user.getEmail(),
                user.getPassword()
        );

        Assert.assertTrue(
                "После входа должна отображаться кнопка «Оформить заказ»",
                mainPage.isOrderButtonDisplayed()
        );
    }

    @Test
    @DisplayName("Вход через кнопку «Личный Кабинет»")
    public void loginThroughPersonalAccountButton() {

        MainPage mainPage = new MainPage(driver);

        mainPage.clickPersonalAccount();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                user.getEmail(),
                user.getPassword()
        );

        Assert.assertTrue(
                "После входа должна отображаться кнопка «Оформить заказ»",
                mainPage.isOrderButtonDisplayed()
        );
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginThroughRegistrationForm() {

        MainPage mainPage = new MainPage(driver);

        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickRegister();

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.clickLogin();

        loginPage.login(
                user.getEmail(),
                user.getPassword()
        );

        Assert.assertTrue(
                "После входа должна отображаться кнопка «Оформить заказ»",
                mainPage.isOrderButtonDisplayed()
        );
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginThroughForgotPasswordForm() {

        MainPage mainPage = new MainPage(driver);

        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickForgotPassword();

        ForgotPasswordPage forgotPasswordPage =
                new ForgotPasswordPage(driver);

        forgotPasswordPage.clickLogin();

        loginPage.login(
                user.getEmail(),
                user.getPassword()
        );

        Assert.assertTrue(
                "После входа должна отображаться кнопка «Оформить заказ»",
                mainPage.isOrderButtonDisplayed()
        );
    }
}