package stepsPO;

import java.time.Duration;

import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
//import io.github.bonigarcia.wdm.WebDriverManager;
import pages.Base;

public class Hooks {
    Base base;

    public Hooks(Base base) {
        this.base = base;
    }

    @Before
    public void iniciar() {
        // WebDriverManager.chromedriver().setup();
        System.setProperty("webdriver.gecko.driver", "C:\\Iterasys\\firefoxdriver\\geckodriver.exe");

        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1400");
        options.addArguments("--height=900");

        base.driver = new FirefoxDriver();
        base.driver.manage().timeouts().implicitlyWait(Duration.ofMillis(60000));
        base.driver.manage().window().maximize();
    }

    @After
    public void finalizar() {
        base.driver.quit();
    }
}
