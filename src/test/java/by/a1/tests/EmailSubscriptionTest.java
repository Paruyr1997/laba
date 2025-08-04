package by.a1.tests;

import by.a1.pages.HomePage;
import by.a1.utils.WebDriverSingleton;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class EmailSubscriptionTest {
    private static WebDriver driver;
    private static HomePage homePage;

    @BeforeAll
    public static void setup() {
        driver = WebDriverSingleton.getInstance();
        homePage = new HomePage(driver);
    }

    @Test
    public void testEmailSubscription() {
        homePage.open();
        homePage.scrollToSubscriptionForm();
        homePage.enterEmail("test@example.com");
        homePage.submitSubscription();

        String popupMessage = homePage.getPopupMessageText();
        assertTrue(popupMessage.contains("Спасибо") || popupMessage.contains("подписка"),
                "Сообщение о подписке не соответствует ожидаемому");
    }

    @AfterAll
    public static void tearDown() {
        WebDriverSingleton.quit();
    }
}