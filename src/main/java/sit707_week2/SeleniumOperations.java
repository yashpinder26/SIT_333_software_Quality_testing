package sit707_week2;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumOperations {

    // Sleep function
    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // SET DRIVER PATH
    public static void setDriverPath() {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\yashp\\Desktop\\chromedriver-win64\\chromedriver.exe");
    }

    // OFFICEWORKS FUNCTION
    public static void officeworks_registration_page(String url) {

        setDriverPath();

        System.out.println("Opening Chrome browser...");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get(url);
            sleep(4);

            // Fill form
            driver.findElement(By.id("firstname")).sendKeys("Yashpinder");
            driver.findElement(By.id("lastname")).sendKeys("Saini");
            driver.findElement(By.id("email")).sendKeys("yashtest123@gmail.com");

            // Weak password (important for assignment)
            driver.findElement(By.id("password")).sendKeys("123");
            driver.findElement(By.id("confirmPassword")).sendKeys("123");

            // Click button
            driver.findElement(By.xpath("//button[contains(text(),'Create account')]")).click();

            sleep(5);

            // Screenshot → Desktop
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, new File("C:\\Users\\yashp\\Desktop\\officeworks.png"));

            System.out.println("Officeworks screenshot saved on Desktop!");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }

    // SECOND WEBSITE FUNCTION
    public static void demo_registration_page(String url) {

        setDriverPath();

        WebDriver driver = new ChromeDriver();

        try {
            driver.get(url);
            sleep(4);

            driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Yashpinder");
            driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Saini");
            driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Burwood, Melbourne");
            driver.findElement(By.xpath("//input[@type='email']")).sendKeys("yashtest123@gmail.com");
            driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("0422954520");

            sleep(3);

            // Screenshot → Desktop
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, new File("C:\\Users\\yashp\\Desktop\\demo.png"));

            System.out.println("Demo screenshot saved on Desktop!");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}