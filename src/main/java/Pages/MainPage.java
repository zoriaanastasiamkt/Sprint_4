package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MainPage {
    WebDriver driver;
    WebDriverWait wait;


    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //Открыть главную страницу
    public void OpenMainPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    //Принять куки
    public void AcceptCookiesButton() {
        driver.findElement(By.xpath("//button[@id='rcc-confirm-button']")).click();
    }

//Элементы и методы для первого задания

    //Найти и кликнуть по вопросу (для параметризированного теста)
    public void clickQuestionByNumber(int number) {
        By questionLocator = By.id("accordion__heading-" + number);
        Objects.requireNonNull(wait.until(ExpectedConditions.elementToBeClickable(questionLocator))).click();
    }

    // Получить элемент ответа (для параметризированного теста)
    public WebElement getAnswerByNumber(int number) {
        By answerLocator = By.cssSelector("#accordion__panel-" + number + " p");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
    }

    //Вернуть ожидаемый ответ (ОР) для вопроса
    public String getExpectedAnswer(int number) {
        Map<Integer, String> answers = new HashMap<>();
        answers.put(0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой.");
        answers.put(1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.");
        answers.put(2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.");
        answers.put(3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее.");
        answers.put(4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.");
        answers.put(5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.");
        answers.put(6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.");
        answers.put(7, "Да, обязательно. Всем самокатов! И Москве, и Московской области.");

        return answers.get(number);
    }

//Элементы и методы для второго задания

    //Найти и кликнуть по кнопке заказа (верхняя)
    public void ClickOrderMiddleButton() {
        driver.findElement(By.xpath("//button[@class='Button_Button__ra12g']")).click();
    }

    //Найти и кликнуть по кнопке заказа (средняя)
    public void ClickOrderUpperButton() {
        driver.findElement(By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']")).click();
    }

}