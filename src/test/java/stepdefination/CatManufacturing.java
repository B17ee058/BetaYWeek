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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CatManufacturing {
    @Given("user navigates to the CAT Login page")
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dev.catwms.com/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement agree = wait.until(ExpectedConditions.elementToBeClickable(By.id("i_agree")));
        agree.click();
        driver.findElement(By.className("cat-login-button")).click();
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement IAgree = wait1.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
        IAgree.click();
        driver.findElement(By.xpath("//input[@id='signInName']")).sendKeys("kanukn");
        driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).click();
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
        passwordField.sendKeys("#Hyderabad@2000");
        driver.findElement(By.id("idSIButton9")).click();
      //  String actualMessage = driver.findElement(By.id("error")).getText();
       // String expectedMessage = "Error: Please check your username and password";

}}