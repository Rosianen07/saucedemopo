package stepsPO;

import static org.junit.Assert.assertEquals;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import pages.Base;
import pages.CartPage;
import pages.CheckoutCompletePage;
import pages.CheckoutOnePage;
import pages.CheckoutTwoPage;
import pages.HomePage;
import pages.InventoryPage;

public class ComprarProduto {

    final WebDriver driver;
    private HomePage homePage;
    private InventoryPage inventoryPage;
    private CheckoutOnePage checkoutOnePage;
    private CheckoutTwoPage checkoutTwoPage;
    private CheckoutCompletePage checkoutCompletePage;
    private CartPage cartPage;

    public String produto;

    public ComprarProduto(Base base) {
        this.driver = base.driver;
    }

    @Dado("que acesso o site {string}")
    public void que_acesso_o_site(String url) {
        homePage = new HomePage(driver);
        homePage.acessarHomePage(url);
        assertEquals("Swag Labs", homePage.lerNomeDaGuia());

    }

    @E("insiro o usuario {string} e a senha {string}")
    public void insiro_o_usuario_e_a_senha(String usuario, String senha) {
        homePage.byUsuario((usuario));
        homePage.bySenha(senha);

    }

    @Quando("clico no login")
    public void clico_no_login() {
        homePage.clicarLogin();
        inventoryPage = new InventoryPage(driver);

    }

    @Entao("visualizo os produtos")
    public void visualizo_os_produtos() {
        assertEquals("Swag Labs", inventoryPage.lerNomeDaGuia());
        assertEquals("Products", inventoryPage.lerCabecalhoProdutos());

    }

    @Quando("adiciono os itens {string}, {string}, {string} e {string} ao carrinho")
    public void adiciono_os_itens_e_ao_carrinho(String produto1, String produto2, String produto3, String produto4) {
        inventoryPage.clicarProductBackpack();
        inventoryPage.clicarProductBike();
        inventoryPage.clicarProductBolt();
        inventoryPage.clicarProductJacket();

    }

    @Entao("clico no carrinho")
    public void clico_no_carrinho() {
        inventoryPage.clicarCart();
        cartPage = new CartPage(driver);

    }

    @E("visualizo os produtos na tela seu carrinho")
    public void visualizo_os_produtos_na_tela_seu_carrinho() {
        assertEquals("Swag Labs", cartPage.lerNomeDaGuia());
        assertEquals("Your Cart", cartPage.lerCabecalhoCarrinho());

    }

    @Entao("clico no checkout")
    public void clico_no_checkout() {
        cartPage.clicarCheckout();
        checkoutOnePage = new CheckoutOnePage(driver);

    }

    @E("visualizo a tela suas informacoes")
    public void visualizo_a_tela_suas_informacoes() {
        assertEquals("Swag Labs", checkoutOnePage.lerNomeDaGuia());
        assertEquals("Checkout: Your Information", checkoutOnePage.lerCabecalhoCheckoutOne());

    }

    @Entao("insiro {string}, {string} e {string}")
    public void insiro_e(String firstName, String lastName, String postalCode) {
        checkoutOnePage.preencherFirstName(firstName);
        checkoutOnePage.preencherLastName(lastName);
        checkoutOnePage.preencherPostalCode(postalCode);

    }

    @E("clico no continue")
    public void clico_no_continue() {
        checkoutOnePage.clicarContinue();
        checkoutTwoPage = new CheckoutTwoPage(driver);

    }

    @Quando("visualizo o preco total")
    public void visualizo_o_preco_total() {
        assertEquals("Swag Labs", checkoutTwoPage.lerNomeDaGuia());
        assertEquals("Checkout: Overview", checkoutTwoPage.lerCabecalhoCheckoutTwo());
        assertEquals("Total: $114.44", checkoutTwoPage.lerValorTotal());

    }

    @Entao("clico no finish")
    public void clico_no_finish() {
        checkoutTwoPage.clicarFInish();
        checkoutCompletePage = new CheckoutCompletePage(driver);

    }

    @E("visualizo a mensagem de sucesso")
    public void visualizo_a_mensagem_de_sucesso() {
        assertEquals("Swag Labs", checkoutCompletePage.lerNomeDaGuia());
        assertEquals("Checkout: Complete!", checkoutCompletePage.lerCabecalhoCheckoutComplete());
        assertEquals("Thank you for your order!", checkoutCompletePage.lerAgradecimento());

    }

    @E("clico no back home")
    public void clico_no_back_home() {
        checkoutCompletePage.clicarBackHome();
        inventoryPage = new InventoryPage(driver);

    }

}