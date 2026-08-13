package stellarburgers;

import io.qameta.allure.Allure;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import stellarburgers.driver.DriverFactory;

public abstract class BaseTest {

    protected WebDriver driver;

    protected static final String BASE_URL =
            "https://stellarburgers.education-services.ru/";

    @Before
    public void setUp() {

        String browser =
                System.getProperty("browser", "chrome");

        driver =
                DriverFactory.createDriver(browser);

        driver.manage().window().maximize();

        driver.get(BASE_URL);

        Allure.parameter("browser", browser);
    }

    @After
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}