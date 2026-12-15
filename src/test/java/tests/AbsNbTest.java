package tests;

import drivers.DriverManager;
import listeners.ExtentTestManagerListener;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.ABS_Flow_Page;
import utils.ExcelUtility;
import utils.ExtentStep;

@Listeners(ExtentTestManagerListener.class)
public class AbsNbTest extends BaseTest {

    private static final String EXCEL_PATH =
            "src/test/resources/testdata/testdata.xlsx";
    private static final String SHEET_NAME = "loginData";

    private ABS_Flow_Page absPage;

    // Excel test data
    private String username;
    private String password;
    private String expectedResult;
    private String secretAnswer;
    private String agentCode;
    private String registrationNumber;
    private String latitude;
    private String longitude;
    private String constructionWallOptionIndex;
    private String constructionRoof;
    private String buildingStorey;
    private String basementLevel;
    private String lowestLevelOccupancy;
    private String yearOfConstruction;
    private String yearUnknown;
    private String shedExtension;
    private String occupationCode;
    private String typeOfIndustry;
    private String occupationClassification;
    private String occupationDescription;

    private String subOccupation;
    private String interestInsuredCode;
    private String sumInsured;
    private String perils;
    private String loading;
    private String discount;

    /**
     * Returns a trimmed Excel cell value, or an empty string if absent.
     */
    private String cellValue(Object[] row, int columnIndex) {
        if (row == null || columnIndex >= row.length || row[columnIndex] == null) {
            return "";
        }
        return row[columnIndex].toString().trim();
    }

    /**
     * Handles Excel numeric values such as 1 and 1.0 for an option index.
     */
    private int parseOptionIndex(String value, String fieldName) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " option is empty in Excel. Enter a positive whole number, for example 1."
            );
        }

        try {
            double number = Double.parseDouble(value.trim());

            if (number < 1 || number != Math.floor(number)) {
                throw new IllegalArgumentException(
                        "Invalid " + fieldName + " option in Excel: " + value
                                + ". Enter a positive whole number, for example 1."
                );
            }

            return (int) number;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Invalid " + fieldName + " option in Excel: " + value
                            + ". Enter a positive whole number, for example 1.",
                    e
            );
        }
    }

    /**
     * Compares auto-populated UI values with Excel without case sensitivity.
     */
    private void assertAutoPopulatedValue(
            String fieldName,
            String expectedValue,
            String actualValue) {

        Assert.assertFalse(
                expectedValue == null || expectedValue.trim().isEmpty(),
                "Expected " + fieldName + " is missing in Excel."
        );

        Assert.assertFalse(
                actualValue == null || actualValue.trim().isEmpty(),
                fieldName + " was not auto-populated in UI."
        );

        String expected = expectedValue
                .replace('\u00A0', ' ')
                .replaceAll("\\s+", " ")
                .trim();

        String actual = actualValue
                .replace('\u00A0', ' ')
                .replaceAll("\\s+", " ")
                .trim();

        Assert.assertEquals(
                actual.toLowerCase(),
                expected.toLowerCase(),
                fieldName + " mismatch. Expected: "
                        + expected + ", Actual: " + actual
        );
    }

    // BaseTest starts the driver before this method; login reuses that session.
    @BeforeMethod
    public void login() {
        Object[][] loginData = ExcelUtility.getExcelData(EXCEL_PATH, SHEET_NAME);
        boolean loginDataFound = false;

        for (Object[] data : loginData) {
            String rowExpectedResult = cellValue(data, 2);
            if (!"SUCCESS".equalsIgnoreCase(rowExpectedResult)) {
                continue;
            }

            username = cellValue(data, 0);
            password = cellValue(data, 1);
            expectedResult = rowExpectedResult;
            secretAnswer = cellValue(data, 3);
            agentCode = cellValue(data, 4);

            Assert.assertFalse(
                    agentCode == null || agentCode.trim().isEmpty(),
                    "Agent Code is missing in Excel Column E."
            );

            agentCode = agentCode.trim();      // Column E
            registrationNumber = cellValue(data, 5);        // Column F
            latitude = cellValue(data, 6);                   // Column G
            longitude = cellValue(data, 7);                  // Column H
            constructionWallOptionIndex = cellValue(data, 8); // Column I: Construction Wall option index
            constructionRoof = cellValue(data, 9);           // Column J
            buildingStorey = cellValue(data, 10);             // Column K
            basementLevel = cellValue(data, 11);              // Column L
            lowestLevelOccupancy = cellValue(data, 12);       // Column M
            yearOfConstruction = cellValue(data, 13);         // Column N
            yearUnknown = cellValue(data, 14);                 // Column O
            shedExtension = cellValue(data, 15);               // Column P
            occupationCode = cellValue(data, 16);
            typeOfIndustry = cellValue(data, 17);
            occupationClassification = cellValue(data, 18);
            occupationDescription = cellValue(data, 19);
            subOccupation = cellValue(data, 20);       // Column U
            interestInsuredCode = cellValue(data, 21); // Column V
            sumInsured = cellValue(data, 22);
            perils = cellValue(data, 23);               // Column X - semicolon-separated option codes
            loading = cellValue(data, 24);              // Column Y - semicolon-separated option codes
            discount = cellValue(data, 25);             // Column Z - semicolon-separated option codes
            Assert.assertFalse(username.isEmpty(), "Username is empty in Excel.");
            Assert.assertFalse(password.isEmpty(), "Password is empty in Excel.");
            Assert.assertFalse(
                    subOccupation.isEmpty(),
                    "Sub Occupation is missing in Excel Column U."
            );

            Assert.assertFalse(
                    interestInsuredCode.isEmpty(),
                    "Interest Insured Code is missing in Excel Column V."
            );

            Assert.assertFalse(
                    sumInsured.isEmpty(),
                    "Sum Insured is missing in Excel Column W."
            );
            Assert.assertFalse(
                    perils.isEmpty(),
                    "Perils is missing in Excel Column X. Enter option codes separated by ';' or NA."
            );
            Assert.assertFalse(
                    loading.isEmpty(),
                    "Loading is missing in Excel Column Y. Enter option codes separated by ';' or NA."
            );
            Assert.assertFalse(
                    discount.isEmpty(),
                    "Discount is missing in Excel Column Z. Enter option codes separated by ';' or NA."
            );
            super.login(username, password, expectedResult, secretAnswer);
            loginDataFound = true;
            break;
        }

        Assert.assertTrue(
                loginDataFound,
                "No SUCCESS login test data found in '" + SHEET_NAME + "' sheet."
        );
    }

    @Test
    public void absNBTest() {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        System.out.println("URL before ABS flow: " + currentUrl);
        Assert.assertTrue(
                currentUrl != null && currentUrl.contains("/home"),
                "Login did not complete. Current URL: " + currentUrl
        );

        absPage = new ABS_Flow_Page();
        absPage.closeSystemErrorPopupIfPresent();

        // Menu and Non-Motor Issuance
        absPage.clickMenuBar();
        ExtentStep.pass("Menu bar clicked");

        absPage.clickPolicyMenu();
        ExtentStep.pass("Policy Management opened");

        absPage.selectNonMotorIssuance();
        ExtentStep.pass("Non Motor selected - Issuance");

        // =====================================================
// AGENT CODE
// =====================================================

        if (absPage.isAgentCodePageDisplayed()) {

            ExtentStep.pass("Agent Code & Product Selection page displayed");

            if (absPage.isAgentCodePageDisplayed()) {

                ExtentStep.pass(
                        "Agent Code & Product Selection page displayed"
                );

                // Validate Agent Code from Excel Column E
                if (agentCode == null || agentCode.trim().isEmpty()) {
                    throw new IllegalArgumentException(
                            "Agent Code is missing in Excel Column E."
                    );
                }

                // Open Agent Code dropdown
                absPage.clickAgentCodeDropdown();

                ExtentStep.pass(
                        "Agent Code dropdown opened"
                );

                // Search and select actual Agent Code from Excel
                absPage.selectAgentFromExcel(agentCode);

                ExtentStep.pass(
                        "Agent Code selected from Excel: " + agentCode
                );

            }

        } else {
            ExtentStep.pass("Agent Code page not displayed - skipped");
        }

        absPage.clickNextButton();
        ExtentStep.pass("Policy Product Selection page opened");
// =====================================================
// POLICY PRODUCT
// =====================================================

        absPage.clickPolicyProductDropdown();
        ExtentStep.pass("Policy Product dropdown opened");

        absPage.selectPolicyProduct();
        ExtentStep.pass("Allianz Business Shield selected");


// =====================================================
// ISSUANCE TYPE
// =====================================================
        absPage.selectProductIssuanceTypeRadio("NEW");

        ExtentStep.pass(
                "Product Issuance Type NEW selected."
        );


// =====================================================
// NEXT TO DECLARATION
// =====================================================

        absPage.clickNextButton();
        ExtentStep.pass(
                "Agent Code & Product Selection NEXT clicked"
        );

// The test should now be on Declaration & Issuance Information.
        // =====================================================
// DECLARATION & ISSUANCE INFORMATION
// =====================================================

// Step 1: Accept the declaration checkbox
        absPage.selectDeclarationStep1();
        ExtentStep.pass("PDPA Declaration checkbox selected.");

// Step 2: First question - Softcopy documents via email
        absPage.selectDeclarationQuestion1();
        ExtentStep.pass("Softcopy documents consent: YES selected.");

// Step 3: Second question - e-Invoice
        absPage.selectDeclarationQuestion2();
        ExtentStep.pass("e-Invoice consent: NO selected.");

// Step 4: Third question - Marketing consent
        absPage.selectDeclarationQuestion3();
        ExtentStep.pass("Marketing consent: YES selected.");

// Declaration page Issuance Type dropdown
        absPage.selectDeclarationIssuanceType("NEW");

        ExtentStep.pass(
                "Declaration Issuance Type NEW selected."
        );

// Step 6: Continue only after the dropdown is closed
        absPage.clickNextButton();
        ExtentStep.pass("Declaration NEXT clicked.");

        // Customer Partner
        absPage.selectIdType();
        ExtentStep.pass("ID Type dropdown opened");

        absPage.selectBusinessRegistrationNo();
        ExtentStep.pass("Business Registration No. selected");

        Assert.assertFalse(
                registrationNumber.isEmpty(),
                "Business Registration Number is empty in Excel test data (Column F)."
        );
        absPage.enterBusinessRegistrationNumber(registrationNumber);
        ExtentStep.pass("Business Registration Number entered");

        absPage.clickCustomerPartnerSearch();
        ExtentStep.pass("Customer Partner search completed");

        absPage.clickNextButton();
        ExtentStep.pass("Agent moved to Situation of Risk page");

        // Search Address - latitude/longitude
        absPage.clickSearchAddressIcon();
        ExtentStep.pass("Search Address popup opened");

        absPage.clickSearchMode();
        ExtentStep.pass("Search mode selected: By Latitude/Longitude");

        Assert.assertFalse(latitude.isEmpty(), "Latitude is empty in Excel test data (Column G).");
        Assert.assertFalse(longitude.isEmpty(), "Longitude is empty in Excel test data (Column H).");
        System.out.println("Excel Latitude  = [" + latitude + "]");
        System.out.println("Excel Longitude = [" + longitude + "]");

        // Enter Latitude
        absPage.enterLatitude(latitude);
        ExtentStep.pass("Latitude entered: " + latitude);

// Enter Longitude
        absPage.enterLongitude(longitude);
        ExtentStep.pass("Longitude entered: " + longitude);

// Click Search Address
        absPage.clickSearchAddress();
        ExtentStep.pass("Search Address clicked.");
        //absPage.debugLocationPermissionDialog();
// Handle Android Chrome location permission
        absPage.handleLocationPermission();
        absPage.captureAddressWebDomAfterPermission();
// Continue after permission popup is dismissed
        absPage.waitForAddressSaveButton();

        ExtentStep.pass("Address search results displayed.");

// Save address
        absPage.clickSaveButton();
        ExtentStep.pass("Address saved successfully.");

        // Construction details
       /* Assert.assertFalse(
                constructionWallOptionIndex.isEmpty(),
                "Construction Wall option index is empty in Excel (Column I). Enter 1 for the first option."
        );
        Assert.assertFalse(constructionRoof.isEmpty(), "Construction Roof is empty in Excel (Column J).");
        Assert.assertFalse(buildingStorey.isEmpty(), "Building Storey is empty in Excel (Column K).");
        Assert.assertFalse(basementLevel.isEmpty(), "Basement Level is empty in Excel (Column L).");
        Assert.assertFalse(lowestLevelOccupancy.isEmpty(), "Lowest Level Occupancy is empty in Excel (Column M).");
        Assert.assertFalse(yearUnknown.isEmpty(), "Year Unknown is empty in Excel (Column O).");
        Assert.assertFalse(shedExtension.isEmpty(), "Shed Extension is empty in Excel (Column P).");
*/
        int constructionWallOption = parseOptionIndex(
                constructionWallOptionIndex, "Construction Wall"
        );
        absPage.selectConstructionWallByIndex(constructionWallOption);
        ExtentStep.pass("Construction Wall option selected: " + constructionWallOption);

        absPage.selectConstructionRoof(constructionRoof);
        ExtentStep.pass("Construction Roof selected: " + constructionRoof);

        absPage.enterBuildingStorey(buildingStorey);
        ExtentStep.pass("Building Storey entered: " + buildingStorey);

        absPage.selectBasementLevel(basementLevel);
        ExtentStep.pass("Basement Level selected: " + basementLevel);

        absPage.selectLowestLevelOccupancy(lowestLevelOccupancy);
        ExtentStep.pass("Lowest Level Occupancy selected: " + lowestLevelOccupancy);

        // Year of Construction: choose Unknown or enter the year.
        if ("YES".equalsIgnoreCase(yearUnknown)) {
            absPage.selectYearUnknown();
            ExtentStep.pass("Year of Construction marked as Unknown");
        } else {
            Assert.assertFalse(
                    yearOfConstruction.isEmpty(),
                    "Year of Construction is empty in Excel (Column N) while Year Unknown is not YES."
            );
            absPage.enterYearOfConstruction(yearOfConstruction);
            ExtentStep.pass("Year of Construction entered: " + yearOfConstruction);
        }

        // Shed Extension
        if (shedExtension != null && !shedExtension.trim().isEmpty()) {

            absPage.selectShedExtension(shedExtension.trim());
            ExtentStep.pass("Shed Extension selected: " + shedExtension);

        } else {
            ExtentStep.pass("Shed Extension skipped (optional field is blank in Excel).");
        }

        absPage.clickNextButton();
        ExtentStep.pass("Situation of Risk NEXT clicked");


        // =====================================================
        // COVERAGE - OCCUPATION DETAILS
        // =====================================================

        Assert.assertFalse(
                occupationCode.isEmpty(),
                "Occupation Code is missing in Excel Column Q."
        );

        Assert.assertFalse(
                typeOfIndustry.isEmpty(),
                "Type of Industry is missing in Excel Column R."
        );

        Assert.assertFalse(
                occupationClassification.isEmpty(),
                "Occupation Classification is missing in Excel Column S."
        );

        Assert.assertFalse(
                occupationDescription.isEmpty(),
                "Occupation Description is missing in Excel Column T."
        );

        // Open Occupation Code search
        System.out.println(
                "Searching Occupation Code: [" + occupationCode + "]"
        );
        absPage.searchOccupationCode(occupationCode);
        ExtentStep.pass("Occupation Code search opened.");

// 1. Select Occupation Code
        absPage.selectOccupationCode(occupationCode);

        ExtentStep.pass(
                "Occupation Code selected: " + occupationCode
        );

// 2. Wait for occupation details
        absPage.waitForOccupationDetailsToPopulate();

// 3. Validate populated fields
        absPage.waitForTypeOfIndustryToPopulate();
        absPage.waitForOccupationDescriptionToPopulate();

        String actualIndustry = absPage.getTypeOfIndustry();

        String actualClassification =
                absPage.getOccupationClassification();

        String actualDescription =
                absPage.getOccupationDescription();

        assertAutoPopulatedValue(
                "Type of Industry",
                typeOfIndustry,
                actualIndustry
        );

        assertAutoPopulatedValue(
                "Occupation Classification",
                occupationClassification,
                actualClassification
        );

        assertAutoPopulatedValue(
                "Occupation Description",
                occupationDescription,
                actualDescription
        );

// =====================================================
// COMMERCIAL FIRE - COVERAGE DETAILS
// =====================================================

// Step 1: Confirm Occupation
        absPage.clickOccupationConfirm();

        ExtentStep.pass("Occupation details confirmed.");

        absPage.waitForCoverageScreen();


// Step 2: Select Sub Occupation from Excel Column U
        absPage.selectSubOccupation(subOccupation);


// Step 3: Select Interest Insured Code from Excel Column V
        absPage.selectInterestInsuredCode(interestInsuredCode);


// Step 4: Interest Insured Description
// Application should auto-populate this after selecting the code.
// Verify it separately if required; do not overwrite it blindly.

// Step 5: Enter Sum Insured from Excel Column W
        absPage.enterInterestInsuredSum(sumInsured);

// Step 6: Move focus outside Sum Insured and capture the recalculated premium.
        String premiumAfterSumInsured =
                absPage.clickOutsideSumInsuredAndCapturePremium();
        ExtentStep.pass(
                "Commercial Fire Gross Premium after Sum Insured (RM): "
                        + premiumAfterSumInsured
        );

// Step 7: Select the Peril / Extra Cover option codes from Excel Column X.
        absPage.selectPerilsFromExcel(perils);
        ExtentStep.pass(
                "Peril / Extra Cover selections processed from Excel: " + perils
        );

// Step 8: Select the Loading option codes from Excel Column Y.
        absPage.selectLoadingFromExcel(loading);
        ExtentStep.pass(
                "Loading selections processed from Excel: " + loading
        );

// Step 9: Select the Discount option codes from Excel Column Z.
        absPage.selectDiscountFromExcel(discount);
        ExtentStep.pass(
                "Discount selections processed from Excel: " + discount
        );

// Step 10: Wait for the final premium and publish it in Extent Report.
        String finalCommercialFirePremium =
                absPage.captureFinalCommercialFirePremium();
        ExtentStep.pass(
                "Final Commercial Fire Gross Premium (RM): "
                        + finalCommercialFirePremium
        );

// The panel remains open after premium capture so later coverage fields
// can be automated without relying on the unverified outer-panel chevron.
    }
}
