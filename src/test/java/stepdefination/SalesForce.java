package stepdefination;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class SalesForce {
     WebDriver driver;

    @Given("abc0")
    public void m1(){

    }
        @And("user clicks on login button")
        public void userClicksOnLoginButton() {
            driver.findElement(By.name("Login")).click();

        }
        @Given("user navigates to salesforce login page")
        public void LoginPage () {
            driver = new EdgeDriver();
            driver.get("https://login.salesforce.com/");
        }

        @When("user enter the username {string} and password {string}")
        public void userEnterTheUsernameAndPassword(String username , String password) {
            driver.findElement(By.xpath("//input[@type='email']")).sendKeys(username);
            driver.findElement(By.xpath("//input[@name='pw']")).sendKeys(password);
        }
        @Then("user should navigate to the homepage application")
        public void navigateHomePage()
        {

        }

        @Then("user validate the error message")
        public void userValidateTheErrorMessage() {
            String actualMessage = driver.findElement(By.id("error")).getText();
            String expectedMessage = "please check your username and password. if you still can't login. Contact salesforce admin";
            System.out.println(actualMessage);
            if (actualMessage.equals(expectedMessage)) {
                System.out.println("pass");
            }
            else
            {
                System.out.println("fail");
            }
        }

    }
