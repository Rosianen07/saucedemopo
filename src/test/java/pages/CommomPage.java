package pages;

import org.openqa.selenium.WebDriver;

public class CommomPage {
    public WebDriver driver;

    public CommomPage(WebDriver driver) {
        this.driver = driver;
    }

    public String lerNomeDaGuia() {
        return driver.getTitle();
    }
}
