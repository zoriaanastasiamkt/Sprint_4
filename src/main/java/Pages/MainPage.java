package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import Config.Config;

import static org.junit.Assert.assertEquals;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // ЛОКАТОРЫ
    private static final By CONFIRM_COOKIES_BUTTON = By.id("rcc-confirm-button");
    private static final By ORDER_BUTTON_UPPER = By.className("Button_Button__ra12g");
    private static final By ORDER_BUTTON_MIDDLE = By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM");


    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // МЕТОДЫ

    // Открыть главную страницу
    public void openMainPage() {
        driver.get(Config.MAIN_PAGE_URL);
    }

    public void acceptCookiesButton() {
        if (!driver.findElements(CONFIRM_COOKIES_BUTTON).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_COOKIES_BUTTON)).click();
        }
    }

    //ПЕРВОЕ ЗАДАНИЕ (FAQ) - элементы и методы

    // Найти вопрос и кликнуть по нему
    public void clickQuestionByNumber(int number) {
        By questionLocator = By.id(Config.FAQ_QUESTION_ID_PREFIX + number);
        wait.until(ExpectedConditions.elementToBeClickable(questionLocator)).click();
    }

    // Проверка ответа

    public String getAnswerText(int number) {
        By answerLocator = By.cssSelector(Config.FAQ_ANSWER_CSS_PREFIX + number + " p");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(answerLocator)).getText().trim();
    }

//    public void verifyAnswer(int number, String expectedAnswer) {
//        By answerLocator = By.cssSelector(Config.FAQ_ANSWER_CSS_PREFIX + number + " p");
//        String actualText = wait.until(ExpectedConditions.visibilityOfElementLocated(answerLocator)).getText().trim();
//        assertEquals("Текст ответа на вопрос №" + number + " не совпадает", expectedAnswer, actualText);
//    }

    //ВТОРОЕ ЗАДАНИЕ (с кнопкой ЗАКАЗАТЬ) - элементы и методы

    // Найти и кликнуть по кнопке заказа (верхняя)
    public void clickOrderUpperButton() {
        wait.until(ExpectedConditions.elementToBeClickable(ORDER_BUTTON_UPPER)).click();
    }

    // Найти и кликнуть по кнопке заказа (средняя)
    public void clickOrderMiddleButton() {
        wait.until(ExpectedConditions.elementToBeClickable(ORDER_BUTTON_MIDDLE)).click();
    }

}