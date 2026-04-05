package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillPayPage {
    WebDriver driver;

    By billPayLink = By.linkText("Bill Pay");
    By payeeName = By.name("payee.name");
    By address = By.name("payee.address.street");
    By city = By.name("payee.address.city");
    By state = By.name("payee.address.state");
    By zipCode = By.name("payee.address.zipCode");
    By phone = By.name("payee.phoneNumber");
    By account = By.name("payee.accountNumber");
    By verifyAccount = By.name("verifyAccount");
    By amount = By.name("amount");
    By sendPaymentButton = By.xpath("//input[@value='Send Payment']");
    By successMessage = By.cssSelector("#billpayResult > h1");

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openBillPay() {
        driver.findElement(billPayLink).click();
    }

    public void payBill() {
        driver.findElement(payeeName).sendKeys("John Doe");
        driver.findElement(address).sendKeys("Ormoc City");
        driver.findElement(city).sendKeys("Ormoc");
        driver.findElement(state).sendKeys("Leyte");
        driver.findElement(zipCode).sendKeys("6541");
        driver.findElement(phone).sendKeys("09123456789");

        driver.findElement(account).sendKeys("123456");
        driver.findElement(verifyAccount).sendKeys("123456");

        driver.findElement(amount).sendKeys("100");

        driver.findElement(sendPaymentButton).click();
    }
    public String getSuccessMessage() {
        return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(successMessage))
                .getText();
    }
}