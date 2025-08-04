package by.a1.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "footer")
    private WebElement footer;

    @FindBy(css = "input[type='email']")
    private WebElement emailInput;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://www.a1.by/ru/c/shop");
    }

    public void scrollToSubscriptionForm() {
        wait.until(ExpectedConditions.visibilityOf(footer));
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).sendKeys(email);
    }

    public void submitSubscription() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public String getPopupMessageText() {
        // Локатор может потребовать уточнения в зависимости от фактической реализации на сайте
        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".subscription-popup .message")
        ));
        return popup.getText();
    }
}