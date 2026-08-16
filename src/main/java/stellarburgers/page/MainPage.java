package stellarburgers.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriverWait wait;

    private final By loginButton =
            By.xpath("//button[text()='Войти в аккаунт']");

    private final By personalAccountButton =
            By.xpath("//p[text()='Личный Кабинет']");

    private final By bunsTab =
            By.xpath("//span[text()='Булки']/parent::div");

    private final By saucesTab =
            By.xpath("//span[text()='Соусы']/parent::div");

    private final By fillingsTab =
            By.xpath("//span[text()='Начинки']/parent::div");

    private final By orderButton =
            By.xpath("//button[text()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        this.wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Нажать кнопку «Войти в аккаунт»")
    public void clickLoginButton() {
        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    @Step("Нажать кнопку «Личный Кабинет»")
    public void clickPersonalAccount() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        personalAccountButton
                )
        ).click();
    }

    @Step("Перейти в раздел «Булки»")
    public void clickBuns() {
        wait.until(
                ExpectedConditions.elementToBeClickable(bunsTab)
        ).click();
    }

    @Step("Перейти в раздел «Соусы»")
    public void clickSauces() {
        wait.until(
                ExpectedConditions.elementToBeClickable(saucesTab)
        ).click();
    }

    @Step("Перейти в раздел «Начинки»")
    public void clickFillings() {
        wait.until(
                ExpectedConditions.elementToBeClickable(fillingsTab)
        ).click();
    }

    @Step("Проверить отображение кнопки «Оформить заказ»")
    public boolean isOrderButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        orderButton
                )
        ).isDisplayed();
    }

    @Step("Проверить, что раздел «Булки» активен")
    public boolean isBunsSelected() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(bunsTab)
        ).getAttribute("class").contains("current");
    }

    @Step("Проверить, что раздел «Соусы» активен")
    public boolean isSaucesSelected() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(saucesTab)
        ).getAttribute("class").contains("current");
    }

    @Step("Проверить, что раздел «Начинки» активен")
    public boolean isFillingsSelected() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(fillingsTab)
        ).getAttribute("class").contains("current");
    }
}
