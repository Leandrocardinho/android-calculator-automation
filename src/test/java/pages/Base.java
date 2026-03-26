package pages;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.qameta.allure.Attachment;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.BaseOptions;


public class Base {
    // static para que todas as classes usem a mesma instância do driver
    public static AndroidDriver driver;

    private static URL getUrl() {
        try {
            // Lembre de manter sua URL do Sauce Labs aqui
            return new URL("SUA URL AQUI");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // método chamado pelos Hooks (Before)
    public static void iniciarDriver() {
        Capabilities options = new BaseOptions()
            .amend("platformName", "Android")
            .amend("appium:platformVersion", "9.0")
            .amend("appium:deviceName", "Google Pixel 2 Emulator")
            .amend("appium:deviceOrientation", "portrait")
            .amend("appium:app", "storage:25545f20-46ed-49c3-b7a8-c260d9921fc7")
            .amend("appium:automationName", "UiAutomator2")
            .amend("sauce:options", Map.of("name", "Teste Calculadora BDD - " + System.currentTimeMillis()))
            .amend("appium:newCommandTimeout", 3600);

        driver = new AndroidDriver(getUrl(), options);
    }

    // método chamado pelos Hooks (After)
    public static void encerrarDriver() { 
        if (driver != null) {
            driver.quit();
        }
    }

    // Método para o Allure anexar o print automaticamente
    @Attachment(value = "Screenshot em caso de falha", type = "image/png")
    public static byte[] tirarScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}