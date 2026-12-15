package pages;

import drivers.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import utils.WaitUtils;
import java.time.Duration;
import java.util.List;
import java.util.regex.Pattern;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import io.appium.java_client.remote.SupportsContextSwitching;
public class ABS_Flow_Page {

    public ABS_Flow_Page() {

        AppiumDriver driver = DriverManager.getDriver();

        if (driver == null) {
            throw new RuntimeException(
                    "Driver is not initialized before creating ABS_Flow_Page."
            );
        }

        PageFactory.initElements(driver, this);
    }


    // =========================================================
    // SYSTEM ERROR POPUP
    // =========================================================

    private final By systemErrorCloseLocator =
            By.xpath("YOUR_CLOSE_BUTTON_XPATH");


    // =========================================================
    // POLICY SELECTION
    // =========================================================

    @FindBy(css = "nx-icon[name='bars']")
    private WebElement menuBarClick;

    @FindBy(xpath =
            "//div[@class='nx-menu-button nx-menu__item nx-header__link " +
                    "policytab is-expandable nx-menu-button--root nx-menu__item--small']")
    private WebElement policyMenu;

    @FindBy(xpath =
            "//span[normalize-space()='Non Motor']" +
                    "/following-sibling::a[normalize-space()='Issuance']")
    private WebElement nonMotorSelection;


    // =========================================================
    // AGENT CODE
    // =========================================================

    @FindBy(xpath =
            "//span[@class='flush-mb-- header-text nx-heading--section']")
    private WebElement agentCodePageCheck;

    @FindBy(xpath =
            "//nx-dropdown[@role='combobox']")
    private WebElement agentCodeSelectDrop;

    @FindBy(xpath =
            "//div[contains(@class,'nx-dropdown-results__option')]")
    private List<WebElement> agentCodeOptions;

// =========================================================
// ALERT DIALOG
// =========================================================

    private final By alertDialogLocator =
            By.xpath(
                    "//img[contains(@src,'Illustration - Alert.svg')]" +
                            "/ancestor::*[@role='dialog'][1]"
            );

    private final By alertDialogButtonLocator =
            By.xpath(
                    "//img[contains(@src,'Illustration - Alert.svg')]" +
                            "/ancestor::*[@role='dialog'][1]" +
                            "//button"
            );

    private final By alertOverlayLocator =
            By.cssSelector(
                    "div.cdk-overlay-backdrop.dialog-overlay.cdk-overlay-backdrop-showing"
            );
    @FindBy(xpath = "//button[.//*[normalize-space()='NEXT']]")
    private WebElement nextButton;

    private final By nextButtonLocator =
            By.xpath("//span[contains(@class,'nx-button__content-wrapper') and normalize-space()='Next']");
    private static final String COMMERCIAL_FIRE_PANEL_XPATH =
            "//nx-expansion-panel[" +
                    ".//div[contains(@class,'custom-accordion-header__col') " +
                    "and contains(normalize-space(.),'Commercial Fire: Fire')]"
                    + "]";
   /* @FindBy(xpath =
            "//span[@class='nx-button__content-wrapper']")
    private WebElement agentPageNextBtn;*/

    @FindBy(css =
            "input.nx-dropdown__filter-input")
    private WebElement agentCodeFilter;


    // =========================================================
    // POLICY PRODUCT
    // =========================================================

    @FindBy(xpath =
            "//div[@class='nx-dropdown__container']")
    private WebElement policyProductDrop;

    @FindBy(xpath =
            "//nx-dropdown-item[normalize-space()='ALLIANZ BUSINESS SHIELD']")
    private WebElement policyProductItem;

    /*@FindBy(xpath =
            "//button[@class='nx-button--primary nx-button--medium nx-button']")
    private WebElement policyProductNext;*/


    // =========================================================
    // DECLARATION
    // =========================================================

    @FindBy(xpath =
            "//span[@class='nx-checkbox__control']")
    private WebElement declarationStep1;

    @FindBy(xpath =
            "(//label[normalize-space()='Yes'])[1]")
    private WebElement declarationQues1;

    @FindBy(xpath =
            "(//label[normalize-space()='Yes'])[2]")
    private WebElement declarationQues2;

    @FindBy(xpath =
            "(//label[normalize-space()='Yes'])[3]")
    private WebElement declarationQues3;

    /*private final By declarationNextButton =
            By.xpath("//button[normalize-space(.)='NEXT']");*/

    // =========================================================
// SITUATION OF RISK
// =========================================================

    private final By searchAddressLocator =
            By.xpath(
                    "//*[contains(" +
                            "translate(normalize-space(.)," +
                            "'abcdefghijklmnopqrstuvwxyz'," +
                            "'ABCDEFGHIJKLMNOPQRSTUVWXYZ')," +
                            "'SEARCH ADDRESS')]"
            );

    private final By correspondenceAddressLocator =
            By.xpath(
                    "//*[contains(normalize-space(.)," +
                            "'Correspondence address same as the insured property address')]"
            );

    private final By unitNumberLocator =
            By.xpath(
                    "//*[normalize-space()='Unit No.']" +
                            "/following::input[1]"
            );

    private final By addressSearchInputLocator =
            By.xpath(
                    "//input[@placeholder='Enter a location']"
            );

    private final By addressSuggestionLocator =
            By.xpath(
                    "//*[contains(normalize-space(.)," +
                            "'Kuala Lumpur Butterfly Park')]"
            );

    private final By constructionWallLocator =
            By.xpath(
                    "//*[normalize-space()='Construction of Wall']" +
                            "/following::*[contains(@class,'nx-dropdown')][1]"
            );

    private final By constructionRoofLocator =
            By.xpath(
                    "//*[normalize-space()='Construction of Roof']" +
                            "/following::*[contains(@class,'nx-dropdown')][1]"
            );

    private final By buildingStoreyLocator =
            By.xpath(
                    "//*[normalize-space()='Building Storey']" +
                            "/following::input[1]"
            );

    private final By basementLevelLocator =
            By.xpath(
                    "//*[normalize-space()='Basement Level']" +
                            "/following::*[contains(@class,'nx-dropdown')][1]"
            );

    private final By lowestLevelOccupancyLocator =
            By.xpath(
                    "//*[normalize-space()='Lowest Level of Occupancy']" +
                            "/following::*[contains(@class,'nx-dropdown')][1]"
            );

    private final By yearOfConstructionLocator =
            By.xpath(
                    "//*[normalize-space()='Year of Construction']" +
                            "/following::input[1]"
            );

    private final By unknownConstructionLocator =
            By.xpath(
                    "//*[normalize-space()='Unknown']" +
                            "/preceding::input[1]"
            );

    private final By openSidedShedYesLocator =
            By.xpath(
                    "//*[contains(normalize-space(.)," +
                            "'Any Open-sided Shed Extension Less than 20%')" +
                            "]/following::label[normalize-space()='Yes'][1]"
            );

    private final By openSidedShedNoLocator =
            By.xpath(
                    "//*[contains(normalize-space(.)," +
                            "'Any Open-sided Shed Extension Less than 20%')" +
                            "]/following::label[normalize-space()='No'][1]"
            );

    // =========================================================
    // CUSTOMER PARTNER
    // =========================================================

    /*
     * The original desktop locator:
     *
     * //nx-dropdown[@formcontrolname='idType']
     *
     * was not found in your mobile DOM.
     *
     * Therefore we use the rendered dropdown element.
     */
    private final By idTypeDropdownLocator =
            By.xpath("//div[contains(@class,'nx-dropdown__rendered')]");

    /*
     * The option is rendered as a span in the mobile DOM.
     * Click the parent element / JS click instead of requiring
     * the span itself to be clickable.
     */
    private final By businessRegistrationNo =
            By.xpath(
                    "//*[normalize-space()='Business Registration No.']"
            );

    private final By registrationNumberInput =
            By.xpath(
                    "//*[normalize-space()='Business Registration No.']" +
                            "/following::input[1]"
            );

    private final By addressModalSaveButton =
            By.xpath(
                    "//button[@type='button' " +
                            "and contains(@class,'nx-button--primary') " +
                            "and .//span[normalize-space()='Save']]"
            );

    //SOR pending locators//

    private final By declarationIssuanceTypeDropdown =
            By.xpath(
                    "//*[normalize-space()='Issuance Type']" +
                            "/following::*[@role='combobox'][1]"
            );

    private final By constructionWallDropdown =
            By.xpath("//nx-dropdown[@formcontrolname='constructionWall']");

    private final By constructionRoofDropdown =
            By.xpath("//nx-dropdown[@formcontrolname='constructionRoof']");

    // Building Storey
    private final By buildingStoreyField =
            By.xpath(
                    "//*[normalize-space()='Building Storey']" +
                            "/following::input[1]"
            );

    // Basement Level
    private final By basementLevelDropdown =
            By.xpath(
                    "//*[normalize-space()='Basement Level']" +
                            "/following::nx-dropdown[1]"
            );

    // Lowest Level of Occupancy
    private final By lowestLevelOccupancyDropdown =
            By.xpath(
                    "//*[normalize-space()='Lowest Level of Occupancy']" +
                            "/following::nx-dropdown[1]"
            );

    // Year of Construction
    private final By yearOfConstructionField =
            By.xpath(
                    "//*[normalize-space()='Year of Construction']" +
                            "/following::input[1]"
            );

    // Unknown checkbox
    private final By yearUnknownCheckbox =
            By.xpath(
                    "//label[normalize-space()='Unknown']"
            );

    // Open-sided Shed Extension - Yes
    private final By shedExtensionYes =
            By.xpath(
                    "//*[contains(normalize-space(.)," +
                            "'Any Open-sided Shed Extension Less than 20% of total floor area')]" +
                            "/following::label[normalize-space()='Yes'][1]"
            );

    // Open-sided Shed Extension - No
    private final By shedExtensionNo =
            By.xpath(
                    "//*[contains(normalize-space(.)," +
                            "'Any Open-sided Shed Extension Less than 20% of total floor area')]" +
                            "/following::label[normalize-space()='No'][1]"
            );

    // NEXT button
    private final By situationRiskNextButton =
            By.xpath("//button[.//span[normalize-space()='NEXT']]");
    // =========================================================
    // SYSTEM ERROR POPUP
    // =========================================================

    public boolean closeSystemErrorPopupIfPresent() {

        try {

            WebDriverWait shortWait =
                    new WebDriverWait(
                            DriverManager.getDriver(),
                            Duration.ofSeconds(5)
                    );

            WebElement closeButton =
                    shortWait.until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            systemErrorCloseLocator
                                    )
                    );

            closeButton.click();

            WaitUtils.waitForOverlayToDisappear();

            return true;

        } catch (TimeoutException e) {

            System.out.println(
                    "System Error popup not present. Continuing..."
            );

            return false;
        }
    }


    // =========================================================
    // MENU / POLICY
    // =========================================================
    public void closeAlertDialogIfPresent() {

        AppiumDriver driver = DriverManager.getDriver();

        try {

            WebDriverWait shortWait =
                    new WebDriverWait(
                            driver,
                            Duration.ofSeconds(5)
                    );

            WebElement dialog =
                    shortWait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    alertDialogLocator
                            )
                    );

            System.out.println(
                    "Alert dialog detected."
            );

            List<WebElement> buttons =
                    dialog.findElements(
                            By.xpath(".//button")
                    );

            System.out.println(
                    "Alert dialog buttons found = "
                            + buttons.size()
            );

            for (WebElement button : buttons) {

                if (button.isDisplayed()
                        && button.isEnabled()) {

                    System.out.println(
                            "Clicking Alert dialog button: "
                                    + button.getText()
                    );

                    ((JavascriptExecutor) driver)
                            .executeScript(
                                    "arguments[0].click();",
                                    button
                            );

                    break;
                }
            }

            new WebDriverWait(
                    driver,
                    Duration.ofSeconds(10)
            ).until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            alertOverlayLocator
                    )
            );

            System.out.println(
                    "Alert dialog closed successfully."
            );

        } catch (TimeoutException e) {

            System.out.println(
                    "No Alert dialog present."
            );
        }
    }
    public void clickMenuBar() {

        System.out.println("Checking for active dialog overlay...");

        closeActiveDialogIfPresent();

        WebElement menu =
                WaitUtils.waitForClickability(menuBarClick);

        WaitUtils.clickUsingJavaScript(menu);

        System.out.println(
                "Menu bar clicked successfully"
        );
    }
    public void closeActiveDialogIfPresent() {

        AppiumDriver driver = DriverManager.getDriver();

        try {

            WebDriverWait shortWait =
                    new WebDriverWait(
                            driver,
                            Duration.ofSeconds(3)
                    );

            WebElement overlay =
                    shortWait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    dialogOverlayLocator
                            )
                    );

            System.out.println(
                    "Active dialog overlay detected."
            );

            /*
             * Try NO button first.
             */
            By noButtonLocator =
                    By.xpath(
                            "//button[.//span[normalize-space()='NO']]"
                    );

            List<WebElement> noButtons =
                    driver.findElements(noButtonLocator);

            for (WebElement noButton : noButtons) {

                if (noButton.isDisplayed()
                        && noButton.isEnabled()) {

                    System.out.println(
                            "NO button found. Closing dialog..."
                    );

                    ((JavascriptExecutor) driver)
                            .executeScript(
                                    "arguments[0].click();",
                                    noButton
                            );

                    WaitUtils.waitForInvisibility(
                            dialogOverlayLocator
                    );

                    System.out.println(
                            "Dialog closed successfully."
                    );

                    return;
                }
            }

            System.out.println(
                    "Dialog overlay exists, but NO button was not found."
            );

        } catch (TimeoutException e) {

            System.out.println(
                    "No active dialog overlay detected."
            );
        }
    }


    public void clickPolicyMenu() {

        closeAlertDialogIfPresent();

        WebElement policy =
                WaitUtils.waitForClickability(policyMenu);

        WaitUtils.clickUsingJavaScript(policy);

        WaitUtils.waitForPageToLoad();

        System.out.println(
                "Policy Management clicked successfully"
        );
    }


    public void selectNonMotorIssuance() {

        WaitUtils.waitForClickability(nonMotorSelection).click();

        WaitUtils.waitForLoaderToDisappear();
        WaitUtils.waitForLoaderToDisappear();
    }


    // =========================================================
    // AGENT CODE
    // =========================================================

    public boolean isAgentCodePageDisplayed() {

        try {

            WaitUtils.waitForVisibility(
                    agentCodeSelectDrop
            );

            return true;

        } catch (TimeoutException e) {

            return false;
        }
    }


    public void enterAgentCode(String agentCode) {

        openAgentCodeDropdown();

        WaitUtils.waitForVisibility(
                agentCodeFilter
        );

        agentCodeFilter.clear();

        agentCodeFilter.sendKeys(agentCode);
    }


    public void openAgentCodeDropdown() {

        WebElement dropdown =
                WaitUtils.waitForVisibility(
                        agentCodeSelectDrop
                );

        String expanded =
                dropdown.getAttribute("aria-expanded");

        if (!"true".equalsIgnoreCase(expanded)) {

            WaitUtils.clickUsingJavaScript(
                    dropdown
            );
        }

        WaitUtils.waitForVisibility(
                agentCodeFilter
        );
    }


    public void clickAgentCodeDropdown() {

        WebElement dropdown =
                WaitUtils.waitForVisibility(
                        agentCodeSelectDrop
                );

        String expanded =
                dropdown.getAttribute("aria-expanded");

        if (!"true".equalsIgnoreCase(expanded)) {

            ((JavascriptExecutor)
                    DriverManager.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            dropdown
                    );
        }
    }


    public void selectAgentCodeByIndex(
            int optionNumber) {

        By optionsLocator =
                By.cssSelector(
                        "div.nx-dropdown-results__option"
                );

        WebDriverWait wait =
                new WebDriverWait(
                        DriverManager.getDriver(),
                        Duration.ofSeconds(30)
                );

        List<WebElement> options =
                wait.until(driver -> {

                    List<WebElement> elements =
                            driver.findElements(
                                    optionsLocator
                            );

                    List<WebElement> visibleOptions =
                            elements.stream()
                                    .filter(
                                            WebElement::isDisplayed
                                    )
                                    .toList();

                    return visibleOptions.isEmpty()
                            ? null
                            : visibleOptions;
                });

        if (optionNumber < 1 ||
                optionNumber > options.size()) {

            throw new IllegalArgumentException(
                    "Invalid Agent Code option: "
                            + optionNumber
                            + ". Available options: "
                            + options.size()
            );
        }

        WebElement selectedOption =
                options.get(optionNumber - 1);

        WaitUtils.clickUsingJavaScript(
                selectedOption
        );

        System.out.println(
                "Agent Code option selected: "
                        + optionNumber
        );
    }


    public void clickNextButton() {

        WebElement nextButton =
                WaitUtils.waitForClickability(nextButtonLocator);

        WaitUtils.clickUsingJavaScript(nextButton);

        WaitUtils.waitForLoaderToDisappear();

        System.out.println("NEXT button clicked successfully.");
    }


   /* public void clickAgentPageNext() {

        WaitUtils.clickUsingJavaScript(
                agentPageNextBtn
        );

        WaitUtils.waitForLoaderToDisappear();
    }*/


    // =========================================================
    // POLICY PRODUCT
    // =========================================================

    public void clickPolicyProductDropdown() {

        WaitUtils.waitForClickability(
                policyProductDrop
        ).click();

        WaitUtils.waitForPageToLoad();
    }


    public void selectPolicyProduct() {

        WaitUtils.clickUsingJavaScript(
                policyProductItem
        );

        WaitUtils.waitForLoaderToDisappear();
    }


/*    public void clickPolicyProductNext() {

        WaitUtils.clickUsingJavaScript(
                policyProductNext
        );

        WaitUtils.waitForLoaderToDisappear();
    }*/


    // =========================================================
    // DECLARATION
    // =========================================================

    public void selectDeclarationStep1() {

        WaitUtils.clickUsingJavaScript(
                declarationStep1
        );

        WaitUtils.waitForPageToLoad();
    }
    // Commercial Fire panel header
    private final By commercialFirePanelHeader =
            By.xpath(
                    COMMERCIAL_FIRE_PANEL_XPATH +
                            "//div[contains(@class,'custom-accordion-header')][1]"
            );

    // Commercial Fire upward chevron
    private final By commercialFireCollapseIcon =
            By.xpath(
                    COMMERCIAL_FIRE_PANEL_XPATH +
                            "//nx-icon[@name='chevron-up']"
            );

    public void selectDeclarationQuestion1() {

        WaitUtils.clickUsingJavaScript(
                declarationQues1
        );
    }


    public void selectDeclarationQuestion2() {

        WaitUtils.clickUsingJavaScript(
                declarationQues2
        );
    }


    public void selectDeclarationQuestion3() {

        WaitUtils.clickUsingJavaScript(
                declarationQues3
        );
    }


    public void clickNext() {

        WaitUtils.clickNextButton();
    }


    // =========================================================
    // CUSTOMER PARTNER
    // =========================================================

    public void selectIdType() {

        System.out.println(
                "Opening ID Type dropdown..."
        );

        int count =
                DriverManager.getDriver()
                        .findElements(
                                idTypeDropdownLocator
                        )
                        .size();

        System.out.println(
                "ID Type dropdown elements found = "
                        + count
        );

        if (count == 0) {

            throw new RuntimeException(
                    "ID Type dropdown was not found: "
                            + idTypeDropdownLocator
            );
        }

        WebElement dropdown =
                WaitUtils.waitForVisibility(
                        idTypeDropdownLocator
                );

        System.out.println(
                "ID Type displayed = "
                        + dropdown.isDisplayed()
        );

        ((JavascriptExecutor)
                DriverManager.getDriver())
                .executeScript(
                        "arguments[0].click();",
                        dropdown
                );

        System.out.println(
                "ID Type dropdown opened"
        );
    }


    public void selectBusinessRegistrationNo() {

        System.out.println(
                "Waiting for Business Registration No. option..."
        );

        WebElement option = WaitUtils.waitForCondition(
                driver -> {

                    for (WebElement element :
                            driver.findElements(
                                    By.xpath(
                                            "//*[normalize-space()='Business Registration No.']"
                                    ))) {

                        if (element.isDisplayed()) {
                            return element;
                        }
                    }

                    return null;
                },
                30
        );

        ((JavascriptExecutor)
                DriverManager.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        option
                );

        ((JavascriptExecutor)
                DriverManager.getDriver())
                .executeScript(
                        "arguments[0].click();",
                        option
                );

        System.out.println(
                "Business Registration No. selected"
        );

        WaitUtils.waitForLoaderToDisappear();
    }

    public void enterBusinessRegistrationNumber(String registrationNumber) {

        System.out.println(
                "Waiting for Business Registration Number input..."
        );

        WebElement input = WaitUtils.waitForCondition(
                driver -> {

                    List<WebElement> inputs =
                            driver.findElements(
                                    registrationNumberInput
                            );

                    for (WebElement element : inputs) {

                        if (element.isDisplayed()
                                && element.isEnabled()) {

                            return element;
                        }
                    }

                    return null;
                },
                30
        );

        ((JavascriptExecutor)
                DriverManager.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        input
                );

        input.click();
        input.clear();
        input.sendKeys(registrationNumber);

        System.out.println(
                "Business Registration Number entered: "
                        + registrationNumber
        );
    }
    private final By dialogOverlayLocator =
            By.cssSelector(
                    "div.cdk-overlay-backdrop.dialog-overlay.cdk-overlay-backdrop-showing"
            );


    // =========================================================
// SITUATION OF RISK - SEARCH ADDRESS
// =========================================================

    private final By searchAddressIconLocator =
            By.xpath(
                    "//span[contains(concat(' ', normalize-space(@class), ' ')," +
                            " ' link-title ')]"
            );

    // search address icon

    // Search Mode label
    private final By searchModeLabel =
            By.xpath("//span[normalize-space()='Search Mode:']");

    @FindBy(xpath =
            "//label[.//span[normalize-space()='By Lat/Long']]")
    private WebElement byLatLongOption;

    // Search Mode dropdown/container
    private final By searchModeDropdown =
            By.xpath(
                    "//input[@id='nx-radio-27-input']"
            );

    // Autocomplete Search option
    private final By autocompleteSearchOption =
            By.xpath(
                    "//nx-dropdown-item[normalize-space()='Autocomplete search']"
            );

    // Latitude
    @FindBy(xpath = "//input[@placeholder='Latitude']")
    private WebElement latitudeInput;

    // Longitude
    @FindBy(xpath = "//input[@placeholder='Longitude']")
    private WebElement longitudeInput;

    // Search button inside Search Address modal

    private final By customerPartnerSearchButton =
            By.xpath(
                    "//button[" +
                            "contains(@class,'nx-button--primary')" +
                            " and .//*[normalize-space()='Search']" +
                            "]"
            );

    private final By searchAddressButtonLocator =
            By.xpath(
                    "//button[.//span[translate(normalize-space(.)," +
                            "'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SEARCH']]"
            );

    // =========================================================
// SEARCH MODE
// =========================================================

    public void clickSearchAddress() {

        AppiumDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement button = wait.until(d -> {
            List<WebElement> buttons = d.findElements(searchAddressButtonLocator);
            for (WebElement candidate : buttons) {
                if (candidate.isDisplayed() && candidate.isEnabled()) {
                    return candidate;
                }
            }
            return null;
        });

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", button
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", button
        );

        WaitUtils.waitForLoaderToDisappear();
        System.out.println("Search Address button clicked");
    }
    public void clickSearchAddressIcon() {

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Find the Search Address link.
        // First try the link-title class, then fall back to visible text.
        WebElement searchAddressElement = wait.until(webDriver -> {

            List<WebElement> classElements =
                    webDriver.findElements(searchAddressIconLocator);

            for (WebElement element : classElements) {
                try {
                    if (element.isDisplayed()) {
                        return element;
                    }
                } catch (StaleElementReferenceException ignored) {
                    // Retry if Angular refreshes the element.
                }
            }

            List<WebElement> textElements =
                    webDriver.findElements(searchAddressLocator);

            for (WebElement element : textElements) {
                try {
                    if (element.isDisplayed()) {

                        String text = (String) js.executeScript(
                                "return (arguments[0].innerText || " +
                                        "arguments[0].textContent || '').trim();",
                                element
                        );

                        if ("Search Address".equalsIgnoreCase(text)) {
                            return element;
                        }
                    }
                } catch (StaleElementReferenceException ignored) {
                    // Retry if Angular refreshes the element.
                }
            }

            return null;
        });

        System.out.println(
                "Search Address element found: "
                        + searchAddressElement.getText()
        );

        // Scroll into view.
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                searchAddressElement
        );

        // Click the element.
        try {
            searchAddressElement.click();

        } catch (ElementClickInterceptedException e) {

            System.out.println(
                    "Normal click intercepted. Trying JavaScript click."
            );

            js.executeScript(
                    "arguments[0].click();",
                    searchAddressElement
            );
        }

        // Confirm that the Search Address popup actually opened.
        wait.until(
                ExpectedConditions.visibilityOf(byLatLongOption)
        );

        System.out.println(
                "Search Address popup opened successfully."
        );
    }
    public void clickSearchMode() {

        WebElement option =
                WaitUtils.waitForClickability(byLatLongOption);

        option.click();

        System.out.println("By Lat/Long option clicked.");

        WaitUtils.waitForLoaderToDisappear();
    }


    public void selectAutocompleteSearch() {

        WebElement option =
                WaitUtils.waitForVisibility(
                        autocompleteSearchOption
                );

        WaitUtils.clickUsingJavaScript(option);

        System.out.println(
                "Search Mode selected: Autocomplete search"
        );
    }


// =========================================================
// LATITUDE / LONGITUDE
// =========================================================







// =========================================================
// SEARCH ADDRESS
// =========================================================

    public void clickCustomerPartnerSearch() {

        System.out.println("Clicking Customer Partner SEARCH...");

        WebElement searchButton =
                WaitUtils.waitForClickability(
                        customerPartnerSearchButton
                );

        System.out.println(
                "Customer Partner SEARCH found: "
                        + searchButton.getText()
        );

        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        searchButton
                );

        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript(
                        "arguments[0].click();",
                        searchButton
                );

        System.out.println(
                "Customer Partner SEARCH clicked."
        );

        WaitUtils.waitForLoaderToDisappear();
    }
    // latitude and longitude
    public void enterLatitude(String latitude) {

        WebElement input =
                WaitUtils.waitForVisibility(latitudeInput);

        input.clear();
        input.sendKeys(latitude);

        System.out.println(
                "Latitude entered: " + latitude
        );
    }

    public void enterLongitude(String longitude) {

        WebElement input =
                WaitUtils.waitForVisibility(longitudeInput);

        input.clear();
        input.sendKeys(longitude);

        System.out.println(
                "Longitude entered: " + longitude
        );
    }

    /**
     * Use this after the Search Address dialog is open.
     * Selects By Lat/Long, enters the Excel values and submits the search.
     */
    public void searchAddressByLatitudeLongitude(String latitude, String longitude) {

        if (latitude == null || latitude.trim().isEmpty()) {
            throw new IllegalArgumentException("Latitude is empty. Check the Excel column mapping.");
        }
        if (longitude == null || longitude.trim().isEmpty()) {
            throw new IllegalArgumentException("Longitude is empty. Check the Excel column mapping.");
        }

        clickSearchMode();
        enterLatitude(latitude.trim());
        enterLongitude(longitude.trim());
        clickSearchAddress();
    }
    public void clickSaveButton() {

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        By saveLocator = By.xpath(
                "//button[@type='button' " +
                        "and contains(@class,'nx-button--primary') " +
                        "and .//span[normalize-space()='Save']]"
        );

        By warningLocator =
                By.cssSelector("nx-modal-container p");

        // 1. Find the actual modal Save button
        WebElement saveButton = wait.until(webDriver -> {

            for (WebElement element :
                    webDriver.findElements(saveLocator)) {

                try {
                    if (element.isDisplayed() && element.isEnabled()) {
                        return element;
                    }
                } catch (StaleElementReferenceException ignored) {
                    // Retry if Angular refreshes the modal.
                }
            }

            return null;
        });

        System.out.println("Address modal SAVE button found.");

        // 2. Scroll and click
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                saveButton
        );

        try {
            saveButton.click();

        } catch (ElementClickInterceptedException e) {

            System.out.println(
                    "Normal click intercepted. Trying JavaScript click."
            );

            saveButton = driver.findElement(saveLocator);

            js.executeScript(
                    "arguments[0].click();",
                    saveButton
            );
        }

        System.out.println("Address modal SAVE click dispatched.");

        // 3. Wait for the modal to close
        try {

            wait.until(webDriver -> {

                List<WebElement> buttons =
                        webDriver.findElements(saveLocator);

                for (WebElement button : buttons) {

                    try {
                        if (button.isDisplayed()) {
                            return false;
                        }
                    } catch (StaleElementReferenceException ignored) {
                        // Element was removed.
                    }
                }

                return true;
            });

            System.out.println(
                    "Address modal closed after SAVE."
            );

        } catch (TimeoutException e) {

            System.err.println(
                    "Address modal did not close after Save."
            );

            try {
                captureAddressSaveDiagnostics();

            } catch (Exception diagnosticError) {

                System.err.println(
                        "Unable to capture Save diagnostics: "
                                + diagnosticError.getMessage()
                );
            }

            throw new TimeoutException(
                    "Address Save did not complete. "
                            + "Check the diagnostic output above.",
                    e
            );
        }
    }

    public void captureAddressSaveDiagnostics() {

        AppiumDriver driver = DriverManager.getDriver();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        String diagnostics = (String) js.executeScript("""
        const visible = el => {
            const r = el.getBoundingClientRect();
            const s = window.getComputedStyle(el);

            return r.width > 0 &&
                   r.height > 0 &&
                   s.display !== 'none' &&
                   s.visibility !== 'hidden';
        };

        const saveButtons = [...document.querySelectorAll('button')]
            .filter(b =>
                visible(b) &&
                (b.innerText || '').trim().toLowerCase() === 'save'
            );

        const btn = saveButtons[0];

        let hierarchy = [];

        if (btn) {
            let el = btn;

            for (let i = 0; i < 8 && el; i++) {
                hierarchy.push(
                    'LEVEL ' + i +
                    '\\nTAG: ' + el.tagName +
                    '\\nCLASS: ' + (el.className || '') +
                    '\\nROLE: ' + (el.getAttribute('role') || '') +
                    '\\nTEXT: ' + (el.innerText || '').trim() +
                    '\\nHTML: ' + el.outerHTML.substring(0, 1800)
                );

                el = el.parentElement;
            }
        }

        const messages = [
            ...document.querySelectorAll(
                '[role="alert"], [aria-live], ' +
                '[class*="error"], [class*="warning"], ' +
                '.cdk-overlay-pane, nx-modal-container'
            )
        ]
        .filter(visible)
        .map(el => ({
            tag: el.tagName,
            className: String(el.className || ''),
            text: (el.innerText || el.textContent || '').trim()
        }))
        .filter(x => x.text);

        const invalidFields = [
            ...document.querySelectorAll(
                'input, textarea, select'
            )
        ]
        .filter(el =>
            el.getAttribute('aria-invalid') === 'true' ||
            el.classList.contains('ng-invalid')
        )
        .map(el => ({
            name: el.getAttribute('formcontrolname'),
            value: el.value,
            required: el.required,
            disabled: el.disabled,
            className: el.className
        }));

        return JSON.stringify({
            visibleSaveButtonCount: saveButtons.length,
            buttonHierarchy: hierarchy,
            visibleMessages: messages,
            invalidFields: invalidFields,
            pageText: document.body.innerText
        }, null, 2);
    """);

        System.out.println(
                "\\n========== ADDRESS SAVE DIAGNOSTICS ==========\\n"
                        + diagnostics
                        + "\\n========== END DIAGNOSTICS =========="
        );
    }
    private void selectDropdownOption(By dropdownLocator, String optionText) {

        if (optionText == null || optionText.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Dropdown option cannot be empty. Check the Excel value."
            );
        }

        String expectedOption = normalizeDropdownText(optionText);
        AppiumDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        System.out.println("Dropdown value from Excel: [" + expectedOption + "]");

        // Wait for the requested NX dropdown to be visible and enabled.
        WebElement dropdown = wait.until(d -> {
            List<WebElement> dropdowns = d.findElements(dropdownLocator);
            for (WebElement candidate : dropdowns) {
                if (candidate.isDisplayed() && candidate.isEnabled()) {
                    return candidate;
                }
            }
            return null;
        });

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", dropdown
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", dropdown
        );

        // NX dropdown options may be rendered in different elements depending
        // on the responsive layout. Compare their visible text rather than
        // building an exact XPath from the Excel string.
        By optionCandidates = By.cssSelector(
                "nx-dropdown-item, .nx-dropdown-results__option, [role='option']"
        );

        WebElement option;
        try {
            option = wait.until(d -> {
                List<WebElement> candidates = d.findElements(optionCandidates);
                for (WebElement candidate : candidates) {
                    if (!candidate.isDisplayed() || !candidate.isEnabled()) {
                        continue;
                    }

                    String actualOption = normalizeDropdownText(candidate.getText());
                    if (actualOption.equalsIgnoreCase(expectedOption)
                            || actualOption.toLowerCase().contains(
                            expectedOption.toLowerCase())) {
                        return candidate;
                    }
                }
                return null;
            });
        } catch (TimeoutException e) {
            List<String> visibleOptions = new java.util.ArrayList<>();
            for (WebElement candidate : driver.findElements(optionCandidates)) {
                if (candidate.isDisplayed()) {
                    String text = normalizeDropdownText(candidate.getText());
                    if (!text.isEmpty()) {
                        visibleOptions.add(text);
                    }
                }
            }
            throw new TimeoutException(
                    "Dropdown option was not found. Expected from Excel: ["
                            + expectedOption + "]. Visible options: " + visibleOptions,
                    e
            );
        }

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", option
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", option
        );

        System.out.println("Selected successfully: [" + expectedOption + "]");
        WaitUtils.waitForLoaderToDisappear();
    }

    private String normalizeDropdownText(String value) {
        return value == null ? "" : value.trim().replaceAll("\\s+", " ");
    }

    /** Selects the Construction Wall option using its 1-based Excel index. */
    public void selectConstructionWallByIndex(int optionNumber) {
        selectDropdownOptionByIndex(constructionWallLocator, optionNumber, "Construction Wall");
    }

    /** Selects the first/numbered visible enabled option from an NX dropdown. */
    private void selectDropdownOptionByIndex(By dropdownLocator, int optionNumber, String fieldName) {
        if (optionNumber < 1) {
            throw new IllegalArgumentException(
                    fieldName + " option index must be 1 or greater. Received: " + optionNumber
            );
        }

        AppiumDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement dropdown = wait.until(d -> {
            for (WebElement candidate : d.findElements(dropdownLocator)) {
                if (candidate.isDisplayed() && candidate.isEnabled()) {
                    return candidate;
                }
            }
            return null;
        });

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", dropdown
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);

        // Prefer the actual NX option element. Fall back to responsive option markup.
        List<WebElement> options = wait.until(d -> {
            List<WebElement> found = d.findElements(By.cssSelector("nx-dropdown-item"))
                    .stream().filter(WebElement::isDisplayed).filter(WebElement::isEnabled).toList();
            if (found.isEmpty()) {
                found = d.findElements(By.cssSelector(".nx-dropdown-results__option"))
                        .stream().filter(WebElement::isDisplayed).filter(WebElement::isEnabled).toList();
            }
            if (found.isEmpty()) {
                found = d.findElements(By.cssSelector("[role='option']"))
                        .stream().filter(WebElement::isDisplayed).filter(WebElement::isEnabled).toList();
            }
            return found.size() >= optionNumber ? found : null;
        });

        if (optionNumber > options.size()) {
            throw new IllegalArgumentException(
                    fieldName + " option " + optionNumber + " requested, but only "
                            + options.size() + " visible options were found."
            );
        }

        WebElement selectedOption = options.get(optionNumber - 1);
        String selectedText = normalizeDropdownText(selectedOption.getText());
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", selectedOption
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectedOption);

        System.out.println(fieldName + " option " + optionNumber + " selected: [" + selectedText + "]");
        WaitUtils.waitForLoaderToDisappear();
    }

    public void selectConstructionRoof(String roofType) {
        selectDropdownOption(constructionRoofDropdown, roofType);
    }

    public void enterBuildingStorey(String storey) {

        WebElement field =
                WaitUtils.waitForVisibility(buildingStoreyField);

        field.clear();
        field.sendKeys(storey);

        System.out.println("Building Storey entered: " + storey);
    }
    public void selectBasementLevel(String basementLevel) {
        selectDropdownOption(basementLevelDropdown, basementLevel);
    }
    public void selectLowestLevelOccupancy(String occupancy) {
        selectDropdownOption(lowestLevelOccupancyDropdown, occupancy);
    }
    public void enterYearOfConstruction(String year) {

        WebElement field =
                WaitUtils.waitForVisibility(yearOfConstructionField);

        field.clear();
        field.sendKeys(year);

        System.out.println("Year of Construction entered: " + year);
    }
    public void selectYearUnknown() {

        WebElement checkbox =
                WaitUtils.waitForVisibility(yearUnknownCheckbox);

        WaitUtils.clickUsingJavaScript(checkbox);

        System.out.println("Year of Construction: Unknown selected");
    }
    public void selectShedExtension(String answer) {

        By locator;

        if ("YES".equalsIgnoreCase(answer)) {
            locator = shedExtensionYes;
        } else if ("NO".equalsIgnoreCase(answer)) {
            locator = shedExtensionNo;
        } else {
            throw new IllegalArgumentException(
                    "Invalid Shed Extension answer: " + answer
            );
        }

        WebElement option = WaitUtils.waitForClickability(locator);

        WaitUtils.clickUsingJavaScript(option);

        System.out.println("Shed Extension selected: " + answer);
    }
    public void clickSituationRiskNext() {

        WebElement nextButton =
                WaitUtils.waitForClickability(situationRiskNextButton);

        WaitUtils.clickUsingJavaScript(nextButton);

        WaitUtils.waitForLoaderToDisappear();

        System.out.println("Situation of Risk NEXT clicked");
    }

    // =========================================================
    // COVERAGE - OCCUPATION DETAILS
    // =========================================================

    private final By occupationDetailsSectionLocator =
            By.xpath(
                    "//*[normalize-space()='Occupation Code']" +
                            "/ancestor::div[.//*[normalize-space()='Occupation Description']][1]"
            );
    private final By chromeAllowLocationButton =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().textContains(" +
                            "\"Allow while visiting the site\")"
            );
    private final By occupationCodeSearch =
            By.xpath("//nx-dropdown[@formcontrolname='search' and @role='combobox']");

    private final By occupationCodeOptionCandidates =
            By.cssSelector(
                    "nx-dropdown-item, .nx-dropdown-results__option, [role='option']"
            );

    private final By typeOfIndustryValue =
            By.xpath(
                    "//*[normalize-space()='Type of Industry']" +
                            "/following::nx-dropdown[1]"
            );




    private final By occupationConfirmButton =
            By.xpath("//button[.//span[normalize-space()='Confirm']]");

    private final By coverageScreenLocator =
            By.xpath("//*[normalize-space()='Type of Coverage']");

    /**
     * Scroll an occupation section/container into view, preferring a
     * scrollable parent when the mobile layout uses an inner scroll region.
     */
    private void scrollOccupationSectionIntoView(WebElement section) {

        JavascriptExecutor js =
                (JavascriptExecutor) DriverManager.getDriver();

        js.executeScript(
                """
                const el = arguments[0];
                let parent = el.parentElement;

                while (parent && parent !== document.body) {
                    const style = window.getComputedStyle(parent);
                    const scrollable =
                        (style.overflowY === 'auto' || style.overflowY === 'scroll') &&
                        parent.scrollHeight > parent.clientHeight;

                    if (scrollable) {
                        const elementRect = el.getBoundingClientRect();
                        const parentRect = parent.getBoundingClientRect();
                        parent.scrollTop +=
                            elementRect.top - parentRect.top -
                            ((parent.clientHeight - elementRect.height) / 2);
                        return;
                    }

                    parent = parent.parentElement;
                }

                el.scrollIntoView({
                    behavior: 'instant',
                    block: 'center',
                    inline: 'nearest'
                });
                """,
                section
        );
    }

    /** Returns a normalized displayed field value. */
    private String readOccupationFieldValue(WebElement element) {

        String value = element.getAttribute("value");

        if (value == null || value.trim().isEmpty()) {
            value = element.getAttribute("aria-valuetext");
        }

        if (value == null || value.trim().isEmpty()) {
            value = element.getText();
        }

        if (value == null || value.trim().isEmpty()) {
            value = element.getAttribute("textContent");
        }

        return normalizeOccupationValue(value);
    }

    private String normalizeOccupationValue(String value) {

        if (value == null) {
            return "";
        }

        return value
                .replace('\u00A0', ' ')
                .replaceAll("\\s+", " ")
                .trim();
    }

    /** Rejects blank, placeholder, or generic default values. */
    private boolean isMeaningfulOccupationValue(String value) {

        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        String normalized = normalizeOccupationValue(value).toLowerCase();

        return !normalized.equals("search occupation code & keywords")
                && !normalized.equals("select")
                && !normalized.equals("please select")
                && !normalized.equals("-")
                && !normalized.equals("--")
                && !normalized.equals("n/a")
                && !normalized.equals("na");
    }

    /**
     * Opens the Occupation Code custom NX dropdown. It is a combobox/search
     * control, not a normal HTML input.
     */
    public void searchOccupationCode(String occupationCode) {

        if (occupationCode == null || occupationCode.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Occupation Code cannot be empty. Check Excel Column Q."
            );
        }

        WebElement dropdown =
                WaitUtils.waitForClickability(occupationCodeSearch);

        scrollOccupationSectionIntoView(dropdown);
        dropdown = WaitUtils.waitForClickability(occupationCodeSearch);
        WaitUtils.clickUsingJavaScript(dropdown);
    }

    /** Selects the occupation option containing the Excel code/text. */
    public void selectOccupationCode(String occupationCode) {

        if (occupationCode == null || occupationCode.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Occupation Code is empty in Excel."
            );
        }

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        String expectedValue =
                normalizeOccupationText(occupationCode);

        // Supports Excel containing only the code, e.g. 1102.
        String expectedCode =
                occupationCode.trim()
                        .split("[\\s-]+")[0]
                        .replaceAll("[^0-9]", "");

        System.out.println(
                "Occupation Code from Excel: [" + occupationCode + "]"
        );

        WebElement matchingOption;

        try {

            matchingOption = wait.until(webDriver -> {

                List<WebElement> options =
                        webDriver.findElements(occupationOptionCandidates);

                for (WebElement option : options) {

                    try {

                        if (!option.isDisplayed() || !option.isEnabled()) {
                            continue;
                        }

                        String actualText =
                                normalizeOccupationText(option.getText());

                        if (actualText.isEmpty()) {
                            continue;
                        }

                        boolean exactMatch =
                                actualText.equals(expectedValue);

                        boolean containsMatch =
                                actualText.contains(expectedValue);

                        boolean codeMatch =
                                !expectedCode.isEmpty()
                                        && actualText.startsWith(expectedCode);

                        if (exactMatch || containsMatch || codeMatch) {

                            System.out.println(
                                    "Matching occupation option found: "
                                            + option.getText()
                            );

                            return option;
                        }

                    } catch (org.openqa.selenium.StaleElementReferenceException ignored) {
                        // Angular refreshed the result; retry on the next poll.
                    }
                }

                return null;
            });

        } catch (TimeoutException e) {

            List<String> visibleOptions = new java.util.ArrayList<>();

            for (WebElement option :
                    driver.findElements(occupationOptionCandidates)) {

                try {
                    if (option.isDisplayed()) {
                        visibleOptions.add(option.getText().trim());
                    }
                } catch (org.openqa.selenium.StaleElementReferenceException ignored) {
                    // Ignore stale option during diagnostic collection.
                }
            }

            throw new TimeoutException(
                    "Occupation Code option not found. "
                            + "Excel expected: [" + occupationCode + "]. "
                            + "Visible options: " + visibleOptions,
                    e
            );
        }

        // Bring the matching option into the visible area.
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                matchingOption
        );

        // Click the actual matching option.
        WaitUtils.clickUsingJavaScript(matchingOption);

        System.out.println(
                "Occupation Code selected successfully: " + occupationCode
        );

        WaitUtils.waitForLoaderToDisappear();
    }

    private String readOccupationFieldValue(
            AppiumDriver driver,
            By locator) {

        try {
            for (WebElement element : driver.findElements(locator)) {

                if (!element.isDisplayed()) {
                    continue;
                }

                String value = null;
                String tagName = element.getTagName();

                // Read input / textarea values
                if ("input".equalsIgnoreCase(tagName)
                        || "textarea".equalsIgnoreCase(tagName)) {

                    value = element.getDomProperty("value");
                }

                // Read the rendered value inside NX dropdown
                if (value == null || value.isBlank()) {

                    value = (String) ((JavascriptExecutor) driver)
                            .executeScript(
                                    """
                                    const el = arguments[0];
                                    const rendered = el.querySelector(
                                        '.nx-dropdown__rendered'
                                    );
                                    if (rendered) {
                                        return rendered.innerText ||
                                               rendered.textContent || '';
                                    }
                                    return el.innerText ||
                                           el.textContent || '';
                                    """,
                                    element
                            );
                }
                if (value != null && !value.isBlank()) {
                    return normalizeOccupationValue(value);
                }
            }

        } catch (StaleElementReferenceException ignored) {
            // Angular re-rendered the element. The next explicit-wait poll retries.
        }
        return "";
    }
    /**
     * Waits for the occupation container to render and for all dependent
     * occupation fields to be populated. Retries scrolling/rendering three times.
     */
    public void handleLocationPermission() {
        AppiumDriver driver = DriverManager.getDriver();

// Access Appium context-switching APIs through this interface.
        SupportsContextSwitching contextDriver =
                (SupportsContextSwitching) driver;

        String originalContext = contextDriver.getContext();

        Set<String> availableContexts =
                contextDriver.getContextHandles();
        if (!availableContexts.contains("NATIVE_APP")) {
            throw new IllegalStateException(
                    "NATIVE_APP context is unavailable. Available contexts: "
                            + availableContexts
            );
        }
        try {

            // Switch from Chrome browser content to Android native UI.
            contextDriver.context("NATIVE_APP");

            System.out.println(
                    "Switched to NATIVE_APP to handle Chrome location permission."
            );
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(20));

            By allowWhileVisiting = AppiumBy.androidUIAutomator(
                    "new UiSelector().textContains(\"Allow while visiting the site\")"
            );

            By allowThisTime = AppiumBy.androidUIAutomator(
                    "new UiSelector().textContains(\"Allow this time\")"
            );

            // Prefer persistent permission for this website session.
            WebElement allowButton = wait.until(webDriver -> {

                for (By locator : List.of(
                        allowWhileVisiting,
                        allowThisTime
                )) {

                    List<WebElement> elements =
                            webDriver.findElements(locator);

                    for (WebElement element : elements) {

                        try {
                            if (element.isDisplayed()
                                    && element.isEnabled()) {
                                return element;
                            }

                        } catch (StaleElementReferenceException ignored) {
                            // Retry while the native dialog refreshes.
                        }
                    }
                }

                return null;
            });

            String selectedPermission = allowButton.getText();

            allowButton.click();

            // Verify that the permission dialog has disappeared.
            wait.until(webDriver -> {

                try {
                    return webDriver.findElements(allowWhileVisiting)
                            .isEmpty()
                            && webDriver.findElements(allowThisTime)
                            .isEmpty();

                } catch (StaleElementReferenceException e) {
                    return true;
                }
            });

            System.out.println(
                    "Chrome location permission granted: "
                            + selectedPermission
            );

        } catch (TimeoutException e) {

            throw new TimeoutException(
                    "Chrome location permission dialog was not found "
                            + "or could not be granted in NATIVE_APP context.",
                    e
            );

        } finally {

            // Restore the original browser context.
            if (originalContext != null
                    && !originalContext.equals("NATIVE_APP")
                    && contextDriver.getContextHandles().contains(originalContext)) {

                contextDriver.context(originalContext);

                System.out.println(
                        "Restored browser context: " + originalContext
                );
            }
        }
    }
    public void waitForAddressSaveButton() {

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement saveButton = wait.until(webDriver -> {

            List<WebElement> buttons =
                    webDriver.findElements(addressModalSaveButton);

            for (WebElement button : buttons) {

                try {
                    if (button.isDisplayed() && button.isEnabled()) {
                        return button;
                    }

                } catch (StaleElementReferenceException ignored) {
                    // Retry if Angular refreshes the modal.
                }
            }

            return null;
        });

        System.out.println(
                "Address modal SAVE button found. Enabled: "
                        + saveButton.isEnabled()
        );
    }
    public void waitForOccupationDescriptionToPopulate() {

        AppiumDriver driver = DriverManager.getDriver();

        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(d -> {

                    List<WebElement> elements =
                            d.findElements(occupationDescriptionInput);

                    for (WebElement element : elements) {

                        if (!element.isDisplayed()) {
                            continue;
                        }

                        String value = element.getDomProperty("value");

                        if (value != null && !value.trim().isEmpty()) {
                            return true;
                        }
                    }

                    return false;
                });

        System.out.println(
                "Occupation Description populated successfully."
        );
    }

    public String getOccupationCode() {
        return readOccupationFieldValue(
                WaitUtils.waitForVisibility(occupationCodeSearch)
        );
    }

    public String getTypeOfIndustry() {
        return readOccupationFieldValue(
                WaitUtils.waitForVisibility(typeOfIndustryValue)
        );
    }
    public void waitForOccupationDetailsToPopulate() {

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        By occupationCodeLabel =
                By.xpath("//*[normalize-space()='Occupation Code']");

        By industryLabel =
                By.xpath("//*[normalize-space()='Type of Industry']");

        By classificationLabel =
                By.xpath("//*[normalize-space()='Occupation Classification']");

        By descriptionLabel =
                By.xpath("//*[normalize-space()='Occupation Description']");

        // Wait for the Occupation Code section
        WebElement occupationSection =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                occupationCodeLabel
                        )
                );

        // Scroll the occupation section into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                occupationSection
        );

        // Wait for all occupation detail labels
        wait.until(ExpectedConditions.visibilityOfElementLocated(industryLabel));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                classificationLabel));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                descriptionLabel));

        // Wait until Confirm is enabled
        wait.until(ExpectedConditions.elementToBeClickable(
                occupationConfirmButton));

        System.out.println(
                "Occupation Details section is ready."
        );
    }
    private final By occupationReselectLink =
            By.xpath("//*[normalize-space()='RESELECT']");

    public String getOccupationClassification() {

        AppiumDriver driver = DriverManager.getDriver();

        WebElement element =
                WaitUtils.waitForVisibility(
                        occupationClassificationValue
                );

        String value = (String)
                ((JavascriptExecutor) driver).executeScript(
                        """
                        const el = arguments[0];
                        const rendered = el.querySelector(
                            '.nx-dropdown__rendered'
                        );
                        return rendered
                            ? rendered.innerText || rendered.textContent
                            : el.innerText || el.textContent;
                        """,
                        element
                );

        if (value == null || value.trim().isEmpty()) {
            value = element.getText();
        }

        return value == null ? "" :
                value.replaceAll("\\s+", " ").trim();
    }
    public String getOccupationDescription() {

        AppiumDriver driver = DriverManager.getDriver();

        WebElement description =
                new WebDriverWait(driver, Duration.ofSeconds(15))
                        .until(
                                ExpectedConditions.visibilityOfElementLocated(
                                        occupationDescriptionInput
                                )
                        );

        String value = description.getDomProperty("value");

        if (value == null || value.trim().isEmpty()) {

            value = (String) ((JavascriptExecutor) driver)
                    .executeScript(
                            "return arguments[0].value;",
                            description
                    );
        }

        value = value == null
                ? ""
                : value.replace('\u00A0', ' ')
                .replaceAll("\\s+", " ")
                .trim();

        System.out.println(
                "Occupation Description UI value: [" + value + "]"
        );

        return value;
    }



    /** Clicks Confirm only; navigation synchronization is handled by the next business step. */
    public void clickOccupationConfirm() {

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        // Prevent a duplicate Confirm click
        if (driver.findElements(occupationReselectLink)
                .stream()
                .anyMatch(WebElement::isDisplayed)) {

            System.out.println(
                    "Occupation already confirmed. Skipping duplicate click."
            );
            return;
        }

        WebElement confirmButton =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                occupationConfirmButton
                        )
                );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                confirmButton
        );

        confirmButton =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                occupationConfirmButton
                        )
                );

        confirmButton.click();

        // Wait until the application confirms the selection
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        occupationReselectLink
                )
        );

        System.out.println(
                "Occupation CONFIRM clicked successfully."
        );
    }
    private final By occupationClassificationValue =
            By.xpath(
                    "//*[normalize-space()='Occupation Classification']" +
                            "/following::nx-dropdown[1]"
            );
    /** Optional explicit wait for the later Coverage details screen. */
    public void waitForCoverageScreen() {
        WaitUtils.waitForVisibility(coverageScreenLocator);
    }
    private final By productIssuanceNewRadio =
            By.xpath("//label[normalize-space()='New' or .//*[normalize-space()='New']]");

    private final By productIssuanceRenewalRadio =
            By.xpath("//label[normalize-space()='Renewal' or .//*[normalize-space()='Renewal']]");
    private String normalizeOccupationText(String value) {

        if (value == null) {
            return "";
        }

        return value
                .toUpperCase(java.util.Locale.ROOT)
                .replaceAll("[^A-Z0-9]", "");
    }
    private final By occupationOptionCandidates =
            By.cssSelector(
                    "nx-dropdown-item, " +
                            ".nx-dropdown-results__option, " +
                            "[role='option'], " +
                            ".nx-dropdown__option, " +
                            "li"
            );
    private final By issuanceTypeNewRadio =
            By.xpath(
                    "//label[normalize-space()='New' " +
                            "or .//*[normalize-space()='New']]"
            );

    private final By issuanceTypeRenewalRadio =
            By.xpath(
                    "//label[normalize-space()='Renewal' " +
                            "or .//*[normalize-space()='Renewal']]"
            );
    public void selectIssuanceType(String issuanceType) {

        By locator;

        if ("NEW".equalsIgnoreCase(issuanceType.trim())) {
            locator = issuanceTypeNewRadio;

        } else if ("RENEWAL".equalsIgnoreCase(issuanceType.trim())) {
            locator = issuanceTypeRenewalRadio;

        } else {
            throw new IllegalArgumentException(
                    "Invalid Issuance Type from Excel: " + issuanceType
            );
        }

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement radioLabel =
                wait.until(ExpectedConditions.elementToBeClickable(locator));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                radioLabel
        );

        radioLabel =
                wait.until(ExpectedConditions.elementToBeClickable(locator));

        radioLabel.click();

        System.out.println(
                "Issuance Type selected: " + issuanceType
        );
    }
    private final By occupationDescriptionInput =
            By.xpath(
                    "//*[normalize-space()='Occupation Description']" +
                            "/following::textarea[1]"
            );
    public void waitForTypeOfIndustryToPopulate() {

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            wait.until(webDriver -> {

                List<WebElement> elements =
                        webDriver.findElements(typeOfIndustryValue);

                for (WebElement element : elements) {

                    if (!element.isDisplayed()) {
                        continue;
                    }

                    String value = (String)
                            ((JavascriptExecutor) webDriver)
                                    .executeScript(
                                            """
                                            const el = arguments[0];
                                            const rendered = el.querySelector(
                                                '.nx-dropdown__rendered'
                                            );
                                            return rendered
                                                ? (rendered.innerText || rendered.textContent)
                                                : (el.innerText || el.textContent);
                                            """,
                                            element
                                    );

                    if (value != null) {

                        value = value.trim()
                                .replaceAll("\\s+", " ");

                        if (!value.isEmpty()
                                && !value.equalsIgnoreCase("Select")
                                && !value.equalsIgnoreCase("Please Select")
                                && !value.equalsIgnoreCase("Type of Industry")) {

                            System.out.println(
                                    "Type of Industry populated: " + value
                            );

                            return true;
                        }
                    }
                }

                return false;
            });

        } catch (TimeoutException e) {

            throw new AssertionError(
                    "Type of Industry was not auto-populated "
                            + "after selecting Occupation Code. "
                            + "Please check the Allianz application mapping.",
                    e
            );
        }
    }

    public void selectDeclarationIssuanceType(String issuanceType) {

        selectDropdownOption(
                declarationIssuanceTypeDropdown,
                issuanceType
        );

        System.out.println(
                "Declaration Issuance Type selected: " + issuanceType
        );
    }

    public void selectProductIssuanceTypeRadio(String issuanceType) {

        By locator;

        if ("NEW".equalsIgnoreCase(issuanceType)) {
            locator = productIssuanceNewRadio;
        } else if ("RENEWAL".equalsIgnoreCase(issuanceType)) {
            locator = productIssuanceRenewalRadio;
        } else {
            throw new IllegalArgumentException(
                    "Invalid product issuance type: " + issuanceType
            );
        }

        WebElement option = WaitUtils.waitForClickability(locator);
        WaitUtils.clickUsingJavaScript(option);
    }

    //Coverage selection
    // Sub Occupation dropdown
    private final By subOccupationDropdown =
            By.xpath(
                    "//nx-formfield[.//*[normalize-space()='Sub Occupation']]" +
                            "//nx-dropdown[@role='combobox']"
            );

    // Interest Insured Code dropdown
    private final By interestInsuredCodeDropdown =
            By.xpath(
                    "//nx-formfield[.//*[normalize-space()='Interest Insured Code']]" +
                            "//nx-dropdown[@role='combobox']"
            );

    // Commercial Fire: Add / Remove links for optional coverage selections.
    private final By typeOfPerilExtraCoverHeading =
            By.xpath("//div[normalize-space()='Type of Peril / Extra Cover']");

    private final By addRemovePerilLink =
            By.xpath(
                    "//div[normalize-space()='Type of Peril / Extra Cover']" +
                            "/following-sibling::div//a[normalize-space()='Add / Remove']"
            );

    private final By addRemoveLoadingLink =
            By.xpath(
                    "//div[normalize-space()='Type of Loading']" +
                            "/following-sibling::div//a[normalize-space()='Add / Remove']"
            );

    private final By addRemoveDiscountLink =
            By.xpath(
                    "//div[normalize-space()='Type of Discount']" +
                            "/following-sibling::div//a[normalize-space()='Add / Remove']"
            );

    // Add / Remove popup controls. Confirmed against the live Allianz popup DOM.
    private final By coverageOptionTable =
            By.cssSelector("table.nx-table.modular-cov-extra-table");

    // Header is in THEAD; selectable options are rows in TBODY.
    private final By coverageOptionRows =
            By.cssSelector(
                    "table.nx-table.modular-cov-extra-table tbody > tr.nx-table-row"
            );

    // Allianz renders the Proceed caption inside a span, not as button text.
    private final By coverageProceedButton =
            By.xpath("//span[normalize-space()='Proceed']");

    private static final Pattern GROSS_PREMIUM_PATTERN =
            Pattern.compile(
                    "Gross\\s+Premium\\s*\\(RM\\)\\s*([0-9][0-9,]*(?:\\.[0-9]{1,2})?)",
                    Pattern.CASE_INSENSITIVE
            );

    // Sum Insured
    private final By interestInsuredSum =
            By.xpath(
                    "//nx-formfield[" +
                            ".//span[normalize-space()='Sum Insured (RM)']" +
                            "]//input[@appallowtwodecimalnumber and @appformatamount]"
            );
    public void selectSubOccupation(String value) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Sub Occupation is missing in Excel Column U."
            );
        }

        selectDropdownOption(
                subOccupationDropdown,
                value.trim()
        );
    }
    public void selectInterestInsuredCode(String value) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Interest Insured Code is missing in Excel Column V."
            );
        }

        selectDropdownOption(
                interestInsuredCodeDropdown,
                value.trim()
        );
    }
    // Commercial Fire - Sum Insured
    private final By commercialFireSumInsured =
            By.cssSelector(
                    "nx-formfield[nxlabel='Sum Insured (RM)'] " +
                            "input[formcontrolname='sumInsured']"
            );
    public void enterInterestInsuredSum(String value) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Sum Insured is missing in Excel Column W."
            );
        }

        String amount = value.replace(",", "").trim();

        if (!amount.matches("\\d+(\\.\\d{1,2})?")) {
            throw new IllegalArgumentException(
                    "Invalid Sum Insured from Excel: " + value
            );
        }

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        // Step 1: Check locator
        int count = driver.findElements(
                commercialFireSumInsured
        ).size();

        System.out.println(
                "Sum Insured elements found: " + count
        );

        // Step 2: Wait for visibility
        WebElement input =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                commercialFireSumInsured
                        )
                );

        // Step 3: Scroll into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                input
        );

        // Step 4: Enter Excel value
        input.click();
        input.clear();
        input.sendKeys(amount);
        input.sendKeys(Keys.TAB);

        // Step 5: Verify entered amount
        wait.until(d -> {

            try {
                WebElement currentInput =
                        d.findElement(commercialFireSumInsured);

                String actual =
                        currentInput.getDomProperty("value");

                if (actual == null || actual.trim().isEmpty()) {
                    return false;
                }

                BigDecimal actualAmount =
                        new BigDecimal(
                                actual.replace(",", "").trim()
                        );

                BigDecimal expectedAmount =
                        new BigDecimal(amount);

                return actualAmount.compareTo(expectedAmount) == 0;

            } catch (Exception e) {
                return false;
            }
        });

        String actualValue =
                driver.findElement(commercialFireSumInsured)
                        .getDomProperty("value");

        System.out.println(
                "Sum Insured entered and verified: " + actualValue
        );
    }
    public void debugLocationPermissionDialog() {

        AppiumDriver driver = DriverManager.getDriver();

        SupportsContextSwitching contextDriver =
                (SupportsContextSwitching) driver;

        String originalContext = contextDriver.getContext();

        try {

            Set<String> contexts = contextDriver.getContextHandles();

            System.out.println("Available contexts: " + contexts);

            if (!contexts.contains("NATIVE_APP")) {
                throw new IllegalStateException(
                        "NATIVE_APP context is unavailable: " + contexts
                );
            }

            contextDriver.context("NATIVE_APP");

            System.out.println("Current context: " + contextDriver.getContext());

            String pageSource = driver.getPageSource();

            System.out.println(
                    "\n========== LOCATION PERMISSION NATIVE DOM ==========\n"
                            + pageSource
                            + "\n========== END NATIVE DOM =========="
            );

        } finally {

            if (originalContext != null
                    && contextDriver.getContextHandles().contains(originalContext)) {

                contextDriver.context(originalContext);
            }
        }
    }

    public void captureAddressWebDomAfterPermission() {

        AppiumDriver driver = DriverManager.getDriver();

        SupportsContextSwitching contextDriver =
                (SupportsContextSwitching) driver;

        String originalContext = contextDriver.getContext();

        try {

            if (!"CHROMIUM".equals(originalContext)) {
                contextDriver.context("CHROMIUM");
            }

            JavascriptExecutor js = (JavascriptExecutor) driver;

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(20));

            wait.until(webDriver ->
                    "complete".equals(
                            js.executeScript("return document.readyState")
                    )
            );

            String currentUrl = driver.getCurrentUrl();

            String pageText = (String) js.executeScript(
                    "return document.body.innerText;"
            );

            String controls = (String) js.executeScript("""
            const elements = document.querySelectorAll(
                'button, input, a, [role="button"], ' +
                'nx-button, [type="submit"]'
            );

            return Array.from(elements).map((el, index) => {

                const rect = el.getBoundingClientRect();
                const style = window.getComputedStyle(el);

                const visible =
                    rect.width > 0 &&
                    rect.height > 0 &&
                    style.display !== 'none' &&
                    style.visibility !== 'hidden';

                return '\\nElement: ' + index +
                    '\\nTag: ' + el.tagName +
                    '\\nText: ' + (el.innerText || el.value || '').trim() +
                    '\\nType: ' + (el.getAttribute('type') || '') +
                    '\\nClass: ' + (el.className || '') +
                    '\\nID: ' + (el.id || '') +
                    '\\nVisible: ' + visible +
                    '\\nEnabled: ' + !el.disabled +
                    '\\nHTML: ' + el.outerHTML.substring(0, 1500);
            }).join('\\n-----------------------------');
        """);

            System.out.println(
                    "\\n========== ADDRESS PAGE URL ==========\\n"
                            + currentUrl
            );

            System.out.println(
                    "\\n========== ADDRESS PAGE TEXT ==========\\n"
                            + pageText
            );

            System.out.println(
                    "\\n========== ADDRESS PAGE CONTROLS ==========\\n"
                            + controls
            );
        } finally {

            if (originalContext != null
                    && !originalContext.equals(contextDriver.getContext())
                    && contextDriver.getContextHandles().contains(originalContext)) {

                contextDriver.context(originalContext);
            }
        }
    }

    public void debugSumInsuredDom() {

        AppiumDriver driver = DriverManager.getDriver();

        String diagnostic = (String)
                ((JavascriptExecutor) driver).executeScript(
                        """
                        const formFields =
                            Array.from(document.querySelectorAll('nx-formfield'));
                        const sumFields = formFields.filter(field =>
                            (field.innerText || field.textContent || '')
                                .toLowerCase()
                                .includes('sum insured')
                        );
                        const inputs =
                            Array.from(document.querySelectorAll('input'));
                        return JSON.stringify({
                            currentUrl: location.href,
                            pageTitle: document.title,
                            bodyContainsSumInsured:
                                (document.body.innerText || '')
                                    .toLowerCase()
                                    .includes('sum insured'),
                            iframeCount:
                                document.querySelectorAll('iframe').length,
                            sumInsuredFormFields:
                                sumFields.map(field => field.outerHTML),
                            allInputs:
                                inputs.map(input => ({
                                    outerHTML: input.outerHTML,
                                    parentFormField:
                                        input.closest('nx-formfield')?.outerHTML || null
                                }))
                        }, null, 2);
                        """
                );

        System.out.println(
                "========== LIVE SUM INSURED DOM ==========\n"
                        + diagnostic
                        + "\n==========================================="
        );
    }
    private void openAndSelectDropdownOption(
            By dropdownLocator,
            String expectedValue,
            String fieldName) {

        if (expectedValue == null || expectedValue.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " is empty in Excel."
            );
        }

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        String expected = normalizeDropdownText(expectedValue);

        // STEP 1: Wait for dropdown visibility
        WebElement dropdown =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                dropdownLocator
                        )
                );

        // STEP 2: Scroll dropdown into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                dropdown
        );

        // STEP 3: Wait until dropdown is clickable
        dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(dropdownLocator)
        );

        // STEP 4: Check whether the options popup is already open
        By optionsLocator = By.cssSelector(
                "div.cdk-overlay-pane nx-dropdown-item, " +
                        "div.cdk-overlay-pane nx-dropdown-option"
        );

        boolean optionsAlreadyVisible =
                driver.findElements(optionsLocator)
                        .stream()
                        .anyMatch(option -> {
                            try {
                                return option.isDisplayed();
                            } catch (StaleElementReferenceException e) {
                                return false;
                            }
                        });

        // STEP 5: Click dropdown to open options
        if (!optionsAlreadyVisible) {
            dropdown.click();
        }

        System.out.println(
                fieldName + " dropdown opened. Expected: " + expectedValue
        );

        // STEP 6: Wait for the exact Excel option
        WebElement matchingOption = wait.until(d -> {

            List<WebElement> options =
                    d.findElements(optionsLocator);

            for (WebElement option : options) {
                try {
                    if (!option.isDisplayed() || !option.isEnabled()) {
                        continue;
                    }

                    String actual =
                            normalizeDropdownText(option.getText());

                    if (actual.equalsIgnoreCase(expected)) {
                        return option;
                    }

                } catch (StaleElementReferenceException ignored) {
                    // Retry on the next explicit-wait poll.
                }
            }

            return null;
        });

        // STEP 7: Scroll matching option into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                matchingOption
        );

        // STEP 8: Click matching option
        try {
            matchingOption.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    matchingOption
            );
        }

        WaitUtils.waitForLoaderToDisappear();

        // STEP 9: Verify selected value in dropdown
        wait.until(d -> {

            try {
                WebElement selectedDropdown =
                        d.findElement(dropdownLocator);

                String actual = (String)
                        ((JavascriptExecutor) d).executeScript(
                                """
                                const el = arguments[0];
                                const rendered =
                                    el.querySelector('.nx-dropdown__rendered');
                                return rendered
                                    ? (rendered.innerText || rendered.textContent)
                                    : (el.innerText || el.textContent);
                                """,
                                selectedDropdown
                        );

                return normalizeDropdownText(actual)
                        .toLowerCase(Locale.ROOT)
                        .contains(expected.toLowerCase(Locale.ROOT));

            } catch (StaleElementReferenceException e) {
                return false;
            }
        });

        System.out.println(
                fieldName + " selected successfully: " + expectedValue
        );
    }
    // =========================================================
    // AGENT CODE - EXCEL-DRIVEN SELECTION
    // Locators confirmed against the live Allianz Angular DOM.
    // =========================================================

    private final By agentDropdownLocator =
            By.cssSelector(
                    "nx-dropdown[formcontrolname='agentCodeName'][role='combobox']"
            );

    private final By agentSearchInput =
            By.cssSelector("input.nx-dropdown__filter-input");

    // Click the parent nx-dropdown-item; its inner div is presentation only.
    private final By agentDropdownOptions =
            By.cssSelector("nx-dropdown-item[role='option']");

    private final By agentDropdownRenderedValue =
            By.cssSelector(
                    "nx-dropdown[formcontrolname='agentCodeName'] " +
                            ".nx-dropdown__rendered"
            );

    private final By agentValidationErrorLocator =
            By.xpath(
                    "//*[normalize-space()='Please select an agent code or name.']"
            );

    private String normalizeAgentText(String text) {

        if (text == null) {
            return "";
        }

        return text
                .replace('\u00A0', ' ')
                .replaceAll("[\\u200B-\\u200D\\uFEFF]", "")
                .replaceAll("\\s+", " ")
                .replaceAll("^[✓✔☑\\s]+", "")
                .trim();
    }

    private boolean isMatchingAgentCode(
            String uiOptionText,
            String excelAgentCode) {

        String actualText = normalizeAgentText(uiOptionText);
        String expectedCode = normalizeAgentText(excelAgentCode);

        if (actualText.equalsIgnoreCase(expectedCode)) {
            return true;
        }

        if (actualText.length() <= expectedCode.length()) {
            return false;
        }

        String actualCode = actualText.substring(0, expectedCode.length());
        String remainingText = actualText.substring(expectedCode.length());

        return actualCode.equalsIgnoreCase(expectedCode)
                && remainingText.matches("^[\\s\\-–—:|].*");
    }

    /**
     * Searches the Agent Code supplied by Excel and commits the matching
     * Angular dropdown option. The option text may include the agent name,
     * for example: "IP12191 - DMM ASSEMBLY SERVICES SDN BHD".
     *
     * The method succeeds only when the rendered dropdown value contains the
     * requested code, the dropdown is closed, and Angular marks the control
     * valid. No ENTER or ESC fallback is used because the option click itself
     * commits the selection in the confirmed application DOM.
     */
    public void selectAgentFromExcel(String expectedAgentCode) {

        if (expectedAgentCode == null || expectedAgentCode.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Agent Code is missing in Excel Column E."
            );
        }

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(25));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        String agentCode = normalizeAgentText(expectedAgentCode);

        System.out.println("Agent Code from Excel: [" + agentCode + "]");

        // -----------------------------------------------------
        // 1. Locate and open Agent Code dropdown
        // -----------------------------------------------------

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        agentDropdownLocator
                )
        );

        if (!"true".equalsIgnoreCase(
                dropdown.getAttribute("aria-expanded"))) {

            dropdown.click();
        }

        wait.until(webDriver -> {
            try {
                WebElement currentDropdown =
                        webDriver.findElement(agentDropdownLocator);

                return "true".equalsIgnoreCase(
                        currentDropdown.getAttribute("aria-expanded")
                );

            } catch (StaleElementReferenceException e) {
                return false;
            }
        });

        System.out.println("Agent Code dropdown opened.");

        // -----------------------------------------------------
        // 2. Search Agent Code from Excel
        // -----------------------------------------------------

        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        agentSearchInput
                )
        );

        searchInput.clear();
        searchInput.sendKeys(agentCode);

        System.out.println("Searching Agent Code: " + agentCode);

        // -----------------------------------------------------
        // 3. Find the matching NX dropdown option
        // -----------------------------------------------------

        WebElement matchingOption = wait.until(webDriver -> {

            List<WebElement> options =
                    webDriver.findElements(agentDropdownOptions);

            for (WebElement option : options) {

                try {
                    if (!option.isDisplayed() || !option.isEnabled()) {
                        continue;
                    }

                    String disabled =
                            option.getAttribute("aria-disabled");

                    if ("true".equalsIgnoreCase(disabled)) {
                        continue;
                    }

                    String optionText = (String)
                            ((JavascriptExecutor) webDriver).executeScript(
                                    "return arguments[0].innerText || " +
                                            "arguments[0].textContent || '';",
                                    option
                            );

                    optionText = normalizeAgentText(optionText);

                    System.out.println(
                            "Available Agent option: [" + optionText + "]"
                    );

                    if (isMatchingAgentCode(optionText, agentCode)) {
                        return option;
                    }

                } catch (StaleElementReferenceException ignored) {
                    // Angular refreshed the dropdown. Retry.
                }
            }

            return null;
        });

        System.out.println("Matching Agent Code option found.");

        // -----------------------------------------------------
        // 4. Focus the actual NX dropdown option
        // -----------------------------------------------------

        js.executeScript(
                "arguments[0].scrollIntoView({" +
                        "block:'center'," +
                        "inline:'nearest'" +
                        "});" +
                        "arguments[0].focus();",
                matchingOption
        );

        // Confirm that the option received keyboard focus.
        Boolean optionFocused = wait.until(webDriver -> {

            try {
                return Boolean.TRUE.equals(
                        ((JavascriptExecutor) webDriver).executeScript(
                                "return document.activeElement === arguments[0];",
                                matchingOption
                        )
                );

            } catch (StaleElementReferenceException e) {
                return false;
            }
        });

        if (!optionFocused) {
            throw new TimeoutException(
                    "Agent Code option could not receive keyboard focus. "
                            + "Expected Agent Code: " + agentCode
            );
        }

        System.out.println("Agent Code option focused successfully.");

        // -----------------------------------------------------
        // 5. Commit selection using ENTER
        // -----------------------------------------------------

        matchingOption.sendKeys(Keys.ENTER);

        System.out.println(
                "ENTER sent to matching NX dropdown option. "
                        + "Waiting for Angular selection..."
        );

        // -----------------------------------------------------
        // 6. Verify Angular committed the selected Agent Code
        // -----------------------------------------------------

        String selectedAgent;

        try {

            selectedAgent = wait.until(webDriver -> {

                try {
                    WebElement currentDropdown =
                            webDriver.findElement(agentDropdownLocator);

                    WebElement renderedElement =
                            currentDropdown.findElement(
                                    By.cssSelector(".nx-dropdown__rendered")
                            );

                    String renderedText = (String)
                            ((JavascriptExecutor) webDriver).executeScript(
                                    "return arguments[0].innerText || " +
                                            "arguments[0].textContent || '';",
                                    renderedElement
                            );

                    renderedText = normalizeAgentText(renderedText);

                    String expanded =
                            currentDropdown.getAttribute("aria-expanded");

                    String classes =
                            currentDropdown.getAttribute("class");

                    boolean correctAgent =
                            isMatchingAgentCode(renderedText, agentCode);

                    boolean dropdownClosed =
                            "false".equalsIgnoreCase(expanded);

                    boolean angularValid =
                            classes != null
                                    && classes.matches(".*\\bng-valid\\b.*");

                    boolean validationErrorVisible =
                            webDriver.findElements(
                                    agentValidationErrorLocator
                            ).stream().anyMatch(element -> {

                                try {
                                    return element.isDisplayed();

                                } catch (StaleElementReferenceException e) {
                                    return false;
                                }
                            });

                    System.out.println(
                            "Rendered Agent Code value: [" + renderedText + "]"
                    );

                    System.out.println(
                            "Agent dropdown expanded: " + expanded
                    );

                    System.out.println(
                            "Agent control Angular-valid: " + angularValid
                    );

                    if (correctAgent
                            && dropdownClosed
                            && angularValid
                            && !validationErrorVisible) {

                        return renderedText;
                    }

                    return null;

                } catch (StaleElementReferenceException e) {
                    return null;
                }
            });

        } catch (TimeoutException e) {

            // -------------------------------------------------
            // 7. Capture diagnostics if selection was not committed
            // -------------------------------------------------

            String dropdownHtml = "<unavailable>";
            String controlClasses = "<unavailable>";
            String renderedValue = "<unavailable>";
            String validationMessage = "<none>";

            try {

                WebElement currentDropdown =
                        driver.findElement(agentDropdownLocator);

                controlClasses =
                        String.valueOf(currentDropdown.getAttribute("class"));

                // outerHTML is a JavaScript DOM property, not an HTML attribute.
                dropdownHtml = (String) js.executeScript(
                        "return arguments[0].outerHTML;",
                        currentDropdown
                );

                WebElement rendered =
                        currentDropdown.findElement(
                                By.cssSelector(".nx-dropdown__rendered")
                        );

                renderedValue = normalizeAgentText(
                        (String) js.executeScript(
                                "return arguments[0].innerText || " +
                                        "arguments[0].textContent || '';",
                                rendered
                        )
                );
            } catch (Exception diagnosticException) {

                dropdownHtml = "Diagnostic capture failed: "
                        + diagnosticException.getMessage();
            }

            try {

                List<WebElement> errors =
                        driver.findElements(agentValidationErrorLocator);

                for (WebElement error : errors) {

                    if (error.isDisplayed()) {
                        validationMessage = error.getText();
                        break;
                    }
                }

            } catch (Exception ignored) {
                // Keep default validation message.
            }

            throw new TimeoutException(
                    "Agent Code selection was not committed."
                            + " Expected code=[" + agentCode + "]"
                            + ", rendered value=[" + renderedValue + "]"
                            + ", classes=[" + controlClasses + "]"
                            + ", validation=[" + validationMessage + "]"
                            + ", dropdown DOM=[" + dropdownHtml + "]",
                    e
            );
        }

        // -----------------------------------------------------
        // 8. Report successful selection
        // -----------------------------------------------------

        System.out.println(
                "Agent Code committed successfully: " + selectedAgent
        );
    }

    public void collapseCommercialFirePanel() {

        AppiumDriver driver = DriverManager.getDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        List<WebElement> subOccupationElements =
                driver.findElements(subOccupationDropdown);

        boolean panelExpanded = subOccupationElements.stream()
                .anyMatch(element -> {
                    try {
                        return element.isDisplayed();
                    } catch (StaleElementReferenceException e) {
                        return false;
                    }
                });

        if (!panelExpanded) {

            System.out.println(
                    "Commercial Fire panel is already collapsed."
            );
            return;
        }

        List<WebElement> icons =
                driver.findElements(commercialFireCollapseIcon);

        if (!icons.isEmpty() && icons.get(0).isDisplayed()) {

            WebElement collapseIcon = icons.get(0);

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    collapseIcon
            );

            WaitUtils.clickUsingJavaScript(collapseIcon);

        } else {

            // Fallback: click the outer panel header
            WebElement header =
                    WaitUtils.waitForClickability(
                            commercialFirePanelHeader
                    );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    header
            );

            header.click();
        }

        // Verify that the inner panel content is no longer displayed
        wait.until(d ->
                d.findElements(subOccupationDropdown)
                        .stream()
                        .noneMatch(element -> {
                            try {
                                return element.isDisplayed();
                            } catch (StaleElementReferenceException e) {
                                return false;
                            }
                        })
        );

        System.out.println(
                "Commercial Fire panel collapsed successfully."
        );
    }

    // =========================================================
    // COMMERCIAL FIRE - PREMIUM, PERIL, LOADING AND DISCOUNT
    // =========================================================

    /**
     * Moves focus away from Sum Insured so Angular can process the blur/change,
     * then waits until the Commercial Fire Gross Premium is stable.
     */
    public String clickOutsideSumInsuredAndCapturePremium() {

        AppiumDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Read the value as a String inside the wait. Do not return or retain
        // a WebElement: Angular may replace the input during value formatting.
        String amountBeforeBlur = wait.until(webDriver -> {
            try {
                Object value = ((JavascriptExecutor) webDriver).executeScript(
                        "const selector = arguments[0];"
                                + "const input = document.querySelector(selector);"
                                + "return input && input.value ? input.value.trim() : null;",
                        "nx-formfield[nxlabel='Sum Insured (RM)'] "
                                + "input[formcontrolname='sumInsured']"
                );

                if (value instanceof String text && !text.isBlank()) {
                    return text;
                }
            } catch (StaleElementReferenceException ignored) {
                // Retry if Angular replaces the Sum Insured input.
            }
            return null;
        });

        System.out.println("Sum Insured value before blur: " + amountBeforeBlur);

        /*
         * Move focus outside the input and click the Peril heading in one
         * browser-side operation. No Selenium WebElement is retained across
         * Angular's blur/change re-render.
         */
        String blurResult = (String) js.executeScript(
                """
                const active = document.activeElement;
                if (active && active !== document.body && typeof active.blur === 'function') {
                    active.blur();
                }

                const normalize = value => (value || '').replace(/\\s+/g, ' ').trim();
                const target = Array.from(
                    document.querySelectorAll('.c__coverage-block-heading, div')
                ).find(element =>
                    element.getClientRects().length > 0 &&
                    normalize(element.innerText || element.textContent) ===
                        'Type of Peril / Extra Cover'
                );

                if (target) {
                    target.scrollIntoView({block: 'center', inline: 'nearest'});
                    target.click();
                    return 'Blurred Sum Insured and clicked Type of Peril / Extra Cover';
                }

                document.body.click();
                return 'Blurred Sum Insured and clicked document body; Peril heading not found';
                """
        );

        System.out.println("Outside-click action: " + blurResult);

        // The UI may replace the entire Commercial Fire card after blur.
        // Premium is therefore read fresh from the DOM using JavaScript.
        WaitUtils.waitForLoaderToDisappear();
        String premium = waitForStableCommercialFirePremium();

        System.out.println(
                "Commercial Fire Gross Premium after Sum Insured: RM " + premium
        );
        return premium;
    }

    /** Reads the current Commercial Fire Gross Premium once it is available. */
    public String getCommercialFireGrossPremium() {
        return waitForStableCommercialFirePremium();
    }

    /** Waits for the final premium after Peril, Loading and Discount selections. */
    public String captureFinalCommercialFirePremium() {
        WaitUtils.waitForLoaderToDisappear();
        String premium = waitForStableCommercialFirePremium();
        System.out.println(
                "Final Commercial Fire Gross Premium: RM " + premium
        );
        return premium;
    }

    private String waitForStableCommercialFirePremium() {

        AppiumDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        String[] previousValue = {null};
        int[] stablePolls = {0};

        return wait.until(webDriver -> {
            String currentValue = readCommercialFireGrossPremium(webDriver);

            if (currentValue == null || currentValue.isBlank()) {
                return null;
            }

            if (currentValue.equals(previousValue[0])) {
                stablePolls[0]++;
            } else {
                previousValue[0] = currentValue;
                stablePolls[0] = 0;
            }

            // Require the same premium in three consecutive polling cycles.
            return stablePolls[0] >= 2 ? currentValue : null;
        });
    }

    private String readCommercialFireGrossPremium(WebDriver driver) {

        String cardText = (String) ((JavascriptExecutor) driver).executeScript(
                """
                const selectors = ['.c__coverage-block', 'nx-expansion-panel'];
                for (const selector of selectors) {
                    const cards = Array.from(document.querySelectorAll(selector));
                    const card = cards.find(element => {
                        const text = element.innerText || element.textContent || '';
                        return /Commercial\\s+Fire\\s*:\\s*Fire/i.test(text);
                    });
                    if (card) {
                        return card.innerText || card.textContent || '';
                    }
                }
                return '';
                """
        );

        if (cardText == null || cardText.isBlank()) {
            return null;
        }

        Matcher matcher = GROSS_PREMIUM_PATTERN.matcher(
                cardText.replace('\u00A0', ' ')
        );

        if (!matcher.find()) {
            return null;
        }

        try {
            return new BigDecimal(matcher.group(1).replace(",", ""))
                    .setScale(2, java.math.RoundingMode.HALF_UP)
                    .toPlainString();
        } catch (NumberFormatException e) {
            throw new IllegalStateException(
                    "Unable to parse Commercial Fire Gross Premium from UI: "
                            + matcher.group(1),
                    e
            );
        }
    }

    /**
     * Selects exact cover codes supplied in Excel. Values are separated by
     * semicolons (for example NRP.01;NRP.02). The popup DOM is the Allianz
     * NX table: Cover Code is in td[2], and the checkbox label is in td[1].
     */
    private void selectCoverageOptionsFromExcel(
            By addRemoveLink,
            String excelValues,
            String categoryName) {

        List<String> requestedCodes = parseCoverageOptionCodes(excelValues);
        if (requestedCodes.isEmpty()) {
            System.out.println(
                    categoryName + " skipped: Excel contains blank/NA."
            );
            return;
        }

        AppiumDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WaitUtils.waitForLoaderToDisappear();

        WebElement addRemoveButton = wait.until(
                ExpectedConditions.elementToBeClickable(addRemoveLink)
        );
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                addRemoveButton
        );
        // Use the link's click handler; the popup is rendered asynchronously.
        js.executeScript("arguments[0].click();", addRemoveButton);

        // Wait for the popup table and its body rows to be attached. Do not
        // gate this on WebElement.isDisplayed(): this was the previous timeout.
        wait.until(webDriver -> {
            try {
                List<WebElement> tables = webDriver.findElements(coverageOptionTable);
                if (tables.isEmpty()) {
                    return false;
                }
                for (WebElement table : tables) {
                    if (!table.findElements(
                            By.cssSelector("tbody > tr.nx-table-row")
                    ).isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (StaleElementReferenceException e) {
                return false;
            }
        });

        System.out.println(
                categoryName + " popup opened. Excel codes: " + requestedCodes
        );

        for (String requestedCode : requestedCodes) {

            WebElement matchingRow;
            try {
                matchingRow = wait.until(
                        webDriver -> findCoverageOptionRow(webDriver, requestedCode)
                );
            } catch (TimeoutException e) {
                throw new TimeoutException(
                        categoryName + " option code [" + requestedCode
                                + "] from Excel was not found in the popup. "
                                + "Available code/description rows: "
                                + getVisibleCoveragePopupValues(driver),
                        e
                );
            }

            By checkboxInputLocator = By.cssSelector(
                    "td:first-child nx-checkbox input.nx-checkbox__input[type='checkbox']"
            );
            By checkboxLabelLocator = By.cssSelector(
                    "td:first-child nx-checkbox label.nx-checkbox__label"
            );

            List<WebElement> checkboxInputs =
                    matchingRow.findElements(checkboxInputLocator);
            if (checkboxInputs.isEmpty()) {
                throw new IllegalStateException(
                        "Checkbox input was not found in the first column for "
                                + categoryName + " option [" + requestedCode + "]."
                );
            }

            if (!checkboxInputs.get(0).isSelected()) {
                WebElement checkboxLabel =
                        matchingRow.findElement(checkboxLabelLocator);

                js.executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        checkboxLabel
                );

                try {
                    checkboxLabel.click();
                } catch (ElementClickInterceptedException e) {
                    // Label is the accessible clickable surface for nx-checkbox.
                    js.executeScript("arguments[0].click();", checkboxLabel);
                }

                // Re-find the row after Angular updates the checkbox state.
                wait.until(webDriver -> {
                    WebElement refreshedRow =
                            findCoverageOptionRow(webDriver, requestedCode);
                    if (refreshedRow == null) {
                        return false;
                    }
                    List<WebElement> refreshedInputs =
                            refreshedRow.findElements(checkboxInputLocator);
                    return !refreshedInputs.isEmpty()
                            && refreshedInputs.get(0).isSelected();
                });
            }

            // Read description from the third cell for clear execution evidence.
            WebElement refreshedRow = findCoverageOptionRow(driver, requestedCode);
            String description = "";
            if (refreshedRow != null) {
                List<WebElement> cells =
                        refreshedRow.findElements(By.cssSelector("td"));
                if (cells.size() >= 3) {
                    description = normalizeDropdownText(cells.get(2).getText());
                }
            }

            String selectionMessage = categoryName + " selected from Excel: "
                    + requestedCode
                    + (description.isEmpty() ? "" : " - " + description);
            System.out.println(selectionMessage);
        }

        WebElement proceedCaption = wait.until(
                ExpectedConditions.presenceOfElementLocated(coverageProceedButton)
        );
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                proceedCaption
        );
        js.executeScript("arguments[0].click();", proceedCaption);

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(coverageOptionTable)
        );
        WaitUtils.waitForLoaderToDisappear();

        System.out.println(
                categoryName + " selection submitted: " + requestedCodes
        );
    }

    private List<String> parseCoverageOptionCodes(String excelValues) {

        if (excelValues == null || excelValues.trim().isEmpty()
                || excelValues.trim().equalsIgnoreCase("NA")
                || excelValues.trim().equalsIgnoreCase("N/A")) {
            return List.of();
        }

        Set<String> uniqueCodes = new LinkedHashSet<>();
        for (String token : excelValues.split("[;\\r\\n]")) {
            String code = normalizeCoverageOptionCode(token);
            if (!code.isEmpty()
                    && !code.equalsIgnoreCase("NA")
                    && !code.equalsIgnoreCase("N/A")) {
                uniqueCodes.add(code);
            }
        }
        return new ArrayList<>(uniqueCodes);
    }

    /** Allows Excel to contain either a code alone or "CODE - Description". */
    private String normalizeCoverageOptionCode(String value) {

        String code = normalizeDropdownText(value);
        if (code.isEmpty()) {
            return "";
        }

        int featureSuffix = code.toUpperCase(Locale.ROOT).indexOf("-FEA");
        if (featureSuffix > 0) {
            code = code.substring(0, featureSuffix).trim();
        }

        int codeDescriptionSeparator = code.indexOf(" - ");
        if (codeDescriptionSeparator > 0) {
            code = code.substring(0, codeDescriptionSeparator).trim();
        }

        return code;
    }

    /**
     * Locates a popup row by the exact Cover Code in the second table cell.
     * The first cell contains the nx-checkbox; the third contains description.
     */
    private WebElement findCoverageOptionRow(WebDriver driver, String optionCode) {

        for (WebElement row : driver.findElements(coverageOptionRows)) {
            try {
                List<WebElement> cells =
                        row.findElements(By.cssSelector("td"));
                if (cells.size() < 3) {
                    continue;
                }

                String actualCode =
                        normalizeDropdownText(cells.get(1).getText());

                if (actualCode.equalsIgnoreCase(optionCode)) {
                    return row;
                }
            } catch (StaleElementReferenceException ignored) {
                // Angular can refresh row state immediately after a selection.
            }
        }
        return null;
    }

    private List<String> getVisibleCoveragePopupValues(WebDriver driver) {

        List<String> values = new ArrayList<>();
        for (WebElement row : driver.findElements(coverageOptionRows)) {
            try {
                if (!row.isDisplayed()) {
                    continue;
                }
                List<WebElement> cells = row.findElements(By.cssSelector("td"));
                List<String> cellValues = new ArrayList<>();
                for (WebElement cell : cells) {
                    String text = normalizeDropdownText(cell.getText());
                    if (!text.isEmpty()) {
                        cellValues.add(text);
                    }
                }
                if (!cellValues.isEmpty()) {
                    values.add(String.join(" | ", cellValues));
                }
            } catch (StaleElementReferenceException ignored) {
                // Skip rows refreshed while diagnostic values are collected.
            }
        }
        return values;
    }

    public void selectPerilsFromExcel(String excelValues) {
        selectCoverageOptionsFromExcel(
                addRemovePerilLink,
                excelValues,
                "Peril / Extra Cover"
        );
    }

    public void selectLoadingFromExcel(String excelValues) {
        selectCoverageOptionsFromExcel(
                addRemoveLoadingLink,
                excelValues,
                "Loading"
        );
    }

    public void selectDiscountFromExcel(String excelValues) {
        selectCoverageOptionsFromExcel(
                addRemoveDiscountLink,
                excelValues,
                "Discount"
        );
    }
}
