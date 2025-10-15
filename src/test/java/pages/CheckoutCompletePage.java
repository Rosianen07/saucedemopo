package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage extends CommomPage {
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // mapear elementos
    @FindBy(css = ".title")
    WebElement checkoutCompleteHeader;

    @FindBy(css = "h2")
    WebElement thanks;

    @FindBy(id = "back-to-products")
    WebElement btnBackHome;

    // ações
    public String lerCabecalhoCheckoutComplete() {
        return checkoutCompleteHeader.getText();
    }

    public String lerAgradecimento() {
        return thanks.getText();
    }

    public void clicarBackHome() {
        btnBackHome.click();
    }
}
