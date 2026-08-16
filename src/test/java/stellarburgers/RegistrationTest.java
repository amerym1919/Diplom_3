package stellarburgers;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import stellarburgers.api.UserClient;
import stellarburgers.model.User;
import stellarburgers.model.UserGenerator;
import stellarburgers.page.LoginPage;
import stellarburgers.page.MainPage;
import stellarburgers.page.RegisterPage;

public class RegistrationTest extends BaseTest {

    private User user;
    private UserClient userClient;

    @Before
    public void prepareUser() {

        user = UserGenerator.randomUser();
        userClient = new UserClient();
    }

    @After
    public void deleteUser() {

        userClient.deleteUserIfExists(user);
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    public void registrationWithValidData() {

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickLoginButton();
        loginPage.clickRegister();

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.register(
                user.getName(),
                user.getEmail(),
                user.getPassword()
        );

        Assert.assertTrue(
                "После успешной регистрации должна открыться форма входа",
                loginPage.isLoginButtonDisplayed()
        );
    }

    @Test
    @DisplayName("Ошибка регистрации при пароле меньше шести символов")
    public void registrationWithShortPasswordShowsError() {

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickLoginButton();
        loginPage.clickRegister();

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.register(
                user.getName(),
                user.getEmail(),
                "12345"
        );

        Assert.assertTrue(
                "При пароле меньше шести символов должна отображаться ошибка",
                registerPage.isPasswordErrorDisplayed()
        );
    }
}