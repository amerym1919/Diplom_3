package stellarburgers.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriverWait wait;

    private final By emailInput =
            By.xpath("//label[text()='Email']/following-sibling::input");

    private final By passwordInput =
            By.xpath("//label[text()='Пароль']/following-sibling::input");

    private final By loginButton =
            By.xpath("//button[text()='Войти']");

    private final By registerLink =
            By.xpath("//a[text()='Зарегистрироваться']");

    private final By forgotPasswordLink =
            By.xpath("//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        this.wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Ввести email")
    public void setEmail(String email) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailInput)
        ).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        passwordInput
                )
        ).sendKeys(password);
    }

    @Step("Нажать кнопку «Войти»")
    public void clickLogin() {
        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    @Step("Войти в аккаунт")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLogin();
    }

    @Step("Нажать ссылку «Зарегистрироваться»")
    public void clickRegister() {
        wait.until(
                ExpectedConditions.elementToBeClickable(registerLink)
        ).click();
    }

    @Step("Нажать ссылку «Восстановить пароль»")
    public void clickForgotPassword() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        forgotPasswordLink
                )
        ).click();
    }

    @Step("Проверить отображение кнопки «Войти»")
    public boolean isLoginButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        loginButton
                )
        ).isDisplayed();
    }
}
