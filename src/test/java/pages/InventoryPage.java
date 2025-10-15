package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage extends CommomPage {
    public InventoryPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // mapear elementos
    @FindBy(xpath = ("//*[@id=\"header_container\"]/div[2]/span"))
    WebElement productsHeader;

    @FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-backpack\"]")
    WebElement btnProductBackpack;

    @FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-bike-light\"]")
    WebElement btnProductBike;

    @FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-bolt-t-shirt\"]")
    WebElement btnProductBolt;

    @FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-fleece-jacket\"]")
    WebElement btnProductJacket;

    @FindBy(id = "shopping_cart_container")
    WebElement iconCart;

    // ações
    public String lerCabecalhoProdutos() {
        return productsHeader.getText();
    }

    public void clicarProductBackpack() {
        btnProductBackpack.click();
    }

    public void clicarProductBike() {
        btnProductBike.click();
    }

    public void clicarProductBolt() {
        btnProductBolt.click();
    }

    public void clicarProductJacket() {
        btnProductJacket.click();
    }

    public void clicarCart() {
        iconCart.click();
    }

}
