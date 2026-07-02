package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TextBoxTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @DataProvider(name = "namesData")
    public Object[][] getNamesData() {
        return new Object[][] {
                {"Ravya"},
                {"Parijata"},
                {"Priya Sharma"}
        };
    }

    @Test
    public void verifyTextBoxFormSubmission() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);
        textBoxPage.open();

        textBoxPage.enterName("Ravya");
        textBoxPage.enterEmail("ravya@example.com");
        textBoxPage.enterCurrentAddress("Bengaluru, India");
        textBoxPage.enterPermanentAddress("Bengaluru, India");
        textBoxPage.clickSubmit();

        Assert.assertEquals(textBoxPage.getOutputName(), "Name:Ravya",
                "Submitted name did not match expected value");
    }

    @Test
    public void verifyInvalidEmailShowsErrorStyling() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);
        textBoxPage.open();

        textBoxPage.enterName("Ravya");
        textBoxPage.enterEmail("notanemail");
        textBoxPage.clickSubmit();

        Assert.assertTrue(textBoxPage.getEmailFieldCssClass().contains("field-error"),
                "Expected email field to show error styling for invalid email, but it didn't.");
    }

    @Test(dataProvider = "namesData")
    public void verifyFormWithMultipleNames(String name) {
        TextBoxPage textBoxPage = new TextBoxPage(driver);
        textBoxPage.open();

        textBoxPage.enterName(name);
        textBoxPage.enterEmail("test@example.com");
        textBoxPage.clickSubmit();

        Assert.assertEquals(textBoxPage.getOutputName(), "Name:" + name,
                "Submitted name did not match for input: " + name);
    }

    @Test
    public void verifyElementBecomesVisibleAfterDelay() {
        DynamicPropertiesPage dynamicPage = new DynamicPropertiesPage(driver);
        dynamicPage.open();

        WebElement visibleAfterBtn = dynamicPage.waitForVisibleAfterButton();

        Assert.assertTrue(visibleAfterBtn.isDisplayed(),
                "Expected the button to become visible after the delay, but it did not.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}