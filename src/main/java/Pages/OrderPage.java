package Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class OrderPage {
    WebDriver driver;
    WebDriverWait wait;


    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //Раздел 1 с полями для заполнения

    // Имя

    public void ClickAndFillNamePlaceHolder1() {
        driver.findElement(By.xpath("//input[@placeholder='* Имя']")).sendKeys("Анна");
    }

    public void ClickAndFillNamePlaceHolder2() {
        driver.findElement(By.xpath("//input[@placeholder='* Имя']")).sendKeys("Екатерина");
    }

    public void ClickAndFillNamePlaceHolder3() {
        driver.findElement(By.xpath("//input[@placeholder='* Имя']")).sendKeys("Петр");
    }

    //Фамилия
    public void ClickAndFillSurnamePlaceHolder1() {
        driver.findElement(By.xpath("//input[@placeholder='* Фамилия']")).sendKeys("Каренина");
    }

    public void ClickAndFillSurnamePlaceHolder2() {
        driver.findElement(By.xpath("//input[@placeholder='* Фамилия']")).sendKeys("Великая");
    }

    public void ClickAndFillSurnamePlaceHolder3() {
        driver.findElement(By.xpath("//input[@placeholder='* Фамилия']")).sendKeys("Рюрикович");
    }

    //Адрес
    public void ClickAndFillAddressPlaceHolder1() {
        driver.findElement(By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']")).sendKeys("Ломоносовский проспект, 18");
    }

    public void ClickAndFillAddressPlaceHolder2() {
        driver.findElement(By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']")).sendKeys("Екатерининский дворец,1");
    }

    public void ClickAndFillAddressPlaceHolder3() {
        driver.findElement(By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']")).sendKeys("Москва, Лубянка, 28");
    }
    // Станция метро
    public void ClickAndFillStationPlaceHolder1() {
        driver.findElement(By.xpath("//input[@placeholder='* Станция метро']")).click();
        driver.findElement(By.xpath("//div[contains(text(), 'Университет')]")).click();
    }

    public void ClickAndFillStationPlaceHolder2() {
        driver.findElement(By.xpath("//input[@placeholder='* Станция метро']")).click();
        driver.findElement(By.xpath("//div[contains(text(), 'Бутырская')]")).click();
    }

    public void ClickAndFillStationPlaceHolder3() {
        driver.findElement(By.xpath("//input[@placeholder='* Станция метро']")).click();
        driver.findElement(By.xpath("//div[contains(text(), 'Лубянка')]")).click();
    }

    //Телефон
    private By PhoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    public void ClickAndFillPhonePlaceHolder1 () {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement phoneField = wait.until(
                ExpectedConditions.elementToBeClickable(PhoneInput));

        phoneField.sendKeys("+79169998800");
    }

    public void ClickAndFillPhonePlaceHolder2 () {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement phoneField = wait.until(
                ExpectedConditions.elementToBeClickable(PhoneInput));

        phoneField.sendKeys("+79168889966");
    }


    public void ClickAndFillPhonePlaceHolder3 () {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement phoneField = wait.until(
                ExpectedConditions.elementToBeClickable(PhoneInput));

        phoneField.sendKeys("89162356535");
    }

    //Кнопка Далее
    public void ClickNextButton () {
        driver.findElement(By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM")).click();
    }

    //Раздел 2 с полями для заполнения
    //Дата доставки самоката
    public void ClickAndFillDatePlaceHolder1 () {
        driver.findElement(By.xpath("//input[@placeholder='* Когда привезти самокат']")).sendKeys("31.05.2026", Keys.ENTER);

    }

    public void ClickAndFillDatePlaceHolder2 () {
        driver.findElement(By.xpath("//input[@placeholder='* Когда привезти самокат']")).sendKeys("09.07.2026", Keys.ENTER);

    }

    public void ClickAndFillDatePlaceHolder3 () {
        driver.findElement(By.xpath("//input[@placeholder='* Когда привезти самокат']")).sendKeys("16.10.2026", Keys.ENTER);

    }

    // Срок аренды
    public void ClickPickTimePlaceHolder1 () {
        driver.findElement(By.xpath("//div[@class='Dropdown-placeholder']")).click();
        driver.findElement(By.xpath("//div[contains(text(), 'сутки')]")).click();
    }

    public void ClickPickTimePlaceHolder2 () {
        driver.findElement(By.xpath("//div[@class='Dropdown-placeholder']")).click();
        driver.findElement(By.xpath("//div[contains(text(), 'двое суток')]")).click();
    }

    public void ClickPickTimePlaceHolder3 () {
        driver.findElement(By.xpath("//div[@class='Dropdown-placeholder']")).click();
        driver.findElement(By.xpath("//div[contains(text(), 'четверо суток')]")).click();
    }

    // Цвет
    public void ClickColour1 () {
        driver.findElement(By.xpath("//label[contains(text(),'чёрный жемчуг')]")).click();
    }

    public void ClickColour2 () {
        driver.findElement(By.xpath("//label[contains(text(),'серая безысходность')]")).click();
    }

    public void ClickFinalOrderButton () {
        driver.findElement(By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']")).click();
    }

//Кнопка Заказать

    public void ClickYesOrderButton() {
        driver.findElement(By.cssSelector("body > div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(5) > div:nth-child(2) > button:nth-child(2)")).click();
    }

    //    Заказ оформлен
    public WebElement getErrorMessage() {
        WebElement errorMessage = driver.findElement(By.xpath("//div[@class='Order_ModalHeader__3FDaJ']"));
        return errorMessage;
    }
}
