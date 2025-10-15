package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends CommomPage {
    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // mapear elementos
    @FindBy(id = "user-name")
    WebElement txtUsuario;

    @FindBy(id = "password")
    WebElement txtPassword;

    @FindBy(id = "login-button")
    WebElement btnLogin;

    // ações
    public void acessarHomePage(String url) {
        driver.get(url);
    }

    public void byUsuario(String usuario) {
        driver.findElement(By.id("user-name")).sendKeys(usuario);
    }

    public void bySenha(String senha) {
        driver.findElement(By.id("password")).sendKeys(senha);
    }

    public void clicarLogin() {
        btnLogin.click();
    }

}
