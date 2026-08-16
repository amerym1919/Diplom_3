package stellarburgers.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class DriverFactory {

    public static WebDriver createDriver(String browser) {

        if ("chrome".equalsIgnoreCase(browser)) {
            return new ChromeDriver();
        }

        if ("yandex".equalsIgnoreCase(browser)) {

            File yandexDriver =
                    new File("drivers/yandexdriver.exe");

            if (!yandexDriver.exists()) {
                throw new IllegalStateException(
                        "YandexDriver не найден: "
                                + yandexDriver.getAbsolutePath()
                );
            }

            String yandexBrowserPath =
                    "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe";

            File yandexBrowser =
                    new File(yandexBrowserPath);

            if (!yandexBrowser.exists()) {
                throw new IllegalStateException(
                        "Яндекс Браузер не найден: "
                                + yandexBrowserPath
                );
            }

            ChromeDriverService service =
                    new ChromeDriverService.Builder()
                            .usingDriverExecutable(yandexDriver)
                            .build();

            ChromeOptions options =
                    new ChromeOptions();

            options.setBinary(yandexBrowserPath);

            return new ChromeDriver(service, options);
        }

        throw new IllegalArgumentException(
                "Неизвестный браузер: " + browser
        );
    }
}