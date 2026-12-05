package iscteiul.ista.blackbattleship;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// page_url = https://www.jetbrains.com/
public class MainPage {
    @FindBy(xpath = "//*[@data-test-marker='Products']") //'Developer Tools']")
    public WebElement seeDeveloperToolsButton;

    @FindBy(xpath = "//*[@data-test='suggestion-link']") //suggestion-action']")
    public WebElement findYourToolsButton;

    @FindBy(xpath = "//div[@data-test='main-menu-item'and @data-test-marker = 'Products']") // and @data-test-marker = 'Developer Tools']")
    public WebElement toolsMenu;

    @FindBy(css = "[data-test='site-header-search-action']")
    public WebElement searchButton;

    @FindBy(css = "button[class='ch2-btn ch2-allow-all-btn ch2-btn-primary']")
    public WebElement cookieAllowButton;

    /** Caixa de pesquisa (no pop-up da pesquisa e na página de resultados). Antes: [data-test='search-input'] */
    @FindBy(css = "[data-test-id='search-input']")
    public WebElement searchInputField;

    /** Submenu que aparece ao abrir o menu "Products". */
    @FindBy(css = "div[data-test='main-submenu']")
    public WebElement menuPopup;

    /** Caixa de pesquisa da página de resultados (dentro do contentor data-test="search-full"). */
    @FindBy(css = "[data-test='search-full'] [data-test-id='search-input']")
    public WebElement searchPageField;

    /** Contentor da página de produtos (/products/). Antes: id="products-page" */
    @FindBy(css = ".products-overview-page")
    public WebElement productsPage;

    private final WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /**
     * Closes the cookie consent popup by clicking the "Allow All" button.
     * This method encapsulates the interaction with the popup element.
     */
    public void closePopUp() {
        cookieAllowButton.click();
    }

    /**
     * Abre a pesquisa, escreve o texto e submete com Enter.
     * O antigo botão [data-test='full-search-button'] deixou de existir.
     *
     * @param text texto a pesquisar
     */
    public void search(String text) {
        searchButton.click();
        searchInputField.sendKeys(text);
        pause(2000); // dá tempo ao site para processar o texto, como faria um humano
        searchInputField.sendKeys(Keys.ENTER);
    }

    /**
     * Pausa a execução durante o tempo indicado.
     *
     * @param millis tempo de pausa em milissegundos
     */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Espera que a página de resultados carregue e que a caixa de pesquisa
     * dessa página fique preenchida, e devolve o texto que lá está.
     *
     * @return o valor da caixa de pesquisa da página de resultados
     */
    public String getSearchPageValue() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeToBeNotEmpty(searchPageField, "value"));
        return searchPageField.getAttribute("value");
    }
}