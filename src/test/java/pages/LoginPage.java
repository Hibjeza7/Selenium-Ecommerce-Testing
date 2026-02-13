package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // locators
    private By myAccountBtn = By.cssSelector("#top-links a[title='My Account']");
    private By loginLink = By.linkText("Login");
    private By emailField = By.id("input-email");
    private By passwordField = By.id("input-password");
    private By loginButton = By.cssSelector("input[value='Login']");
    private By warningMsg = By.cssSelector(".alert-danger");

    // فتح صفحة تسجيل الدخول
    public void openLoginPage() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccountBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    // تسجيل الدخول
    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    // جلب رسالة التحذير
    public WebElement getWarningMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warningMsg));
    }
    public String getErrorText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warningMsg)).getText();
    }

}




