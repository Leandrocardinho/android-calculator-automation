package pages;

import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CommonPage {

    protected AndroidDriver driver;

    public CommonPage(AndroidDriver driver) {
        this.driver = driver;
        // O PageFactory para inicializar os elementos que vou usar no @AndroidFindBy 
        PageFactory.initElements(new AppiumFieldDecorator(driver), this); 
    }
    
}
