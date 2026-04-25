package by.metanit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomeTest {
    private WebDriver driver;
    @Test
    public void testCopyrightText(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        HomePage homePage = new HomePage(driver);
        homePage.open();
        String actualText = homePage.getTextFooter_Copyright_Minitext();

        Assertions.assertEquals("Copyright © Евгений Попов, metanit.com, 2026. Все права защищены.", actualText);
    }

    @AfterEach
    public void close(){
        driver.quit();
    }
}
