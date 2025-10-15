package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends CommomPage {
    public CartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // mapear elementos
    @FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/span")
    WebElement cartHeader;

    public boolean validarProdutoNoCarrinho(String produto) {
        return driver.findElement(By.xpath("//div[text()='" + produto + "']")).isDisplayed();
    }

    @FindBy(id = "checkout")
    WebElement btnCheckout;

    // ações
    public String lerCabecalhoCarrinho() {
        return cartHeader.getText();
    }

    public void clicarCheckout() {
        btnCheckout.click();
    }
}
