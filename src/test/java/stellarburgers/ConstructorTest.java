package stellarburgers;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Test;
import stellarburgers.page.MainPage;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void switchToBuns() {

        MainPage mainPage = new MainPage(driver);

        mainPage.clickSauces();
        mainPage.clickBuns();

        Assert.assertTrue(
                "Раздел «Булки» должен быть активным",
                mainPage.isBunsSelected()
        );
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void switchToSauces() {

        MainPage mainPage = new MainPage(driver);

        mainPage.clickSauces();

        Assert.assertTrue(
                "Раздел «Соусы» должен быть активным",
                mainPage.isSaucesSelected()
        );
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void switchToFillings() {

        MainPage mainPage = new MainPage(driver);

        mainPage.clickFillings();

        Assert.assertTrue(
                "Раздел «Начинки» должен быть активным",
                mainPage.isFillingsSelected()
        );
    }
}