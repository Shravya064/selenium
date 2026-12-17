
package seleniumpractice;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LocalLoginTest {

    @Test
    public void testLogin() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);

        try {
            Path page = Paths.get("login.html").toAbsolutePath();
            driver.get(page.toUri().toString());

            driver.findElement(By.id("username")).sendKeys("Shravya");
            driver.findElement(By.id("password")).sendKeys("12345");
            driver.findElement(By.id("login")).click();

            String message = driver.findElement(By.id("message")).getText();

            assertEquals("Login Successful", message);

        } finally {
            driver.quit();
        }
    }
}
