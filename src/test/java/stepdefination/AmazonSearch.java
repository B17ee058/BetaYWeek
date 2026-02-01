package stepdefination;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class AmazonSearch {
    WebDriver driver;
    WebElement dropdownElement;

    @Given("user navigate to amazon homepage")
    public void userNavigateToHomePage() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @When("user enter product name {string} in search box")
    public void userEnterProductNameInSearchBox(String ProductName) {
        // Write code here that turns the phrase above into concrete actions
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys(ProductName);
    }

    @And("user click on search icon")
    public void userClickOnSearchIcon() {
        // Write code here that turns the phrase above into concrete actions
        driver.findElement(By.xpath("//input[@type='submit']")).click();
    }

    @Then("user validate the search result")
    public void userValidateTheSearchResult() {
        // Write code here that turns the phrase above into concrete actions
        driver.findElement(By.className("'a-size-medium-plus a-spacing-none a-color-base a-text-bold")).getText();
    }

    @And("user validate the title")
    public void userValidateTheTitle() {
    }

    @And("user validate the amazon title")
    public void userValidateTheAmazonTitle() {

    }

    @When("user clicks on baby wishlist")
    public void clicksOnBabyWishlist() {
        Actions actions = new Actions(driver);
        WebElement signInSection = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
        actions.clickAndHold(signInSection).build().perform();
        driver.findElement(By.linkText("Baby Wishlist")).click();
    }

    @Then("validate the baby wishlist Text")
    public void validateTheBabyWishlistText() {
    }

    @When("user select some specific dropdown value")
    public void userSelectSomeSpecificDropdownValue() {
        dropdownElement = driver.findElement(By.id("searchDropdownBox"));
        Select s = new Select(dropdownElement);
        //s.selectByIndex(2);
        // s.selectByVisibleText("Baby");
        s.selectByValue("search-alias=audible");
        //WebElement currencyElement = driver.findElement(By.id("ControlGroupSearchView_AvailabilitySeachInputSearchView_DropDownListCurrency"));
        //Select currency = new Select(currencyElement);
        // currency.selectByValue("USD");
    }

    @And("user extract all the dropdown value")
    public void userExtractAllTheDropdownValue() {
        int dropdownSize = dropdownElement.findElements(By.tagName("option")).size();
        for (int i = 0; i < dropdownSize; i++) {
            String Val = dropdownElement.findElements(By.tagName("option")).get(i).getText();
            System.out.println(Val);
        }
    }

    @Then("verify the dropdown value")
    public void verifyTheDropdownValue() {
    }
}
