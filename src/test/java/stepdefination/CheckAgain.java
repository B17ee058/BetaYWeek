package stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CheckAgain {
    public static void main(String[] args) {

        WebDriver driver = new EdgeDriver();
        driver.get("https://login.salesforce.com/");
        driver.findElement(By.id("username")).sendKeys("abc");
        driver.findElement(By.name("pw")).sendKeys("123");
driver.findElement(By.name("Login")).click();
    }


}
