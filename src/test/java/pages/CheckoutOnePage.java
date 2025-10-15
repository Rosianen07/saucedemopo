package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOnePage extends CommomPage {
    public CheckoutOnePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // mapear elementos
    @FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/span")
    WebElement checkoutOneHeader;

    @FindBy(xpath = "//*[@id=\"first-name\"]")
    WebElement txtFirstName;

    @FindBy(id = "last-name")
    WebElement txtLastName;

    @FindBy(id = "postal-code")
    WebElement txtPostalCode;

    @FindBy(id = "continue")
    WebElement btnContinue;

    // ações
    public String lerCabecalhoCheckoutOne() {
        return checkoutOneHeader.getText();
    }

    public void preencherFirstName(String firstName) {
        driver.findElement(By.id("first-name")).sendKeys(firstName);
    }

    public void preencherLastName(String lastName) {
        driver.findElement(By.id("last-name")).sendKeys(lastName);
    }

    public void preencherPostalCode(String postalCode) {
        driver.findElement(By.id("postal-code")).sendKeys(postalCode);
    }

    public void clicarContinue() {
        btnContinue.click();
    }

}
