import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

    WebDriver driver;

    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.youtube.com/");

        driver.findElement(By.name("search_query"))
                .sendKeys("Selenium Java tutorial", Keys.ENTER);
    }

    public static void main(String[] args) {
        Main obj = new Main();
        obj.launchBrowser();
    }
}