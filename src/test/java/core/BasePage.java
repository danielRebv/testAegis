package core;

import driver.DriverManager;
import org.apache.poi.ss.usermodel.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.database.DatabaseManager;
import utils.devTools.NetworkInterceptor;
import utils.fileTools.PDFBox;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.Normalizer;
import java.text.NumberFormat;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor js;

    protected String storedString;

    protected String storedString2;

    protected String storedString3;

    protected List<String> storedListString = new ArrayList<>();

    protected List<String> storedListString2 = new ArrayList<>();

    protected List<Map<String, Object>> storedStringObject;

    protected int storedInt;

    protected boolean storedBoolean;

    protected boolean storedBoolean2;

    protected NetworkInterceptor interceptor = new NetworkInterceptor();
    private static final Logger log = LoggerFactory.getLogger(BasePage.class);

    private static final String GREEN = "\u001B[32m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String FORMATO_NUMERO = "^\\d+$";
    private static final String FORMATO_NUMERO_DECIMALES = "^\\d+,\\d{2}$";
    private static final Pattern FECHA_PATTERN = Pattern.compile("^\\d{1,2}\\s[a-zA-Záéíóúñ]{3,9}\\s\\d{4}$");
    private static final Pattern MONTO_PATTERN = Pattern.compile("^\\$[0-9]{1,3}(\\.[0-9]{3})*$");
    protected List<String> listText;


    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;

        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 15), this);
    }

    // =========================================
    // WAITS
    // =========================================

    protected boolean waitElementDisplayed(WebElement element) {
        try {
            Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(15))
                    .pollingEvery(Duration.ofSeconds(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            return fluentWait.until(d -> element.isDisplayed());

        } catch (TimeoutException e) {
            throw new TimeoutException("[BasePage] No se logró encontrar el elemento en 15 segundos: " + element);
        } catch (Exception e) {
            throw new RuntimeException("[BasePage] Error en la ejecución: " + e.getMessage(), e);
        }
    }

    protected boolean waitAnyElementDisplayed(long timeoutSeconds, WebElement... elements) {
        try {
            Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutSeconds))
                    .pollingEvery(Duration.ofSeconds(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            return fluentWait.until(d ->
                    Arrays.stream(elements).anyMatch(element -> {
                        try {
                            return element.isDisplayed();
                        } catch (Exception e) {
                            return false;
                        }
                    })
            );

        } catch (TimeoutException e) {
            throw new TimeoutException("[BasePage] Ninguno de los elementos especificados se mostró en "
                    + timeoutSeconds + " segundos.");
        }
    }


    protected boolean waitElementClickable(WebElement element) {
        try {
            Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(15))
                    .pollingEvery(Duration.ofSeconds(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            return fluentWait.until(driver ->
                    element.isDisplayed() && element.isEnabled());

        } catch (TimeoutException e) {
            throw new TimeoutException(
                    "[BasePage] El elemento no estuvo clickeable en 15 segundos: " + element
            );
        } catch (Exception e) {
            throw new RuntimeException(
                    "[BasePage] Error al esperar elemento : " + element
                            + ". \n" + e.getMessage(), e
            );
        }
    }

    protected boolean waitElementDisplayed(WebElement element, long timeoutSeconds) {
        try {
            Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutSeconds))
                    .pollingEvery(Duration.ofSeconds(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            return fluentWait.until(d -> element.isDisplayed());

        } catch (TimeoutException e) {
            throw new TimeoutException("[BasePage] No se logró encontrar el elemento en "
                    + timeoutSeconds + " segundos: " + element);
        }
    }

    protected boolean waitElementIsVisible(WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean waitElementsAreVisible(List<WebElement> elements) {
        try {
            return wait.until(d -> {
                if (elements.isEmpty()) {
                    return false;
                }
                return elements.stream().allMatch(WebElement::isDisplayed);
            });
        } catch (TimeoutException e) {
            return false;
        }
    }


    protected boolean waitElementIsEnabled(WebElement element) {
        try {
            return wait.until(d -> element.isEnabled());
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean waitElementsAreEnabled(List<WebElement> elements) {
        try {
            return wait.until(d -> {
                if (elements.isEmpty()) {
                    return false;
                }
                return elements.stream().allMatch(WebElement::isEnabled);
            });
        } catch (TimeoutException e) {
            return false;
        }
    }


    protected boolean waitUntilElementIsInvisible(WebElement element) {
        try {
            Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(15))
                    .pollingEvery(Duration.ofSeconds(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            return fluentWait.until(d -> {
                try {
                    return !element.isDisplayed();
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    return true;
                }
            });

        } catch (TimeoutException e) {
            throw new TimeoutException("[BasePage] El elemento no se volvió invisible en 15 segundos: " + element);
        }
    }

    protected boolean waitElementDisappear(WebElement element, int timeoutSeconds) {
        try {
            Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutSeconds))
                    .pollingEvery(Duration.ofSeconds(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            return fluentWait.until(d -> {
                try {
                    return !element.isDisplayed();
                } catch (Exception e) {
                    return true;
                }
            });

        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void waitUntilElement(By locator, Duration timeout) {
        new FluentWait<>(driver)
                .withTimeout(timeout)
                .pollingEvery(Duration.ofSeconds(1))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean waitElementContainsText(WebElement element, String expectedText) {
        try {
            Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(15))
                    .pollingEvery(Duration.ofSeconds(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);
            return fluentWait.until(d ->
                    getText(element).trim().contains(expectedText));
        } catch (TimeoutException e) {
            throw new TimeoutException(
                    "[BasePage] El texto '" + expectedText +
                            "' no apareció en el elemento en 15 segundos."
            );
        }
    }

    protected void waitStaleness(WebElement element) {
        wait.until(ExpectedConditions.stalenessOf(element));
    }

    protected void waitStalene(WebElement element) {
        waitStaleness(element);
    }

    protected void waitLoaderDisappear() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector(".loader-overlay")));
    }

    public void waitForLoaderToDisappear(WebElement loaderLocator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.invisibilityOf(loaderLocator));
    }

    protected boolean isVisible(WebElement element, int timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (NullPointerException | NoSuchElementException | TimeoutException e) {
            return false;
        }
    }

    protected boolean isVisibleByXpath(String xpath, int timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            return true;
        } catch (NullPointerException | NoSuchElementException | TimeoutException e) {
            return false;
        }
    }

    protected boolean isAnyElementDisplayed(WebElement... elements) {
        for (WebElement element : elements) {
            try {
                if (element.isDisplayed()) {
                    return true;
                }
            } catch (Exception ignored) {
                // Continúa con el siguiente elemento
            }
        }
        return false;
    }

    protected boolean elementNotDisplayed(WebElement element) {
        try {
            waitElementDisplayed(element);
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    protected boolean isElementNotDisplayed(WebElement element, int timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.visibilityOf(element));
            logInfo("[BasePage] El elemento se mostró dentro de "
                    + timeoutSeconds + " segundos.");
            return false;
        } catch (TimeoutException e) {
            logInfo("[BasePage] El elemento no se mostró dentro de "
                    + timeoutSeconds + " segundos.");
            return true;
        }
    }

    // =========================================
    // BASIC ELEMENT ACTIONS
    // =========================================

    protected void click(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento: " + element, e);
        }
    }

    protected void clickTagNormalizeSpace(String tag, String text) {
        try {
            click(driver.findElement(By.xpath(
                    String.format("//%s[normalize-space(.)='%s']", tag, text))));
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected void clickTagTitle(String tag, String text) {
        try {
            click(driver.findElement(By.xpath(
                    String.format("//%s[@title='%s']", tag, text))));
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected void clickTagNormalizeSpaceAncestor(String tag, String text, String ancestor) {
        try {
            click(driver.findElement(By.xpath(
                    String.format("//%s[normalize-space(.)='%s']/ancestor::%s", tag, text, ancestor))));
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected void clickSubMenuOption(String subMenuName, String optionMenu) {
        By locator = By.xpath(
                "//p[normalize-space()='" + subMenuName +
                        "']/..//p[normalize-space()='" + optionMenu + "']"
        );

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator))
                .click();
    }

    protected void clickTagContainsOwnText(String tag, String text) {
        try {
            click(driver.findElement(By.xpath(
                    String.format("//%s[contains(text(),'%s')]", tag, text))));
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected void clickTagContainsDescendantText(String tag, String text) {
        try {
            click(driver.findElement(By.xpath(
                    String.format("//%s[contains(.,'%s')]", tag, text))));
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected void clickTagFollowingTagByText(String tag, String text, String tag2, String text2) {
        try {
            click(driver.findElement(By.xpath(
                    String.format("//%s[text()='%s']//following::%s[text()='%s']", tag, text, tag2, text2))));
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected void clickButtonInRow(String rowText, String buttonLabel) {
        clickJs(driver.findElement(
                By.xpath(
                        String.format(
                                "//tr[.//*[normalize-space()='%s']]//ds-button[@label='%s']",
                                rowText,
                                buttonLabel
                        )
                )
        ));
    }

    protected void clickByTitle(String text) {
        By locator = By.xpath(
                "//span[@title='" + text + "']"
        );
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator))
                .click();
    }

    protected void clickById(String id) {
        click(driver.findElement(By.id(id)));
    }


    protected void clickButtonByText(String text) {
        By locator = By.xpath(
                "//div[normalize-space(.)='" + text + "']/..//button"
        );
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator))
                .click();
    }

    protected void clickByTextContains(String text) {
        By locator = By.xpath(
                "//span[contains(text(),'" + text + "')]"
        );
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator))
                .click();
    }

    protected void clickRadioByTextContains(String text) {
        By locator = By.xpath(
                "(//span[contains(text(),'" + text + "')]//preceding::span[@class=\"custom-radio\"])[last()]"
        );
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator))
                .click();
    }

    protected void clickSpecificDestinationAccount(String text) {
        try {
            click(driver.findElement(By.xpath(
                    String.format("//div[contains(text(),'%s')]/ancestor::div[@class=\"pading-list-item\"]", text))));
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }


    protected void clickJsTagNormalizeSpace(String tag, String text) {
        clickJs(driver.findElement(By.xpath(
                String.format("//%s[normalize-space(.)='%s']", tag, text))));
    }

    protected void clickDynamicDinamicTextDsButton(String text, String button) {
        try {
            By locator = By.xpath("//div[contains(text(),'" + text + "')]//following::ds-button[contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + button + "')]//button");
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator))
                    .click();
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected void clickJs(WebElement element) {
        try {
            waitElementClickable(element);
            js.executeScript("arguments[0].click();", element);
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento: " + element, e);
        }
    }

    protected void clickJSTagContains(String tag, String text) {
        try {
            WebElement element = driver.findElement(By.xpath(
                    String.format("//%s[contains(text(),'%s')]", tag, text)));
            waitElementClickable(element);
            scrollCenterElement(element);
            js.executeScript("arguments[0].click();", element);
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected boolean clickJsShadow(WebElement element) {
        try {
            if (element == null) {
                throw new RuntimeException("[BasePage] El elemento es nulo");
            }

            js.executeScript(
                    "arguments[0].dispatchEvent(new MouseEvent('click', " +
                            "{ bubbles: true, composed: true, cancelable: true }));",
                    element
            );
            return true;
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento:" + element, e);
        }
    }

    protected void doubleClick(WebElement element) {
        waitElementDisplayed(element);
        actions.doubleClick(element).perform();
    }

    protected void clickUntilAttributeValue(
            WebElement element, String attribute,
            String expectedValue) {
        int attempts = 0;

        while (!expectedValue.equals(
                element.getAttribute(attribute))
                && attempts < 5) {

            clickJs(element);
            espera(Duration.ofMillis(500));

            attempts++;
        }

        Assertions.assertEquals(
                expectedValue,
                element.getAttribute(attribute),
                String.format(
                        "No se logró obtener el valor '%s' para el atributo '%s'.",
                        expectedValue,
                        attribute
                )
        );
    }

    protected void hoverToElement(WebElement element) {
        waitElementDisplayed(element);
        actions.moveToElement(element).perform();
    }

    protected String getTextOnHover(WebElement elementToHover, WebElement tooltipElement) {
        hoverToElement(elementToHover);
        waitElementDisplayed(tooltipElement);
        return getText(tooltipElement);
    }

    protected void clickElements(WebElement... elements) {
        for (WebElement element : elements) {
            click(element);
        }
    }

    protected void clickElementsJs(List<WebElement> elements) {
        Assertions.assertFalse(elements.isEmpty(), "[BasePage] La lista de elementos está vacía");
        waitElementDisplayed(elements.get(0));

        for (WebElement element : elements) {
            js.executeScript("arguments[0].click();", element);
        }
    }

    protected void clickElementInListByText(List<WebElement> elements, String valueSearchAndClick) {
        WebElement element = findElementByText(elements, valueSearchAndClick);
        actions.click(element).perform();
    }

    protected void doubleClickElementInListByText(List<WebElement> elements, String valueSearchAndClick) {
        WebElement element = findElementByText(elements, valueSearchAndClick);
        actions.doubleClick(element).perform();
    }

    private WebElement findElementByText(List<WebElement> elements, String valueSearch) {
        Assertions.assertFalse(elements.isEmpty(), "[BasePage] La lista de elementos está vacía");

        waitElementDisplayed(elements.get(0));

        return elements.stream()
                .filter(element -> element.getText().contains(valueSearch))
                .findFirst()
                .orElseThrow(() -> new RuntimeException(
                        "[BasePage] No se encontró elemento con texto: " + valueSearch
                ));
    }

    protected void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    public void typeWithAction(WebElement input, String value) {
        Keys cmdCtrl = System.getProperty("os.name").toLowerCase().contains("mac")
                ? Keys.COMMAND
                : Keys.CONTROL;
        actions.moveToElement(input).click().pause(Duration.ofMillis(300))
                .keyDown(cmdCtrl).sendKeys("a").keyUp(cmdCtrl).pause(Duration.ofMillis(300))
                .sendKeys(value).sendKeys(Keys.ENTER).perform();
    }

    protected void write(WebElement element, String message) {
        waitElementDisplayed(element);
        element.sendKeys(message);
    }

    protected void writeWithAction(WebElement element, String text) {
        waitElementDisplayed(element);
        actions.moveToElement(element).sendKeys(text).perform();
    }

    protected void writeXpath(String xpath, String message) {
        write(driver.findElement(By.xpath(xpath)), message);
    }

    protected void writeAndSendEnter(WebElement element, String text) {
        write(element, text);
        pressEnter(element);
    }

    protected void pressEnter(WebElement element) {
        element.sendKeys(Keys.ENTER);
    }

    protected void pressTab(WebElement element) {
        element.sendKeys(Keys.TAB);
    }

    protected void pressEscape(WebElement element) {
        element.sendKeys(Keys.ESCAPE);
    }

    protected void clear(WebElement element) {
        waitElementDisplayed(element);
        element.clear();
    }

    protected void clearTextJs(WebElement element) {
        waitElementDisplayed(element);
        js.executeScript("arguments[0].value = '';", element);
    }

    protected void clearInputJs(WebElement element) {
        js.executeScript(
                "arguments[0].value=''; arguments[0].dispatchEvent(new Event('input'));",
                element
        );
    }

    protected void setInputValueWithJs(WebElement element, String value, long timeoutSeconds) {
        waitElementDisplayed(element, timeoutSeconds);

        js.executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                element,
                value
        );
    }

    protected void removeFocus(WebElement element) {
        js.executeScript("arguments[0].blur();", element);
    }

    protected String getText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText().trim();
    }

    protected Integer getInt(String text) {
        return Integer.parseInt(extractDigit(text));
    }

    protected String appendQuotedValue(
            String message,
            String value) {

        return message + " \"" + value + "\"";
    }


    protected List<String> getTexts(List<WebElement> elements) {
        return elements.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .map(BasePage::cleanSpaces)
                .collect(Collectors.toList());
    }

    protected String getFormattedValue(WebElement element) {
        return getText(element)
                .replace("$", "")
                .replace(".", "")
                .trim();
    }

    protected String getElementNumber(WebElement element) {
        return getText(element).replaceAll("[^0-9]", "");
    }

    protected String getStringNumber(String texto) {
        if (texto == null) return "";
        return texto.replaceAll("[^0-9]", "");
    }

    protected void selectByVisibleText(WebElement element, String text) {
        waitElementDisplayed(element);
        new Select(element).selectByVisibleText(text);
    }

    protected String formatCompanyText(String text) {
        if (text == null || text.isBlank()) {
            return text;
        }

        return Arrays.stream(text.trim().split("\\s+"))
                .map(word -> word.substring(0, 1).toUpperCase()
                        + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }

    protected String normalizeRut(String rut) {
        return rut == null
                ? ""
                : rut.replace(".", "")
                .replace("-", "")
                .trim();
    }

    protected List<String> normalizeRuts(List<String> ruts) {
        return ruts.stream()
                .map(this::normalizeRut)
                .toList();
    }

    protected String normalizeRutForDatabase(String rut) {
        if (rut == null || rut.isBlank()) {
            return "";
        }

        String normalizedRut = rut.replace(".", "")
                .replace("-", "")
                .trim()
                .toUpperCase();

        return String.format("%10s", normalizedRut)
                .replace(' ', '0');
    }

    public int countElement(String xpathDinamico) {
        return driver.findElements(By.xpath(xpathDinamico)).size();
    }

    protected boolean hasElements(List<?> list) {
        return list != null && !list.isEmpty();
    }

    // =========================================
    // SCROLL
    // =========================================

    protected void scrollElementActions(WebElement element) {
        WheelInput.ScrollOrigin scrollOrigin = WheelInput.ScrollOrigin.fromElement(element);
        actions.scrollFromOrigin(scrollOrigin, 0, 250).perform();
    }

    protected void scrollDownElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    protected void scrollCenterElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    protected void scrollElementPixel(WebElement element, int pixel) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("window.scrollBy(0," + pixel + ");");
    }

    protected void scrollPixel(int pixel) {
        js.executeScript("window.scrollBy(0," + pixel + ");");
    }

    protected void scrollElementModalPixel(WebElement modal, WebElement element, int pixel) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + arguments[1];", modal, pixel);
    }

    protected void scrollToTop() {
        js.executeScript("document.body.scrollTop = 0; document.documentElement.scrollTop = 0;");
    }

    protected void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    protected void scrollDownActions(int veces){
        Actions actions = new Actions(driver);

        for (int i = 0; i < veces; i++) {
            actions.sendKeys(Keys.PAGE_DOWN).perform();
        }
    }

    protected void scrollMoveToElement(WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }
    // =========================================
    // WINDOWS, FRAMES & ALERTS
    // =========================================

    protected void navigateTo(String url) {
        driver.navigate().to(url);
    }

    protected void refreshPage() {
        driver.navigate().refresh();

        wait.until(driver ->
                Objects.equals(((JavascriptExecutor) driver)
                        .executeScript("return document.readyState"), "complete"));
    }

    protected void switchToNewWindow() {
        String currentWindow = driver.getWindowHandle();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(d -> d.getWindowHandles().size() > 1);

            driver.getWindowHandles().stream()
                    .filter(handle -> !handle.equals(currentWindow))
                    .findFirst()
                    .ifPresent(driver.switchTo()::window);

        } catch (TimeoutException e) {
            throw new RuntimeException(
                    "[BasePage] No se abrió una nueva ventana dentro del tiempo esperado.", e
            );
        }
    }

    protected void waitForAndSwitchToNewWindow(Set<String> ventanasAntes, int timeoutSegundos) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSegundos));
            wait.until(d -> d.getWindowHandles().size() > ventanasAntes.size());
            for (String ventana : driver.getWindowHandles()) {
                if (!ventanasAntes.contains(ventana)) {
                    driver.switchTo().window(ventana);
                    return;
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("[BasePage] No existe una nueva ventana para cambiar el foco");
        }

    }

    protected void clickAndSwitchToNewWindow(WebElement element) {
        Set<String> ventanasAntes = driver.getWindowHandles();

        waitElementIsEnabled(element);
        click(element);

        waitForAndSwitchToNewWindow(ventanasAntes, 10);
    }

    public void changeTab() {
        String pestanaActual = driver.getWindowHandle();
        Set<String> pestanas = driver.getWindowHandles();
        Assertions.assertTrue(pestanas.size() > 1,
                "No hay una pestaña adicional para cambiar. Pestañas abiertas: " + pestanas.size());
        driver.close();
        Set<String> pestanasRestantes = driver.getWindowHandles();
        Assertions.assertFalse(pestanasRestantes.isEmpty(),
                "No quedaron pestañas abiertas luego de cerrar la pestaña actual.");
        for (String pestana : pestanasRestantes) {
            if (!pestana.equals(pestanaActual)) {
                driver.switchTo().window(pestana);
                return;
            }
        }
        driver.switchTo().window(pestanasRestantes.iterator().next());
    }

    protected void backOldWindow(WebDriver ignoredDriver, String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    protected int getWindowsSize() {
        return driver.getWindowHandles().size();
    }

    protected String getNewUrl(WebDriver ignoredDriver) {
        switchToNewWindow();
        return driver.getCurrentUrl();
    }

    protected void switchToFrame(WebElement frameElement) {
        waitElementDisplayed(frameElement);
        driver.switchTo().frame(frameElement);
    }

    protected void switchToDefaultFrame() {
        driver.switchTo().defaultContent();
    }

    protected void openUrlInNewTab(String url) {
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(url);
    }

    protected void switchToFirstWindow() {
        String firstWindow = driver.getWindowHandles()
                .iterator()
                .next();

        driver.switchTo().window(firstWindow);
    }

    protected void closeCurrentTabAndReturnToFirst() {
        String firstWindow = driver.getWindowHandles()
                .iterator()
                .next();

        driver.close();
        driver.switchTo().window(firstWindow);
        driver.switchTo().defaultContent();
    }

    protected void enableCookieCapture() {
        interceptor.init(DriverManager.getDriver());
        interceptor.captureCookieFromHost("bice.cl");
    }

    protected void waitAndSaveCapturedCookie(String filePath) {
        interceptor.waitAndSaveCapturedCookie(
                filePath,
                java.time.Duration.ofSeconds(15)
        );
    }


    protected void confirmModalAlert(String opcion) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.alertIsPresent());

            Alert alert = driver.switchTo().alert();

            if ("aceptar".equalsIgnoreCase(opcion)) {
                alert.accept();
            } else if ("cancelar".equalsIgnoreCase(opcion)) {
                alert.dismiss();
            } else {
                throw new IllegalArgumentException("[BasePage] Opción inválida para alert: " + opcion);
            }

        } catch (RuntimeException e) {
            throw new RuntimeException("[BasePage] No se logró interactuar con el modal", e);
        }
    }

    protected void allowClipboardPermission() {
        try {
            ((ChromeDriver) driver).executeCdpCommand(
                    "Browser.getVersion",
                    Map.of()
            );

            System.out.println("CDP funciona");
            URI uri = URI.create(driver.getCurrentUrl());
            String origin = uri.getScheme() + "://" + uri.getHost();

            ((ChromeDriver) driver).executeCdpCommand(
                    "Browser.grantPermissions",
                    Map.of(
                            "origin", origin,
                            "permissions", List.of(
                                    "clipboardReadWrite",
                                    "clipboardSanitizedWrite"
                            )
                    )
            );

        } catch (Exception e) {
            System.out.println("CDP NO funciona");
            e.printStackTrace();
        }
    }


    // =========================================
    // ASSERTIONS / VALIDATIONS
    // =========================================

    protected void failTest(String message) {
        printError(message);
        Assertions.fail(message);
    }

    protected void assertTrue(boolean condition) {
        Assertions.assertTrue(condition);
    }

    protected void assertTrue(boolean condition, String message) {
        Assertions.assertTrue(condition, message);
    }

    protected void assertElementDisplayed(WebElement element) {
        Assertions.assertTrue(waitElementDisplayed(element), "Elemento no se muestra");
    }

    protected void assertElementDisplayed(WebElement element, int timeout) {
        Assertions.assertTrue(waitElementDisplayed(element, timeout), "Elemento no se muestra");
    }

    protected void assertElementDisplayedByTextNormalizeTag(String tag, String text) {
        Assertions.assertTrue(waitElementDisplayed(driver.findElement(By.xpath(
                String.format("//%s[normalize-space(.)='%s']", tag, text)))), "Elemento no se muestra");
    }

    protected void assertElementDisplayedByTextNormalizeOrTag(String tag1, String tag2, String text) {
        By locator = By.xpath(String.format("//%s[normalize-space(.)='%s'] | //%s[normalize-space(.)='%s']",
                tag1, text, tag2, text));
        Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed(),
                "Elemento no se muestra");
    }

    protected void assertElementDisplayedByTextTitleTag(String tag, String text) {
        Assertions.assertTrue(waitElementDisplayed(driver.findElement(By.xpath(
                String.format("//%s[@title='%s']", tag, text)))), "Elemento no se muestra");
    }

    protected void assertElementDisplayedByTextContainsTag(String tag, String text) {
        Assertions.assertTrue(waitElementDisplayed(driver.findElement(By.xpath(
                String.format("//%s[contains(text(),'%s')]", tag, text)))), "Elemento no se muestra");
    }

    protected void assertElementCSSDisplayedByForTag(String tag, String valorFor) {
        Assertions.assertTrue(waitElementDisplayed(driver.findElement(By.cssSelector(
                String.format("%s[for='%s']", tag, valorFor)))),
                "Elemento no se muestra"
        );
    }

    protected void assertElementAncestorContainsClass(String ancestorTag, String childTag, String text, String expectedClass) {
        Assertions.assertTrue(waitElementDisplayed(driver.findElement(By.xpath(
                String.format("//%s[contains(text(),'%s')]/ancestor::%s[contains(@class,'%s')]", childTag, text, ancestorTag, expectedClass)))),
                String.format("El ancestro <%s> del elemento <%s> '%s' no contiene la clase '%s'", ancestorTag, childTag, text, expectedClass));
    }

    protected void assertElementEnabled(WebElement element) {
        waitElementIsEnabled(element);
        Assertions.assertTrue(element.isEnabled(), "Elemento no esta habilitado");
    }

    protected void assertTagElementIsDisplayedByText(String text) {
        By locator = By.xpath("//span[contains(normalize-space(.),'" + text + "')]");
        WebElement element = driver.findElement(locator);
        wait.until(ExpectedConditions.visibilityOf(element));
        assertTrue(element.isDisplayed(), "El elemento no está visible: " + locator);
    }

    protected void assertAnyElementTextEquals(String expectedText, WebElement... elements) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        for (WebElement element : elements) {
            try {
                String actual = wait.until(ExpectedConditions.visibilityOf(element))
                        .getText()
                        .trim();
                if (actual.equals(expectedText.trim())) {
                    return;
                }
            } catch (Exception ignored) {
            }
        }
        Assertions.fail("No se encontró ningún elemento con el texto esperado: " + expectedText);
    }

    protected void assertCuantityEquals(int expected, int actual) {
        Assertions.assertEquals(expected, actual);
    }

    protected void assertCuantityEquals(int expected, int actual, String message) {
        Assertions.assertEquals(expected, actual, message);
    }

    protected void assertIntEquals(int expected, int actual) {
        Assertions.assertEquals(expected, actual);
    }

    protected void assertTextEquals(String expected, String actual) {
        Assertions.assertEquals(expected, actual);
    }

    protected void assertTextEquals(String expected, String actual, String message) {
        Assertions.assertEquals(expected, actual, message);
    }

    protected void assertTextNormalizeEquals(String text, String expected) {
        String actual = normalizeText(text);
        String expectedNormalized = normalizeText(expected);
        Assertions.assertEquals(actual, expectedNormalized,
                "El texto no coincide.");
    }

    protected void assertElementTextEquals(WebElement element, String expectedText) {
        Assertions.assertEquals(expectedText, getText(element));
    }

    protected void assertElementTextEquals(WebElement element, String expectedText, String message) {
        Assertions.assertEquals(expectedText, element.getText(), message);
    }

    protected void assertElementTextEqualsIgnoreCase(WebElement element, String expectedText) {
        Assertions.assertTrue(expectedText.equalsIgnoreCase(element.getText().trim()),
                String.format("El texto no coincide. Esperado='%s' | Actual='%s'",
                        expectedText,
                        element.getText()
                )
        );
    }

    protected void assertElementTextNormalizeEquals(WebElement element, String expected) {
        String actual = normalizeText(element.getText());
        String expectedNormalized = normalizeText(expected);
        assertEquals(actual, expectedNormalized,
                "El texto no coincide.");
    }

    protected void assertElementTextNormalizeEquals(WebElement element, String expected, String mensaje) {
        String actual = normalizeText(element.getText());
        String expectedNormalized = normalizeText(expected);
        assertEquals(actual, expectedNormalized,
                mensaje);
    }

    protected void assertTextContains(String text, String expectedText) {
        Assertions.assertNotNull(text, "Texto no puede ser nulo");
        Assertions.assertTrue(text.contains(expectedText),
                String.format("El texto no contiene '%s'", expectedText));
    }

    protected void assertElementTextContains(WebElement element, String expectedText) {
        Assertions.assertTrue(getText(element).contains(expectedText),
                String.format("El texto no contiene '%s'", expectedText));
    }

    protected void assertElementTextMatches(WebElement element, String regex) {
        Assertions.assertTrue(getText(element).matches(regex),
                "El texto no cumple el formato esperado");
    }

    protected void assertElementTextEqualsNormalizedSpaces(String expectedText, WebElement element) {
        String expectedNormalized = expectedText.replaceAll("\\s+", " ").trim();
        String actualNormalized = element.getText().replaceAll("\\s+", " ").trim();

        Assertions.assertEquals(expectedNormalized, actualNormalized,
                "El texto del WebElement (normalizado) no coincide con el esperado");
    }

    protected void assertTextOnHover(WebElement elementToHover, WebElement tooltipElement, String expectedText) {
        hoverToElement(elementToHover);
        waitElementDisplayed(tooltipElement);
        assertElementTextEquals(tooltipElement, expectedText);
    }

    protected void assertFalse(boolean condition) {
        Assertions.assertFalse(condition);
    }

    protected void assertFalse(boolean condition, String message) {
        Assertions.assertFalse(condition, message);
    }

    protected void assertListNotEmpty(List<?> list) {
        Assertions.assertNotNull(list, "La lista es nula");
        Assertions.assertFalse(list.isEmpty(), "Lista esta vacía");
    }

    protected void assertListNotEmpty(List<?> list, String message) {
        Assertions.assertNotNull(list, "La lista es nula");
        Assertions.assertFalse(list.isEmpty(), message);
    }

    protected void assertListEmpty(List<?> list) {
        Assertions.assertNotNull(list, "La lista es nula");
        Assertions.assertTrue(list.isEmpty(), "Lista no esta vacía");
    }

    protected void assertListEmpty(List<?> list, String message) {
        Assertions.assertNotNull(list, "La lista es nula");
        Assertions.assertTrue(list.isEmpty(), message);
    }

    protected void assertListHaveText(List<WebElement> elements) {
        Assertions.assertFalse(elements.isEmpty(), "La lista de elementos está vacía.");
        Assertions.assertTrue(
                elements.stream()
                        .allMatch(element ->
                                !getText(element).isBlank()),
                "Uno o más elementos no contienen texto."
        );
    }

    protected void assertDatesValid(List<WebElement> elements, String... patterns) {
        Assertions.assertFalse(elements.isEmpty(), "La lista de fechas está vacía.");

        for (WebElement element : elements) {
            String text = getText(element);
            Assertions.assertFalse(text.isBlank(), "Se encontró una fecha vacía.");

            boolean valid = false;

            for (String pattern : patterns) {
                try {

                    DateTimeFormatter formatter =
                            new DateTimeFormatterBuilder()
                                    .parseCaseInsensitive()
                                    .appendPattern(pattern)
                                    .toFormatter(Locale.forLanguageTag("es-CL"));

                    LocalDate.parse(text, formatter);
                    valid = true;
                    break;

                } catch (DateTimeParseException ignored) {
                }
            }

            Assertions.assertTrue(
                    valid,
                    "La fecha '" + text
                            + "' no cumple ninguno de los formatos esperados."
            );
        }
    }

    protected void assertListEquals(List<String> expected, List<String> actual) {
        Assertions.assertEquals(expected, actual);
    }

    protected void assertListEquals(List<String> expected, List<String> actual, String message) {
        Assertions.assertEquals(expected, actual, message);
    }

    protected void assertListSizeEquals(List<?> expectedList, List<?> actualList) {
        Assertions.assertEquals(expectedList.size(), actualList.size(),
                "La cantidad de elementos no coincide");
    }

    protected void assertListElementTextsEquals(List<WebElement> actuales, List<String> esperadas) {
        assertEquals(esperadas.size(), actuales.size(),
                "La cantidad de elementos actuales no coincide con la esperada");

        for (int i = 0; i < esperadas.size(); i++) {
            assertEquals(
                    esperadas.get(i),
                    getText(actuales.get(i)).trim(),
                    "Error en columna: " + (i + 1)
            );
        }
    }

    protected void assertMapEquals(Map<String, String> expected, Map<String, String> actual, String message) {
        Assertions.assertEquals(expected, actual, message);
    }

    protected void assertListElementsContainText(List<WebElement> elements, String expectedText) {
        assertListNotEmpty(elements);
        for (WebElement element : elements) {
            String actualText = getText(element).replace("\n", " ").trim();
            Assertions.assertTrue(
                    actualText.toLowerCase().contains(expectedText.toLowerCase()),
                    String.format(
                            "Se esperaba que '%s' contuviera '%s'",
                            actualText,
                            expectedText
                    )
            );
        }
    }

    protected void assertUrl(String expectedUrl) {
        Assertions.assertEquals(expectedUrl, driver.getCurrentUrl(), "La URL actual no coincide con la esperada");
    }

    protected void assertSearchValueOnElementList(List<WebElement> elements, String valueSearch) {
        Assertions.assertFalse(elements.isEmpty(), "[BasePage] La lista de elementos está vacía");
        waitElementDisplayed(elements.getFirst());

        boolean found = elements.stream()
                .map(WebElement::getText)
                .anyMatch(text -> text.contains(valueSearch));

        Assertions.assertTrue(found, "No se logró validar el valor: " + valueSearch);
    }

    protected void assertSearchValueOnElementListIgnoreCase(List<WebElement> elements, String valueSearch) {
        Assertions.assertFalse(elements.isEmpty(), "[BasePage] La lista de elementos está vacía");
        waitElementDisplayed(elements.getFirst());

        String expected = cleanSpaces(valueSearch).toLowerCase();

        boolean found = elements.stream()
                .map(WebElement::getText)
                .map(BasePage::cleanSpaces)
                .map(String::toLowerCase)
                .anyMatch(text -> text.contains(expected));

        Assertions.assertTrue(
                found,
                "No se logró validar el valor: " + valueSearch
        );
    }

    protected void assertAllElementsMatch(List<WebElement> elements, Predicate<WebElement> condition) {
        Assertions.assertTrue(elements.stream().allMatch(condition),
                "No todos los elementos cumplen la condición esperada");
    }

    protected void assertElementsDisplayed(WebElement... elements) {
        for (WebElement element : elements) {
            wait.until(ExpectedConditions.visibilityOf(element));
            Assertions.assertTrue(element.isDisplayed(), "El elemento no está visible: " + element);
        }
    }

    protected void assertTagNormalizeSpaceDisplayed(String tag, String text) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(String.format(
                                "//%s[normalize-space()='%s']",
                                tag,
                                text))
                )
        );

        Assertions.assertTrue(
                element.isDisplayed(),
                "No se encontró el elemento <" + tag
                        + "> con texto: " + text
        );
    }

    protected void assertElementsDisplayedOptional(String nombreElemento, WebElement elemento) {
        if (elemento.isDisplayed()) {
            Assertions.assertTrue(elemento.isDisplayed(),
                    "El elemento opcional se detecto, pero no quedo visible: " + nombreElemento);
        }
    }

    protected void assertElementTextNotEmpty(WebElement element) {
        String text = element.getText().trim();
        Assertions.assertFalse(
                text.isEmpty(),
                "El elemento no contiene texto."
        );
    }

    protected void assertElementsNotDisplayed(WebElement... elements) {
        for (WebElement element : elements) {
            boolean hidden = wait.until(ExpectedConditions.invisibilityOf(element));
            Assertions.assertTrue(hidden, "El elemento continúa visible.");
        }
    }

    protected void assertElementsListDisplayed(List<WebElement> elements) {
        wait.until(driver -> !elements.isEmpty());
        for (WebElement element : elements) {
            wait.until(ExpectedConditions.visibilityOf(element));
            Assertions.assertTrue(element.isDisplayed(),
                    "El elemento no está visible."
            );
        }
    }

    protected void assertElementsListNotDisplayed(List<WebElement> elements) {
        for (WebElement element : elements) {
            wait.until(ExpectedConditions.visibilityOf(element));
            Assertions.assertFalse(element.isDisplayed(), "El elemento está visible: " + element);
        }
    }

    protected void assertElementsListEnable(List<WebElement> elements) {
        for (WebElement element : elements) {
            wait.until(ExpectedConditions.visibilityOf(element));
            Assertions.assertTrue(element.isEnabled(), "El elemento debería estar habilitado pero está deshabilitado: " + element);
        }
    }

    protected void assertElementsListNotEnable(List<WebElement> elements) {
        for (WebElement element : elements) {
            wait.until(ExpectedConditions.visibilityOf(element));
            Assertions.assertFalse(element.isEnabled(), "El elemento debería estar deshabilitado pero está habilitado: " + element);
        }
    }

    protected void assertElementCountGreaterThan(List<WebElement> elements, int expectedMinimum, String message) {
        Assertions.assertTrue(elements.size() > expectedMinimum, message);
    }

    protected void assertListElementsSizeGreaterOrEqual(List<WebElement> elements, int expectedSize, String message) {
        Assertions.assertTrue(elements.size() >= expectedSize, message);
    }

    protected void assertAllElementsTextEquals(List<WebElement> elements, String expectedText) {
        Assertions.assertTrue(getTexts(elements).stream()
                        .allMatch(text -> text.equalsIgnoreCase(expectedText)),
                "No todos los elementos de la lista contienen el texto esperado"
        );
    }

    protected void assertAllElementsTextContainsIgnoreCase(List<WebElement> elements, String expectedText) {
        Assertions.assertTrue(getTexts(elements).stream()
                        .allMatch(text -> text.toLowerCase().contains(expectedText.toLowerCase())),
                "No todos los elementos de la lista contienen el texto esperado"
        );
    }

    protected void assertTextListSorted(boolean ascending, List<WebElement> elements) {
        List<String> values = elements.stream()
                .map(e -> e.getText().trim().toLowerCase())
                .toList();

        List<String> sorted = new ArrayList<>(values);

        if (ascending) {
            Collections.sort(sorted);
        } else {
            sorted.sort(Collections.reverseOrder());
        }

        Assertions.assertEquals(sorted, values,
                String.format(
                        "La lista no está ordenada alfabéticamente en orden %s.",
                        ascending ? "ascendente" : "descendente"
                )
        );
    }

    protected void assertNumericListSorted(boolean ascending, List<WebElement> elements) {
        List<Double> values = elements.stream()
                .map(WebElement::getText)
                .map(this::extractDigit)
                .map(Double::parseDouble)
                .toList();

        List<Double> sorted = new ArrayList<>(values);
        if (ascending) {
            Collections.sort(sorted);
        } else {
            sorted.sort(Collections.reverseOrder());
        }

        Assertions.assertEquals(sorted, values,
                String.format(
                        "La lista de números no está ordenada en forma %s.",
                        ascending ? "ascendente" : "descendente"
                )
        );
    }

    protected void assertAmountListSorted(boolean ascending, List<WebElement> elements) {
        List<Double> values = elements.stream()
                .map(WebElement::getText)
                .map(this::getAmountValue)
                .toList();

        List<Double> sorted = new ArrayList<>(values);

        if (ascending) {
            Collections.sort(sorted);
        } else {
            sorted.sort(Collections.reverseOrder());
        }

        Assertions.assertEquals(sorted, values,
                String.format(
                        "La lista de montos no está ordenada en forma %s.",
                        ascending ? "ascendente" : "descendente"
                )
        );
    }

    protected void assertRutListSorted(boolean ascending, List<WebElement> elements) {
        List<Long> values = elements.stream()
                .map(WebElement::getText)
                .map(this::getRutNumber)
                .toList();

        List<Long> sorted = new ArrayList<>(values);

        if (ascending) {
            Collections.sort(sorted);
        } else {
            sorted.sort(Collections.reverseOrder());
        }

        Assertions.assertEquals(sorted, values,
                String.format(
                        "La lista de RUT no está ordenada en forma %s.",
                        ascending ? "ascendente" : "descendente"
                )
        );
    }

    protected void assertDateListSorted(boolean ascending, List<WebElement> elements) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                "dd MMM uuuu",
                Locale.forLanguageTag("es-CL")
        );

        List<LocalDate> dates = elements.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .map(text -> LocalDate.parse(text, formatter))
                .toList();

        for (int i = 0; i < dates.size() - 1; i++) {

            LocalDate current = dates.get(i);
            LocalDate next = dates.get(i + 1);

            boolean validOrder = ascending
                    ? !current.isAfter(next)
                    : !current.isBefore(next);

            Assertions.assertTrue(
                    validOrder,
                    String.format(
                            "La lista de fechas no está ordenada en forma %s. '%s' y '%s'",
                            ascending ? "ascendente" : "descendente",
                            current,
                            next
                    )
            );
        }
    }

    protected void assertDateListSortedWithPattern(boolean ascending, List<WebElement> elements, String pattern) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(pattern);

        List<LocalDate> dates = elements.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .map(text -> LocalDate.parse(text, formatter))
                .toList();

        for (int i = 0; i < dates.size() - 1; i++) {

            LocalDate current = dates.get(i);
            LocalDate next = dates.get(i + 1);

            boolean validOrder = ascending
                    ? !current.isAfter(next)
                    : !current.isBefore(next);

            Assertions.assertTrue(
                    validOrder,
                    String.format(
                            "La lista de fechas no está ordenada en forma %s. '%s' y '%s'",
                            ascending ? "ascendente" : "descendente",
                            current,
                            next
                    )
            );
        }
    }

    protected void assertDatesAfter(List<WebElement> elements, LocalDate minDate, String pattern) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(pattern);

        List<LocalDate> dates = elements.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .map(text -> LocalDate.parse(text, formatter))
                .toList();

        Assertions.assertTrue(
                dates.stream().allMatch(date -> !date.isBefore(minDate)),
                "Se encontraron fechas anteriores a " + minDate
        );
    }

    protected void assertDatesBetween(List<WebElement> elements, String fromDate, String toDate, String pattern) {
        DateTimeFormatter inputFormatter = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendPattern("d MMM uuuu")
                .toFormatter(Locale.forLanguageTag("es-CL"));

        LocalDate from = LocalDate.parse(fromDate, inputFormatter);
        LocalDate to = LocalDate.parse(toDate, inputFormatter);

        DateTimeFormatter elementFormatter =
                DateTimeFormatter.ofPattern(pattern);

        List<LocalDate> dates = elements.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .map(text -> LocalDate.parse(text, elementFormatter))
                .toList();

        Assertions.assertTrue(
                dates.stream().allMatch(date ->
                        !date.isBefore(from)
                                && !date.isAfter(to)
                ),
                "Se encontraron fechas fuera del rango "
                        + fromDate + " - " + toDate
        );
    }

    protected void assertAbbreviatedMonthDateListSorted(boolean ascending, List<WebElement> elements) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                "dd MMM uuuu",
                Locale.forLanguageTag("es-CL")
        );

        List<LocalDate> values = elements.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .map(date -> LocalDate.parse(date, formatter))
                .toList();

        List<LocalDate> sorted = new ArrayList<>(values);
        if (ascending) {
            Collections.sort(sorted);
        } else {
            sorted.sort(Collections.reverseOrder());
        }

        Assertions.assertEquals(sorted, values,
                String.format(
                        "La lista de fechas no está ordenada en forma %s.",
                        ascending ? "ascendente" : "descendente"
                )
        );

        logInfo("Validación de fechas en orden exitosa: " + values);
    }

    protected void assertElementCssValueContains(WebElement element, String cssProperty, String expectedValue) {
        String actualValue = element.getCssValue(cssProperty);
        Assertions.assertTrue(actualValue.contains(expectedValue),
                String.format(
                        "Se esperaba que la propiedad CSS '%s' contuviera '%s', pero fue '%s'",
                        cssProperty, expectedValue, actualValue
                )
        );
    }

    protected void assertElementAttributeContains(WebElement element, String attribute, String expectedValue) {
        Assertions.assertTrue(
                element.getAttribute(attribute).contains(expectedValue),
                String.format("Atributo '%s' no contiene '%s'", attribute, expectedValue)
        );
    }

    protected void assertInputValue(WebElement element, String expectedValue) {
        String actualValue = element.getDomProperty("value");
        assertEquals(expectedValue.trim(), actualValue == null ? null : actualValue.trim(),
                String.format(
                        "El valor del input no coincide. Esperado: '%s', actual: '%s'",
                        expectedValue,
                        actualValue
                )
        );
    }
    protected void assertCheckboxSelected(WebElement checkbox) {
        Assertions.assertTrue(checkbox.isSelected(), "El checkbox no se encuentra seleccionado");
    }

    protected void assertCheckboxNotSelected(WebElement checkbox) {
        Assertions.assertFalse(checkbox.isSelected(), "El checkbox se encuentra seleccionado");
    }

    protected void assertCurrentUrlContainsBlob() {
        boolean blobFound = wait.until(driver ->
                driver.getCurrentUrl() != null
                        && driver.getCurrentUrl().contains("blob:")
        );
        Assertions.assertTrue(
                blobFound,
                "La URL actual no corresponde a un recurso Blob. URL: "
                        + driver.getCurrentUrl()
        );
        logInfo("Se valida URL actual con recurso Blob: " + driver.getCurrentUrl());
    }

    protected void assertTooltipText(WebElement tooltipIcon, WebElement tooltipText, String expectedText) {
        new Actions(driver).moveToElement(tooltipIcon).perform();
        wait.until(ExpectedConditions.visibilityOf(tooltipText));

        String actualText = tooltipText.getText()
                .replace("\n", " ")
                .trim();

        assertTextEquals(
                expectedText,
                actualText
        );
    }

    protected void assertElementsDisplayedVertically(List<WebElement> elements, String errorMessage) {
        Assertions.assertFalse(
                elements.isEmpty(),
                "La lista de elementos está vacía."
        );

        for (int i = 0; i < elements.size() - 1; i++) {

            int currentY = elements.get(i).getLocation().getY();
            int nextY = elements.get(i + 1).getLocation().getY();

            Assertions.assertTrue(
                    nextY > currentY,
                    errorMessage
            );
        }
    }

    protected void assertTextLengthEqualsCounter(String text, String counterText) {
        Assertions.assertNotNull(text,
                "El atributo value es nulo.");
        Assertions.assertEquals(
                text.length(),
                Integer.parseInt(counterText.split("/")[0]));
    }

    protected void assertListAmountsByCurrency(List<WebElement> elementos, String moneda) {
        assertListNotEmpty(elementos);
        boolean esDolar = moneda.equalsIgnoreCase("Dólares");
        boolean validacionOk = elementos.stream()
                .map(WebElement::getText)
                .allMatch(texto -> esDolar
                        ? texto.contains("US$")
                        : texto.contains("$") && !texto.contains("US$"));
        assertTrue(
                validacionOk,
                "Se encontraron montos que no corresponden a " + moneda
        );
    }

    protected void assertInactivityPopupDisplayed(WebElement popup, int minutes) {
        boolean displayed = new WebDriverWait(
                driver,
                Duration.ofMinutes(minutes)
        ).until(driver -> popup.isDisplayed());

        Assertions.assertTrue(
                displayed,
                "No se visualizó el popup de inactividad."
        );
    }

    protected void assertListContainedInAnother(List<String> expectedValues, List<String> actualValues) {
        List<String> missingValues = expectedValues.stream()
                .filter(value -> !actualValues.contains(value))
                .toList();
        Assertions.assertTrue(
                missingValues.isEmpty(),
                String.format(
                        "Se esperaban %s elementos y %s no fueron encontrados: %s",
                        expectedValues.size(),
                        missingValues.size(),
                        missingValues
                )
        );
    }

    protected void assertContainsAnyState(List<WebElement> elements, String... states) {
        List<String> texts = getTexts(elements);
        long count = texts.stream()
                .map(String::toLowerCase)
                .filter(text ->
                        Arrays.stream(states)
                                .anyMatch(state ->
                                        text.contains(state.toLowerCase())))
                .count();

        Assertions.assertTrue(
                count > 0,
                "No se encontraron registros con ninguno de los estados: "
                        + Arrays.toString(states)
        );

        logInfo(String.format(
                "Se encontraron %s registros con alguno de los estados %s",
                count,
                Arrays.toString(states)
        ));
    }


    // =========================================
    // VISUAL EVIDENCE
    // =========================================

    protected void captureElementEvidence(WebElement elemento) {
        js.executeScript("arguments[0].setAttribute('style', arguments[1]);", elemento, "border: 5px solid LimeGreen;");
        js.executeScript("arguments[0].setAttribute('style', arguments[1]);", elemento, "border: '';");
    }

    protected void frameElement(WebElement elemento) {
        js.executeScript("arguments[0].style.outline='3px solid limegreen';", elemento);
        js.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].focus();", elemento);
    }

    protected void unmarkelement(WebElement elemento) {
        js.executeScript("arguments[0].style.outline='';", elemento);
        js.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].focus();", elemento);
    }

    // =========================================
    // UPLOADS / FILES
    // =========================================

    protected void uploadFile(WebElement inputFile, String filePath) {
        File file = new File(filePath);
        assertTrue(file.exists(), "El archivo no existe en la ruta: " + file.getAbsolutePath());
        write(inputFile, file.getAbsolutePath());
    }

    protected void uploadResourceDocument(WebElement inputFile, String fileName) {
        String filePath = System.getProperty("user.dir")
                + "/src/test/resources/documentos/"
                + fileName;
        File file = new File(filePath);
        assertTrue(file.exists(), "El archivo no existe en la ruta: " + filePath);
        inputFile.sendKeys(filePath);

        logInfo("Archivo cargado correctamente: " + filePath);
    }

    // =========================================
    // DOWNLOADS / FILES
    // =========================================

    protected File getDownloadsFolder() {
        return new File(
                System.getProperty("user.home")
                        + File.separator
                        + "Downloads"
        );
    }

    protected File getDocumentsFolder() {
        return new File(
                System.getProperty("user.dir")
                        + "/src/test/resources/documentos"
        );
    }

    public static void deleteFile(String rutaArchivo) {
        try {
            Files.delete(Path.of(rutaArchivo));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Path waitDownloadCompleteByName(Path downloadsDir, String fileName, Duration timeout) {
        Path finalFile = downloadsDir.resolve(fileName);

        FluentWait<Path> downloadWait = new FluentWait<>(downloadsDir)
                .withTimeout(timeout)
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(NoSuchFileException.class)
                .ignoring(AccessDeniedException.class)
                .ignoring(SecurityException.class);

        try {
            return downloadWait.until((Function<Path, Path>) dir -> {
                Path crdownload = Paths.get(finalFile + ".crdownload");
                Path part = Paths.get(finalFile + ".part");

                if (Files.exists(finalFile) && !Files.exists(crdownload) && !Files.exists(part)) {
                    try {
                        if (Files.size(finalFile) > 0) return finalFile;
                    } catch (Exception ignored) {
                    }
                }

                return null;
            });

        } catch (TimeoutException e) {
            throw new IllegalStateException(
                    "No se encontró el archivo '" + fileName + "' en la ruta: "
                            + downloadsDir.toAbsolutePath(),
                    e
            );
        }
    }

    public static String getLastDownloadedPdf(int timeoutSegundos) {
        File carpetaDescargas = new File(System.getProperty("user.home"), "Downloads");
        long tiempoMaximo = System.currentTimeMillis() + (timeoutSegundos * 1000L);

        while (System.currentTimeMillis() < tiempoMaximo) {
            File[] archivosPdf = carpetaDescargas.listFiles((directorio, nombre) ->
                    nombre.toLowerCase().endsWith(".pdf"));

            File[] temporales = carpetaDescargas.listFiles((directorio, nombre) ->
                    nombre.toLowerCase().endsWith(".crdownload"));

            boolean hayPdf = archivosPdf != null && archivosPdf.length > 0;
            boolean hayDescargaEnCurso = temporales != null && temporales.length > 0;

            if (hayPdf && !hayDescargaEnCurso) {
                return Arrays.stream(archivosPdf)
                        .filter(File::isFile)
                        .max(Comparator.comparingLong(File::lastModified))
                        .orElseThrow(() -> new IllegalArgumentException("No fue posible obtener el último PDF descargado"))
                        .getAbsolutePath();
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("La espera de descarga fue interrumpida", e);
            }
        }

        throw new IllegalArgumentException("No se encontró un PDF descargado dentro del tiempo esperado");
    }

    protected File getLatestCsvFile() {
        File downloadFolder = getDownloadsFolder();

        File[] csvFiles = downloadFolder.listFiles(
                (dir, name) -> name.toLowerCase().endsWith(".csv")
        );

        Assertions.assertNotNull(
                csvFiles,
                "No fue posible acceder a la carpeta de descargas"
        );

        return Arrays.stream(csvFiles)
                .max(Comparator.comparingLong(File::lastModified))
                .orElseThrow(() -> new AssertionError(
                        "No se encontraron archivos CSV"
                ));
    }

    public static boolean validateFileDownload(String name) {
        String path = System.getProperty("user.dir")
                + File.separator + "target"
                + File.separator + "descargas";

        File file = Paths.get(path, name).toFile();

        if (!file.exists()) {
            file = Paths.get(path, file.getName() + ".crdownload").toFile();
        }

        return file.exists();
    }

    protected void assertFileDownloadContains(String partialFileName) {
        File downloadFolder = getDownloadsFolder();
        long twoMinutesAgo = System.currentTimeMillis()
                - Duration.ofMinutes(2).toMillis();

        wait.until(driver -> downloadFolder.exists());

        File foundFile = null;

        try {
            foundFile = wait.until(driver -> {
                File[] files = downloadFolder.listFiles();

                if (files == null) {
                    return null;
                }

                return Arrays.stream(files)
                        .filter(File::isFile)
                        .filter(file -> !file.getName().endsWith(".crdownload"))
                        .filter(file -> file.lastModified() >= twoMinutesAgo)
                        .filter(file -> file.getName()
                                .toLowerCase()
                                .contains(partialFileName.toLowerCase()))
                        .findFirst()
                        .orElse(null);
            });

        } catch (TimeoutException e) {

            File[] files = downloadFolder.listFiles();

            logError("Archivos encontrados en carpeta Descargas:");

            if (files != null) {
                Arrays.stream(files)
                        .filter(File::isFile)
                        .forEach(file ->
                                logError(file.getAbsolutePath()));
            }

            throw e;
        }

        logInfo("Archivo encontrado: "
                + foundFile.getAbsolutePath());
    }

    protected void assertRecentFileDownloaded(String textInFileName, String extension) {
        File downloadFolder = getDownloadsFolder();

        long limitTime = System.currentTimeMillis()
                - Duration.ofMinutes(2).toMillis();

        File[] files = downloadFolder.listFiles();

        Assertions.assertNotNull(
                files,
                "No fue posible acceder a la carpeta de descargas."
        );

        Optional<File> fileFound = Arrays.stream(files)
                .filter(File::isFile)
                .filter(file -> file.lastModified() >= limitTime)
                .filter(file -> file.getName()
                        .contains(textInFileName))
                .filter(file -> file.getName()
                        .toLowerCase()
                        .endsWith(extension.toLowerCase()))
                .findFirst();

        Assertions.assertTrue(
                fileFound.isPresent(),
                String.format(
                        "No se encontró un archivo '%s' que contenga '%s' en los últimos %s minutos.",
                        extension,
                        textInFileName,
                        2
                )
        );

        logInfo("Archivo encontrado: "
                + fileFound.get().getAbsolutePath());
    }

    protected File getDownloadedFile(String partialName) {
        String downloadPath = System.getProperty("user.dir")
                + File.separator
                + "target"
                + File.separator
                + "descargas";
        waitForNewDownloadedFile(Path.of(downloadPath), Duration.ofSeconds(30));
        return findLatestFile(downloadPath, partialName);
    }

    protected Path waitForNewDownloadedFile(
            Path downloadsDir,
            Duration timeout) {
        try {
            Set<String> initialFiles = getFileNames(downloadsDir);
            FluentWait<Path> wait = new FluentWait<>(downloadsDir)
                    .withTimeout(timeout)
                    .pollingEvery(Duration.ofMillis(300))
                    .ignoring(Exception.class);
            return wait.until(dir -> {
                try (Stream<Path> files = Files.list(dir)) {
                    return files
                            .filter(file -> !initialFiles.contains(
                                    file.getFileName().toString()))
                            .filter(this::isCompletedDownload)
                            .filter(this::hasContent)
                            .filter(this::isStableFile)
                            .max(Comparator.comparingLong(
                                    file -> file.toFile().lastModified()))
                            .orElse(null);

                } catch (Exception e) {
                    return null;
                }
            });

        } catch (TimeoutException e) {
            log.info("No new downloaded file detected.");
            return null;
        } catch (Exception e) {
            throw new AssertionError(
                    "Error while waiting for downloaded file",
                    e
            );
        }
    }

    protected Set<String> getFileNames(Path directory) throws IOException {
        try (Stream<Path> stream = Files.list(directory)) {
            return stream
                    .map(path -> path.getFileName().toString())
                    .collect(Collectors.toSet());
        }
    }

    protected boolean isStableFile(Path file) {
        try {
            long initialSize = Files.size(file);
            Thread.sleep(400);
            return initialSize == Files.size(file);
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isCompletedDownload(Path file) {
        String name = file.toString();
        return !name.endsWith(".crdownload")
                && !name.endsWith(".part");
    }

    protected boolean hasContent(Path file) {
        try {
            return Files.size(file) > 0;
        } catch (Exception e) {
            return false;
        }
    }

    protected File findLatestFile(String folderPath, String partialName) {
        File folder = new File(folderPath);

        File[] files = folder.listFiles(
                (dir, name) -> name.contains(partialName)
        );

        assertFalse(
                files == null || files.length == 0,
                "No se encontró archivo: " + partialName
        );

        return Arrays.stream(files)
                .max(Comparator.comparingLong(File::lastModified))
                .orElseThrow();
    }

    protected boolean existsTextInExcelColumn(
            File file,
            String expectedText,
            int columnIndex) {
        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = WorkbookFactory.create(fis)) {
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                for (Row row : sheet) {
                    Cell cell = row.getCell(columnIndex);
                    if (cell == null) {
                        continue;
                    }
                    String value = getCellValueAsString(cell);
                    if (value != null &&
                            expectedText.trim().contains(value)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            throw new AssertionError(
                    "Error buscando texto en Excel",
                    e
            );
        }
    }

    protected String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return null;
        }
        if (cell.getCellType() == CellType.NUMERIC) {
            BigDecimal bd = BigDecimal.valueOf(cell.getNumericCellValue());
            return bd.toPlainString();
        }
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }


    protected void assertDownloadedFile(File file, String expectedName, String expectedFormat) {
        assertTrue(
                file.getName().contains(expectedName),
                "El archivo no tiene el nombre esperado: " + expectedName
        );
        assertTrue(
                file.getName().contains(expectedFormat),
                "El archivo no tiene el formato esperado: " + expectedFormat
        );
    }


    protected void assertCsvContainsText(String expectedText) {
        File csv = getLatestCsvFile();
        try (BufferedReader reader = new BufferedReader(new FileReader(csv))) {

            boolean found = reader.lines()
                    .anyMatch(line -> line.contains(expectedText));

            Assertions.assertTrue(found,
                    "No se encontró el texto '" + expectedText
                            + "' en el archivo: "
                            + csv.getName()
            );

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    protected void assertCsvNotContainsText(String unexpectedText) {
        File csv = getLatestCsvFile();
        try (BufferedReader reader = new BufferedReader(new FileReader(csv))) {

            boolean found = reader.lines()
                    .anyMatch(line -> line.contains(unexpectedText));

            Assertions.assertFalse(
                    found,
                    "Se encontró '" + unexpectedText + "' en el archivo CSV"
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    protected void assertListTextsExistInCsv(List<String> texts, String fileName) {
        File csv = new File(getDocumentsFolder(), fileName);
        Assertions.assertTrue(csv.exists(), "No se encontró el archivo CSV: " + fileName);

        try (BufferedReader reader = new BufferedReader(new FileReader(csv))) {
            String csvContent = reader.lines()
                    .collect(Collectors.joining(" "));
            for (String text : texts) {
                Assertions.assertTrue(
                        csvContent.contains(text),
                        "No se encontró el valor '"
                                + text
                                + "' en el archivo CSV."
                );
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void assertListContainsWithPages(List<WebElement> list, int pages, WebElement button, String text) {
        for (int i = 0; i < pages - 1; i++) {
            waitElementDisplayed(button);
            click(button);
            for (WebElement element : list) {
                scrollMoveToElement(element);
                assertTrue(element.getText().toLowerCase().contains(text.toLowerCase()), "Uno de los resultados no contiene el esperado: " + text.toLowerCase());
            }
        }
    }

    protected void assertTextsExistInCsv(String fileName, String... texts) {
        File csv = new File(getDocumentsFolder(), fileName);
        Assertions.assertTrue(
                csv.exists(),
                "No se encontró el archivo CSV: " + fileName
        );

        try (BufferedReader reader = new BufferedReader(new FileReader(csv))) {
            String csvContent = reader.lines()
                    .collect(Collectors.joining(" "));
            for (String text : texts) {
                Assertions.assertTrue(
                        csvContent.contains(text),
                        "No se encontró el valor '"
                                + text
                                + "' en el archivo CSV."
                );
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    protected int countFilesByExtension(String extension) {
        File downloadFolder = getDownloadsFolder();

        if (!downloadFolder.exists()) {
            logInfo("No se encontró la carpeta de descargas.");
            return 0;
        }

        File[] files = downloadFolder.listFiles();

        if (files == null) {
            return 0;
        }

        long fiveMinutesAgo =
                System.currentTimeMillis() - Duration.ofMinutes(5).toMillis();

        return (int) Arrays.stream(files)
                .filter(File::isFile)
                .filter(file ->
                        file.getName()
                                .toLowerCase()
                                .endsWith(extension.toLowerCase()))
                .filter(file -> file.lastModified() >= fiveMinutesAgo)
                .count();
    }

    // =========================================
    // FORMATTERS / NORMALIZERS
    // =========================================

    public static String formatCurrency(String amount, String currency) {
        long amountValue = Long.parseLong(amount);

        return switch (currency.toLowerCase()) {
            case "clp" -> NumberFormat.getInstance(new Locale("es", "CL"))
                    .format(amountValue);

            case "usd" -> NumberFormat.getCurrencyInstance(Locale.US)
                    .format(amountValue)
                    .replace(",", ".");

            default -> amount;
        };
    }

    protected boolean matchesNumberFormat(String value) {
        return value.matches(FORMATO_NUMERO);
    }

    protected boolean matchesDecimalNumberFormat(String value) {
        return value.matches(FORMATO_NUMERO_DECIMALES);
    }

    protected boolean matchesAmountFormat(String value) {
        return MONTO_PATTERN.matcher(value).matches();
    }

    protected boolean matchesDateFormat(String value) {
        return FECHA_PATTERN.matcher(value).matches();
    }

    public boolean isDateFormatted(String date, String format) {
        try{
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(format, new Locale("es", "CL"));
            LocalDate.parse(date, formatter);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public static String normalizeDate(String frontDate) {
        if (isNullOrEmpty(frontDate)) {
            return "";
        }

        try {
            DateTimeFormatter inputFormatter =
                    DateTimeFormatter.ofPattern("d MMM uuuu", new Locale("es"));

            LocalDate date = LocalDate.parse(
                    cleanSpaces(frontDate).toLowerCase(),
                    inputFormatter
            );

            return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        } catch (DateTimeParseException e) {
            return "";
        }
    }

    public static String normalizeFolio(String folio) {
        if (isNullOrEmpty(folio)) {
            return "";
        }
        String normalized = cleanSpaces(folio).replaceFirst("^0+", "");

        return normalized.isBlank() ? "0" : normalized;
    }

    public static String normalizeAmount(String montoFront) {
        if (isNullOrEmpty(montoFront)) return "";
        return cleanSpaces(montoFront).replace("$", "");
    }

    protected String normalizeAccountNumber(String accountNumber) {
        return accountNumber == null
                ? ""
                : accountNumber.replace("-", "")
                .trim();
    }

    public String normalizeText(String texto) {
        if (isNullOrEmpty(texto)) return "";

        String textoSinTildes = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")
                .replace('º', 'o')
                .replace('°', 'o');
        return cleanSpaces(textoSinTildes).toLowerCase();
    }

    protected String normalizeCurrencyAmount(String amount) {
        if (isNullOrEmpty(amount)) {
            return "";
        }
        return cleanSpaces(amount)
                .replaceAll("CLP|USD|EUR", "")
                .replace(".", "")
                .replace(",", ".")
                .trim();
    }

    public static String fixEncoding(String textoEncoding) {
        byte[] bytes = textoEncoding.getBytes(StandardCharsets.UTF_8);
        return new String(bytes, StandardCharsets.ISO_8859_1);
    }

    public static String findTextInListAndGet(List<String> lines, String keyword) {
        String k = keyword.toLowerCase(Locale.ROOT);

        return lines.stream()
                .filter(s -> s != null && s.toLowerCase(Locale.ROOT).contains(k))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No encontrado: " + keyword));
    }

    public static boolean estanFechasEnOrdenDescendente(List<String> fechasStr) {
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendPattern("d MMM yyyy")
                .toFormatter(new Locale("es", "MX"));

        List<LocalDate> fechas = new ArrayList<>();

        for (String fechaStr : fechasStr) {
            fechas.add(LocalDate.parse(fechaStr, formatter));
        }

        for (int i = 0; i < fechas.size() - 1; i++) {
            if (fechas.get(i).isBefore(fechas.get(i + 1))) {
                return false;
            }
        }

        return true;
    }

    public static String getCurrentDateFormatted(String pattern) {
        return LocalDate.now().format(DateTimeFormatter.ofPattern(pattern));
    }

    protected String getCurrentDay() {
        return String.valueOf(LocalDate.now().getDayOfMonth());
    }

    private static boolean isNullOrEmpty(String valor) {
        return valor == null || valor.isBlank();
    }

    protected static String cleanSpaces(String valor) {
        return valor.strip().replaceAll("\\s+", " ");
    }

    protected String cleanDateText(String texto) {
        return texto.toLowerCase()
                .replace(".", "")
                .replaceAll("\s+", " ")
                .trim();
    }

    private static String normalizarDia(String dia) {
        return dia.length() == 1 ? "0" + dia : dia;
    }

    protected String extractDigit(String value) {
        return value == null ? "" : value.replaceAll("\\D", "");
    }

    protected List<String> extractDigits(List<String> values) {
        return values.stream()
                .map(this::extractDigit)
                .toList();
    }

    public static String valorColumna(Map<String, Object> fila, String columnaEsperada) {
        for (Map.Entry<String, Object> entry : fila.entrySet()) {
            if (entry.getKey() != null && entry.getKey().equalsIgnoreCase(columnaEsperada)) {
                return entry.getValue() == null ? "" : String.valueOf(entry.getValue()).trim();
            }
        }
        return "";
    }


    // =========================================
    // NUMBERS / BUSINESS UTILS
    // =========================================

    protected double obtenerPorcentaje(String precio, double porcentaje) {
        double numero = Double.parseDouble(precio.replace(",", "."));
        return numero * porcentaje / 100;
    }

    protected String restarPorcentaje(String precio, double porcentaje) {
        double numero = Double.parseDouble(precio.replace(",", "."));
        double resultado = numero - obtenerPorcentaje(precio, porcentaje);
        return String.format("%.2f", resultado).replace(".", ",");
    }

    protected String sumarPorcentaje(String precio, double porcentaje) {
        double numero = Double.parseDouble(precio.replace(".", "").replace(",", "."));
        double resultado = numero + obtenerPorcentaje(precio, porcentaje);
        return String.format("%.2f", resultado).replace(".", ",");
    }

    protected String redondearNumero(String numeroString) {
        double valor = Double.parseDouble(numeroString.replace(",", "."));
        return String.valueOf((int) Math.round(valor));
    }

    // =========================================
    // RANDOM / DATEPICKER
    // =========================================

    protected void sendRandomText(WebElement input, int cantidadCaracteres) {
        input.clear();
        input.sendKeys(generateRandomText(cantidadCaracteres));
    }

    private String generateRandomText(int length) {
        Random random = new Random();
        StringBuilder texto = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            texto.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }

        return texto.toString();
    }

    protected void selectFirstAvailableBusinessDay() {
        js.executeScript(
                "var dias = document.querySelectorAll(" +
                        "'td.mat-calendar-body-cell:not(.mat-calendar-body-disabled) div.mat-calendar-body-cell-content');" +
                        "if (!dias.length) { throw 'No se encontraron días hábiles disponibles'; }" +
                        "var el = dias[0];" +
                        "el.dispatchEvent(new MouseEvent('mousedown', { bubbles: true }));" +
                        "el.dispatchEvent(new MouseEvent('mouseup', { bubbles: true }));" +
                        "el.dispatchEvent(new MouseEvent('click', { bubbles: true }));"
        );
    }

    protected void selectFirstAvailableDateAfter(int diasASumar, WebElement btnMesSiguiente, String xpathDinamicoDia) {
        LocalDate fechaObjetivo = LocalDate.now().plusDays(diasASumar);
        Month mesVisible = LocalDate.now().getMonth();

        while (true) {
            if (fechaObjetivo.getMonth() != mesVisible) {
                clickJs(btnMesSiguiente);
                mesVisible = fechaObjetivo.getMonth();
            }

            int diaObjetivo = fechaObjetivo.getDayOfMonth();
            String xpathDiaDisponible = String.format(xpathDinamicoDia, diaObjetivo);

            List<WebElement> diasDisponibles = driver.findElements(By.xpath(xpathDiaDisponible));

            if (!diasDisponibles.isEmpty()) {
                clickJs(diasDisponibles.getFirst());
                break;
            }

            fechaObjetivo = fechaObjetivo.plusDays(1);
        }
    }

    // =========================================
    // DEBUG / PRINT
    // =========================================

    protected void logInfo(String mensaje) {
        log.info(mensaje);
    }

    protected void logWarn(String mensaje) {
        log.warn(mensaje);
    }

    protected void logError(String mensaje) {
        log.error(mensaje);
    }

    protected void printSuccess(String mensaje) {
        logInfo(GREEN + "[PASS] " + RESET + mensaje);
    }

    protected void printBD(String mensaje) {
        logInfo(PURPLE + "[DB] " + RESET + mensaje);
    }

    protected void printQueryResults(String queryName, List<Map<String, Object>> resultados) {
        logInfo(PURPLE + "[DB] " + RESET + "Query ejecutada: \n" + CYAN + queryName);
        printBD(String.valueOf(resultados.size()));
        if (resultados.isEmpty()) {
            printBD("Base de datos sin resultados");
        }
    }

    protected void printError(String mensaje) {
        logInfo(RED + "[ERROR] " + RESET + mensaje);
    }

    // =========================================
    // LEGACY WAIT
    // =========================================

    protected void espera(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // =========================================
    // BFF / NETWORK
    // =========================================

    protected void enableBffParams(String url, Map<String, String> params) {
        interceptor.init(DriverManager.getDriver());
        interceptor.bffparams(url, params);
    }

    protected void injectTeam(String team) {
        interceptor.init(driver);
        interceptor.injectTeamHeader(team);
    }

    protected void setDeviceSize(int width, int height) {
        interceptor.init(driver);
        interceptor.setDeviceMetrics(width, height);
    }

    // =========================================
    // SPECIFIC METHODS
    // =========================================


    protected String formatAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.length() < 8) {
            throw new IllegalArgumentException(
                    "Número de cuenta inválido: " + accountNumber
            );
        }

        String value = accountNumber.substring(
                accountNumber.length() - 8
        );

        return "Nº "
                + value.substring(0, 2)
                + "-"
                + value.substring(2, 7)
                + "-"
                + value.substring(7);
    }

    protected boolean isNumericListSortedDescending(List<WebElement> elements) {
        List<Integer> values = elements.stream()
                .map(e -> Integer.parseInt(e.getText().trim()))
                .toList();

        return values.equals(
                values.stream()
                        .sorted(Comparator.<Integer>reverseOrder())
                        .collect(Collectors.toList())
        );
    }

    protected static final DateTimeFormatter FORMATTER_FECHAS = new DateTimeFormatterBuilder()
            .parseCaseInsensitive()
            .appendPattern("[d MMMM yyyy][d MMM yyyy][d MMMM yy][d MMM yy]")
            .toFormatter(new Locale("es", "CL"));

    protected List<LocalDate> getNormalizedDates(List<WebElement> elements) {
        Assertions.assertFalse(elements.isEmpty(), "No se visualizan fechas en la tabla de movimientos");

        return elements.stream()
                .map(element -> element.getText().trim()
                        .replace(".", "")
                        .replace(" de ", " ")
                        .replaceAll("\\s+", " "))
                .map(texto -> LocalDate.parse(texto, FORMATTER_FECHAS))
                .collect(Collectors.toList());
    }

    protected void validateDateOrderInElementList(boolean ascendente, List<WebElement> elements, String mensajeError) {
        List<LocalDate> fechas = getNormalizedDates(elements);
        for (int i = 1; i < fechas.size(); i++) {
            LocalDate anterior = fechas.get(i - 1);
            LocalDate actual = fechas.get(i);

            boolean ordenCorrecto = ascendente ? !actual.isBefore(anterior) : !actual.isAfter(anterior);
            if (!ordenCorrecto) {
                Assertions.fail(mensajeError + " Se encontró '" + actual + "' después de '" + anterior + "'.");
            }
        }
    }

    protected void validateEventJS(String event) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Object evento = js.executeScript(
                "return dataLayer.find(obj => obj.event === arguments[0]);", event);
        Assertions.assertNotNull(evento,
                "ERROR TÉCNICO: El evento '" + event + "' no se encontró en el dataLayer de la consola.");
    }


    protected String getSafeText(WebElement element) {
        return element == null
                ? ""
                : element.getText().trim();
    }

    protected String getFieldValue(WebElement card, String... labels) {
        return getSafeText(findFieldElement(card, labels));
    }

    protected Long getRutNumber(String rut) {
        String normalizedRut = normalizeRut(rut);

        return Long.parseLong(
                normalizedRut.substring(0, normalizedRut.length() - 1)
        );
    }

    protected Double getAmountValue(String amount) {
        String normalized = amount.trim();
        if (normalized.startsWith("US$")) {
            return Double.parseDouble(
                    normalized
                            .replace("US$", "")
                            .replace(".", "")
                            .replace(",", ".")
            );
        }
        return Double.parseDouble(
                normalized.replaceAll("[^0-9-]", "")
        );
    }

    protected WebElement findFieldElement(WebElement card, String... labels) {
        for (String label : labels) {
            List<WebElement> elements = card.findElements(By.xpath(String.format(
                    "//p[contains(text(),'%s')]//span[contains(@class,'value')]",
                    label
            )));

            if (!elements.isEmpty()) {
                return elements.getFirst();
            }
        }

        return null;
    }

    protected WebElement findOptionalElement(WebElement parent, String xpath) {
        List<WebElement> elements = parent.findElements(By.xpath(xpath));
        return elements.isEmpty() ? null : elements.getFirst();
    }


    protected String addToValue(String value, int increment) {
        return String.valueOf(Integer.parseInt(extractDigit(value)) + increment);
    }


    protected void validateBannerNavigations(List<WebElement> banners) {
        Assertions.assertFalse(banners.isEmpty(), "No se encontraron banners para validar");

        for (int index = 0; index < banners.size(); index++) {
            validateBannerNavigation(banners.get(index), index + 1);
        }
    }

    private void validateBannerNavigation(WebElement banner, int bannerNumber) {
        String originalWindow = driver.getWindowHandle();
        String originalUrl = driver.getCurrentUrl();
        Set<String> windowsBeforeClick = driver.getWindowHandles();

        WebElement link = wait.until(
                ExpectedConditions.elementToBeClickable(
                        banner.findElement(By.cssSelector("a.evg-banner-item"))
                )
        );

        String expectedUrl = link.getAttribute("href");
        assertNotNull(expectedUrl,
                "El banner " + bannerNumber + " no contiene un atributo href"
        );

        Assertions.assertFalse(expectedUrl.isBlank(),
                "El href del banner " + bannerNumber + " está vacío"
        );

        link.click();
        wait.until(currentDriver ->
                currentDriver.getWindowHandles().size() > windowsBeforeClick.size()
                        || !currentDriver.getCurrentUrl().equals(originalUrl)
        );

        Optional<String> newWindow = driver.getWindowHandles()
                .stream()
                .filter(window -> !windowsBeforeClick.contains(window))
                .findFirst();

        if (newWindow.isPresent()) {
            validateNewWindowNavigation(
                    newWindow.get(),
                    originalWindow,
                    expectedUrl,
                    bannerNumber
            );
            return;
        }

        validateCurrentWindowNavigation(
                originalUrl,
                expectedUrl,
                bannerNumber
        );
    }

    private void validateNewWindowNavigation(String newWindow, String originalWindow, String expectedUrl, int bannerNumber) {
        try {
            driver.switchTo().window(newWindow);
            wait.until(currentDriver -> !currentDriver.getCurrentUrl().equals("about:blank"));
            String actualUrl = driver.getCurrentUrl();

            Assertions.assertEquals(normalizeUrl(expectedUrl), normalizeUrl(actualUrl),
                    buildBannerUrlError(bannerNumber, expectedUrl, actualUrl
                    )
            );

        } finally {
            driver.close();
            driver.switchTo().window(originalWindow);
        }
    }

    private void validateCurrentWindowNavigation(String originalUrl, String expectedUrl, int bannerNumber) {
        wait.until(currentDriver -> !currentDriver.getCurrentUrl().equals(originalUrl));
        String actualUrl = driver.getCurrentUrl();
        assertEquals(
                normalizeUrl(expectedUrl),
                normalizeUrl(actualUrl),
                buildBannerUrlError(
                        bannerNumber,
                        expectedUrl,
                        actualUrl
                )
        );
        driver.navigate().back();
        wait.until(ExpectedConditions.urlToBe(originalUrl));
    }

    private String normalizeUrl(String url) {
        try {
            URI uri = URI.create(url);
            String normalizedPath = uri.getPath();

            if (normalizedPath != null
                    && normalizedPath.length() > 1
                    && normalizedPath.endsWith("/")) {
                normalizedPath = normalizedPath.substring(0, normalizedPath.length() - 1);

            }

            return new URI(
                    uri.getScheme(),
                    uri.getAuthority(),
                    normalizedPath,
                    null,
                    null
            ).toString();

        } catch (IllegalArgumentException | URISyntaxException exception) {
            throw new AssertionError("No fue posible normalizar la URL: " + url, exception);
        }
    }

    private String buildBannerUrlError(int bannerNumber, String expectedUrl, String actualUrl) {
        return String.format(
                "Redirección incorrecta en banner %d. Esperada: %s | Actual: %s",
                bannerNumber,
                expectedUrl,
                actualUrl
        );
    }

    protected Map<String, String> getJsAllAttributes(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        @SuppressWarnings("unchecked")
        Map<String, String> attributes = (Map<String, String>) js.executeScript(
                """
                        var items = {};
                        for (var i = 0; i < arguments[0].attributes.length; i++) {
                            var attr = arguments[0].attributes[i];
                            items[attr.name] = attr.value;
                        }
                        return items;
                        """,
                element
        );
        return attributes;
    }

    protected boolean isMasked(WebElement element) {
        String text = element.getText().trim();
        return text.matches("[•*\\s]+");
    }


    protected void revealValue(WebElement valueElement, WebElement toggleButton) {
        String text = valueElement.getText().trim();
        if (text.contains("•") || text.contains("*")) {
            click(toggleButton);
            wait.until(driver -> {
                String updatedText = valueElement.getText().trim();
                return !updatedText.contains("•") && !updatedText.contains("*");
            });
        }
    }

    protected void maskValue(WebElement valueElement, WebElement toggleButton) {
        String text = valueElement.getText().trim();
        if (!text.contains("•")) {
            click(toggleButton);
            wait.until(driver ->
                    valueElement.getText().contains("•")
            );

        }

    }

    protected void validatePendingOperations(List<WebElement> operations, WebElement homeButton, WebElement... pageTitles) {
        int total = operations.size();
        for (WebElement operation : operations) {
            operation.click();
            if (!isAnyElementDisplayed(pageTitles)) {
                throw new AssertionError("No se encontró un título válido.");
            }

            homeButton.click();
        }
    }

    protected void loopThroughCompanies(WebElement selectorEmpresas) {
        espera(Duration.ofSeconds(5));
        waitLoaderDisappear();
        click(selectorEmpresas);
        waitLoaderDisappear();
        List<WebElement> listadoEmpresas = driver.findElements(
                By.xpath("//li[contains(@class,'droplist-li')]")
        );
        int total = listadoEmpresas.size();
        for (int i = 0; i < total; i++) {
            if (i != 0) {
                waitLoaderDisappear();
                espera(Duration.ofSeconds(3));
                click(selectorEmpresas);
                waitLoaderDisappear();
                listadoEmpresas = driver.findElements(
                        By.xpath("//li[contains(@class,'droplist-li')]")
                );
            }
            waitLoaderDisappear();
            espera(Duration.ofSeconds(3));
            click(listadoEmpresas.get(i));
            waitLoaderDisappear();
            // aquí tus validaciones
        }
    }

    protected void loopThroughAccounts(WebElement selectorCuentas) {
        waitLoaderDisappear();
        click(selectorCuentas);

        List<WebElement> cuentas = driver.findElements(
                By.xpath("//li[contains(@class,'droplist-li')]"));

        int total = cuentas.size();

        for (int i = 0; i < total; i++) {
            if (i > 0) {
                waitLoaderDisappear();
                click(selectorCuentas);
                cuentas = driver.findElements(
                        By.xpath("//li[contains(@class,'droplist-li')]")
                );
            }

            click(cuentas.get(i));
            waitLoaderDisappear();
        }
    }

    protected String getTabTitle() {
        String tituloObtenido = "";

        for (int i = 0; i < 5; i++) {
            espera(Duration.ofSeconds(1));
            tituloObtenido = driver.getTitle();
            if (tituloObtenido != null && !tituloObtenido.trim().isEmpty()) {
                break;
            }
        }
        Assertions.assertTrue(
                tituloObtenido != null && !tituloObtenido.trim().isEmpty(),
                "Error: No se pudo obtener el título de la pestaña después de " + 5 + " intentos."
        );

        return tituloObtenido;

    }

    protected String cleanPrefixesAtStart(String texto, String... prefijos) {
        if (texto == null || texto.trim().isEmpty() || prefijos == null || prefijos.length == 0) {
            return texto;
        }
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < prefijos.length; i++) {
            sb.append(Pattern.quote(prefijos[i].trim()));
            if (i < prefijos.length - 1) {
                sb.append("|");
            }
        }
        sb.append(")");
        String regex = "^(" + sb.toString() + "\s*)+";

        return texto.replaceFirst(regex, "").trim();

    }

    protected void validateSavedData() {
        Assertions.assertTrue(
                storedString != null && !storedString.trim().isEmpty(),
                "Error: El valor de 'datoGuardado' está vacío o es nulo. Asegúrate de ejecutar el método que guarda este dato antes de continuar."
        );
    }

    protected void selectDropdownPeriod(WebElement dropdown, String valor, int index) {
        if (!dropdown.getText().contains(valor)) {
            click(dropdown);

            String xpath = "//app-period-selector//ds-dropdown[" + index +
                    "]//ul/li[contains(., '" + valor + "')]";

            click(driver.findElement(By.xpath(xpath)));
        }
    }

    public static void validoTextoPdfDescargado(String txt) {
        //String rutaDescargas = System.getProperty("user.home") + "/Downloads";
        String rutaDescargas = System.getProperty("user.dir") + File.separator + "target" + File.separator + "descargas";
        File pdf = PDFBox.esperarUltimoArchivoPDF(rutaDescargas);

        if (PDFBox.validarTextoPDF(pdf.getAbsolutePath(), txt)) {
            System.out.println("El PDF contiene el texto: " + txt);
        } else {
            System.out.println("El PDF no contiene el texto: " + txt);
        }
        Assertions.assertTrue(PDFBox.validarTextoPDF(pdf.getAbsolutePath(), txt), "El PDF no contiene el texto: " + txt);
    }

    protected void validateMessageOrDownload(WebElement mensajeVacio, WebElement btnDescargar, String textoPdf) {
        boolean sinResultados = false;
        try {
            sinResultados = mensajeVacio.isDisplayed();
        } catch (Exception ignored) {
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        if (sinResultados) {
            waitElementDisplayed(mensajeVacio);
            assertElementDisplayed(mensajeVacio);

        } else {
            waitElementDisplayed(btnDescargar);
            clickJs(btnDescargar);
            validoTextoPdfDescargado(textoPdf);
        }
    }

    protected WebElement getElementFromListByText(
            List<WebElement> elements,
            String text) {

        return elements.stream()
                .filter(element -> getText(element).trim().equals(text))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("No se encontró el elemento con texto: " + text));
    }

    protected void verifyElementsDisplayedOnHover(
            List<WebElement> hoverElements,
            WebElement expectedElement) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (WebElement tooltip : hoverElements) {
            scrollCenterElement(tooltip);

            js.executeScript(
                    "var element = arguments[0];" +
                            "['mouseenter','mouseover','mousemove'].forEach(function(eventType) {" +
                            "  element.dispatchEvent(new MouseEvent(eventType, {" +
                            "    view: window," +
                            "    bubbles: true," +
                            "    cancelable: true" +
                            "  }));" +
                            "});",
                    tooltip);

            waitElementDisplayed(expectedElement);
            assertElementDisplayed(expectedElement);
        }
    }

    protected Map<String, String> getBeneficiaryCardValues(WebElement card) {
        return Map.of(
                "nombre", getSafeText(findOptionalElement(card, ".//span[contains(@class,'suhheading')]")),
                "rut", getFieldValue(card, "RUT"),
                "banco", getFieldValue(card, "Banco"),
                "tipo_cuenta", getFieldValue(card, "Tipo de cuenta"),
                "numero_cuenta", getFieldValue(card, "Numero de cuenta", "Número de cuenta"),
                "email", getFieldValue(card, "Email")
        );
    }

    protected String readSql(String fileName) {
        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("sql/" + fileName)) {

            assert input != null;
            return new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error reading SQL file: " + fileName,
                    e
            );
        }
    }

    public void updateRutAttempts(String accion, String rut) {
        int intento = switch (accion.toLowerCase()) {
            case "desbloqueo" -> 0;
            case "bloqueo" -> 3;
            default -> throw new IllegalArgumentException(
                    "Acción no válida: " + accion
            );
        };
        String query = readSql("updateIntentoRut.sql")
                .formatted(intento, rut);
        int filasActualizadas = DatabaseManager.createClient()
                .executeUpdate(query);
        if (filasActualizadas == 0) {
            throw new IllegalStateException(
                    "No se encontró el RUT para actualizar: " + rut
            );
        }
    }

    protected Map<String, Object> obtenerBeneficiarioBd(List<Map<String, Object>> cuentasAbonoDB, String rut) {
        return cuentasAbonoDB.stream()
                .filter(fila -> (
                        valorColumna(fila, "rut_cta_abono")).equals(rut))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "No se encontró en BD una fila que coincida con el beneficiario UI: "
                                + rut
                ));
    }

    protected void selectCalendarMonth(WebElement dropdownMonth, String date) {
        String month = parseDate(date).getMonth()
                .getDisplayName(TextStyle.FULL, Locale.forLanguageTag("es-CL"));
        month = month.substring(0, 1).toUpperCase() + month.substring(1);
        selectDropdownOption(dropdownMonth, month);
        espera(Duration.ofMillis(500));
    }

    protected void selectCalendarYear(WebElement dropdownYear, String date) {
        String year = String.valueOf(parseDate(date).getYear());
        selectDropdownOption(dropdownYear, year);
        espera(Duration.ofMillis(500));
    }

    protected void clickCalendarDay(String tag, String date) {
        String day = String.valueOf(parseDate(date).getDayOfMonth());
        clickTagNormalizeSpace(tag, day);
    }

    protected LocalDate parseDate(String date) {
        List<DateTimeFormatter> formatters = List.of(
                new DateTimeFormatterBuilder()
                        .parseCaseInsensitive()
                        .appendPattern("d MMM uuuu")
                        .toFormatter(Locale.forLanguageTag("es-CL")),

                DateTimeFormatter.ofPattern("d M uuuu"),
                DateTimeFormatter.ofPattern("d/M/uuuu"),
                DateTimeFormatter.ofPattern("dd/MM/uuuu"),
                DateTimeFormatter.ofPattern("dd-MM-uuuu")
        );

        for (DateTimeFormatter formatter : formatters) {
            try {
                return LocalDate.parse(date.trim(), formatter);
            } catch (DateTimeParseException ignored) {
            }
        }

        throw new IllegalArgumentException(
                "Formato de fecha no soportado: " + date
        );
    }

    protected String formatDate(LocalDate date) {
        return date.format(
                DateTimeFormatter.ofPattern("dd/MM/uuuu")
        );
    }

    protected void selectDropdownOption(WebElement dropdown, String value) {
        click(dropdown);
        clickTagContainsDescendantText("li", value);
    }


    protected void setupPrintListener() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "window._printCalled = false;" +
                        "window.print = function() {" +
                        "   window._printCalled = true;" +
                        "};");
    }

    protected void verifyPrintWasTriggered() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        boolean printTriggered = Boolean.TRUE.equals(
                js.executeScript("return window._printCalled === true;"));

        assertTrue(
                printTriggered,
                "No se ejecutó window.print()");
    }

    protected WebElement getElementPeriodSearch(
            String period) {

        return driver.findElement(By.xpath(
                String.format("//span[contains(normalize-space(),'%s')]/ancestor::div[contains(@class,'ellipsis-container')]", period)));
    }

    protected WebElement getElementAccount(
            String account) {
        return driver.findElement(By.xpath(
                String.format("//li//span[contains(text(),'%s')]//parent::div", account)));
    }

    protected void clickRadioParentByText(String tag, String text){
        try {
            try {
                click(driver.findElement(By.xpath(
                        String.format("//%s[text()='%s']/parent::tr//input[@type='radio']", tag, text))));
            } catch (Exception e) {
                click(driver.findElement(By.xpath(
                        String.format("//%s[text()='%s']/parent::tr//td[1]", tag, text))));
            }
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("[BasePage] No se pudo hacer click en el elemento con texto: " + text, e);
        }
    }

    protected String getSplitValue(String text, String separator, int index) {
        String[] values = text.split(separator);
        return values.length > index ? values[index].trim() : "";
    }

    protected String calculateBusinessDateFromDays(String days, String dateFormat) {
        LocalDate date = LocalDate.now();
        int businessDays = Integer.parseInt(days);

        while (businessDays > 0) {
            date = date.plusDays(1);

            if (date.getDayOfWeek() != DayOfWeek.SATURDAY
                    && date.getDayOfWeek() != DayOfWeek.SUNDAY) {
                businessDays--;
            }
        }

        return date.format(DateTimeFormatter.ofPattern(dateFormat));
    }

}