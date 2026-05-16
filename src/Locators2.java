import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


import java.time.Duration;

public class Locators2 {
    public static void main(String[] args) throws InterruptedException {
        String userName="rajat@gmail.com";
        WebDriver driver = new ChromeDriver();
        String password=getPassword(driver);
        System.out.println("password is "+password);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://rahulshettyacademy.com/locatorspractice/");


        driver.findElement(By.id("inputUsername")).sendKeys(userName);

        driver.findElement(By.name("inputPassword")).sendKeys(password);
        driver.findElement(By.cssSelector("button.signInBtn")).click();
        Thread.sleep(3000);
        System.out.println(driver.findElement(By.tagName("p")).getText());
        Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
        Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(), "Hello "+userName+",");
        driver.findElement(By.xpath("//button[text()='Log Out']")).click();
        Thread.sleep(3000);
        driver.quit();
    }

   static public String getPassword(WebDriver driver) throws InterruptedException {
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(1000);
        driver.findElement(By.className("reset-pwd-btn")).click();
        String pass=driver.findElement(By.cssSelector("form p")).getText();
        String[] passArray=pass.split("'");
        return passArray[1].split("'")[0];
    }
}
