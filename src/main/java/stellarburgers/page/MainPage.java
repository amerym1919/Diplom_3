package stellarburgers.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;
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
        this.driver = driver;
        this.wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLoginButton() {
        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    public void clickPersonalAccount() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        personalAccountButton
                )
        ).click();
    }

    public void clickBuns() {
        wait.until(
                ExpectedConditions.elementToBeClickable(bunsTab)
        ).click();
    }

    public void clickSauces() {
        wait.until(
                ExpectedConditions.elementToBeClickable(saucesTab)
        ).click();
    }

    public void clickFillings() {
        wait.until(
                ExpectedConditions.elementToBeClickable(fillingsTab)
        ).click();
    }

    public boolean isOrderButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        orderButton
                )
        ).isDisplayed();
    }

    public boolean isBunsSelected() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(bunsTab)
        ).getAttribute("class").contains("current");
    }

    public boolean isSaucesSelected() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(saucesTab)
        ).getAttribute("class").contains("current");
    }

    public boolean isFillingsSelected() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(fillingsTab)
        ).getAttribute("class").contains("current");
    }
}