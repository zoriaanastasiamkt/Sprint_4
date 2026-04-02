package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

   // ЛОКАТОРЫ
    private static final String MAIN_PAGE_URL = "https://qa-scooter.praktikum-services.ru";
    private static final By CONFIRM_COOKIES_BUTTON = By.id("rcc-confirm-button");
    private static final By ORDER_BUTTON_UPPER = By.className("Button_Button__ra12g");
    private static final By ORDER_BUTTON_MIDDLE = By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM");
    private static final String FAQ_QUESTION_ID_PREFIX = "accordion__heading-";
    private static final String FAQ_ANSWER_CSS_PREFIX = "#accordion__panel-";

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // МЕТОДЫ

    // Открыть главную страницу
    public void openMainPage() {
        driver.get(MAIN_PAGE_URL);
    }

    // Принять cookies
    public void acceptCookiesButton() {
        wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_COOKIES_BUTTON)).click();
    }

    //ПЕРВОЕ ЗАДАНИЕ (FAQ) - элементы и методы

    // Найти вопрос и кликнуть по нему
    public void clickQuestionByNumber(int number) {
        By questionLocator = By.id(FAQ_QUESTION_ID_PREFIX + number);
        wait.until(ExpectedConditions.elementToBeClickable(questionLocator)).click();
    }

    // Проверка ответа
    public void verifyAnswer(int number, String expectedAnswer) {
        By answerLocator = By.cssSelector(FAQ_ANSWER_CSS_PREFIX + number + " p");
        String actualText = wait.until(ExpectedConditions.visibilityOfElementLocated(answerLocator)).getText().trim();

        if (!expectedAnswer.equals(actualText)) {
            throw new AssertionError(
                    "Текст ответа на вопрос №" + number + " не совпадает.\n" +
                            "Ожидалось: '" + expectedAnswer + "'\n" +
                            "Получено: '" + actualText + "'"
            );
        }
    }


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