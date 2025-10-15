package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutTwoPage extends CommomPage {
    public CheckoutTwoPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // mapear elementos
    @FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/span")
    WebElement checkoutTwoHeader;

    @FindBy(xpath = "//*[@id=\"checkout_summary_container\"]/div/div[2]/div[8]")
    WebElement total;

    @FindBy(id = "finish")
    WebElement btnFinish;

    // ações
    public String lerCabecalhoCheckoutTwo() {
        return checkoutTwoHeader.getText();
    }

    public String lerValorTotal() {
        return total.getText();
    }

    public void clicarFInish() {
        btnFinish.click();
    }
}
