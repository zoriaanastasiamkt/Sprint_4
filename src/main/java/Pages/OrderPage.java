package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // ЛОКАТОРЫ
    private static final By NAME_INPUT = By.xpath("//input[@placeholder='* Имя']");
    private static final By SURNAME_INPUT = By.xpath("//input[@placeholder='* Фамилия']");
    private static final By ADDRESS_INPUT = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private static final By STATION_INPUT = By.xpath("//input[@placeholder='* Станция метро']");
    private static final By PHONE_INPUT = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private static final By DATE_INPUT = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private static final By DROPDOWN_PLACEHOLDER = By.className("Dropdown-placeholder");
    private static final By NEXT_BUTTON = By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM");
    private static final By FINAL_ORDER_BUTTON = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
    private static final By YES_ORDER_BUTTON = By.xpath("//button[contains(text(),'Да')]");
    private static final By SUCCESS_MODAL = By.className("Order_Modal__YZ-D3");
    private static final By SUCCESS_TEXT = By.xpath("//div[contains(text(), 'Заказ оформлен')]");
    private static final By COLOR_BLACK = By.xpath("//label[contains(text(),'чёрный жемчуг')]");
    private static final By COLOR_GRAY = By.xpath("//label[contains(text(),'серая безысходность')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // МЕТОДЫ
    //Часть 1

    public void fillName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(NAME_INPUT)).sendKeys(name);
    }

    public void fillSurname(String surname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SURNAME_INPUT)).sendKeys(surname);
    }

    public void fillAddress(String address) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADDRESS_INPUT)).sendKeys(address);
    }

    public void fillStation(String station) {
        WebElement stationField = wait.until(ExpectedConditions.elementToBeClickable(STATION_INPUT));
        stationField.click();
        By stationOption = By.xpath("//div[contains(text(), '" + station + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(stationOption)).click();
    }

    public void fillPhone(String phone) {
        WebElement phoneField = wait.until(ExpectedConditions.elementToBeClickable(PHONE_INPUT));
        phoneField.sendKeys(phone);
    }

    //Часть 2
    public void fillDate(String date) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(DATE_INPUT)).sendKeys(date, Keys.ENTER);
    }

    public void selectRentalPeriod(String periodText) {
        wait.until(ExpectedConditions.elementToBeClickable(DROPDOWN_PLACEHOLDER)).click();
        By periodOption = By.xpath("//div[contains(text(), '" + periodText + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(periodOption)).click();
    }

    public void selectColor(String color) {
        By colorLocator = "чёрный жемчуг".equalsIgnoreCase(color) ? COLOR_BLACK : COLOR_GRAY;
        wait.until(ExpectedConditions.elementToBeClickable(colorLocator)).click();
    }

    // Нажатия кнопок

    public void clickNextButton() {
        wait.until(ExpectedConditions.elementToBeClickable(NEXT_BUTTON)).click();
    }

    public void clickFinalOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(FINAL_ORDER_BUTTON)).click();
    }

    public void clickYesOrderButton() {
        WebElement yesButton = wait.until(ExpectedConditions.elementToBeClickable(YES_ORDER_BUTTON));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", yesButton);
        try {
            yesButton.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", yesButton);
        }
    }

    // Выполнения проверок

    public void verifySuccessOrder() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_TEXT));
        } catch (org.openqa.selenium.TimeoutException e) {
            try {
                WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_MODAL));
                String modalText = modal.getText().toLowerCase();
                if (!modalText.contains("заказ оформлен") && !modalText.contains("успешно")) {
                    throw new AssertionError(
                            "Модальное окно найдено, но не содержит текст успеха. Текст: '" + modalText + "'");
                }
            } catch (org.openqa.selenium.TimeoutException ex) {
                throw new AssertionError("Модальное окно успешного заказа не появилось за время ожидания");
            }
        }
    }

}