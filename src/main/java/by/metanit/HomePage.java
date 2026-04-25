package by.metanit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
        private final String Home_URL = "https://metanit.com/";
        private final String FOOTER_COPYRIGHT_MINITEXT = "//*[@id=\"footer\"]/p[2]";

        private WebDriver driver;

        public HomePage(WebDriver driver){
            this.driver = driver;
        }
        public void open(){
            driver.get(Home_URL);
        }

        public String getTextFooter_Copyright_Minitext() {
            return driver.findElement(By.xpath(FOOTER_COPYRIGHT_MINITEXT)).getText();
        }
    }
