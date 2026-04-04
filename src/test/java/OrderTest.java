import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends BaseUITest {


    // Параметры теста
    private final String testName;
    //Нажатие верхней или средней кнопки
    private final OrderButton orderButton;
    private final String name;
    private final String surname;
    private final String address;
    private final String station;
    private final String phone;
    private final String date;
    private final String rentalPeriod;
    private final String color;

    // Кнопки "Заказать"
    public enum OrderButton {
        UPPER,
        MIDDLE
    }

    public OrderTest(String testName, OrderButton orderButton, String name, String surname,
                     String address, String station, String phone, String date,
                     String rentalPeriod, String color) {
        this.testName = testName;
        this.orderButton = orderButton;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.station = station;
        this.phone = phone;
        this.date = date;
        this.rentalPeriod = rentalPeriod;
        this.color = color;
    }

    // Источник тестовых данных
    @Parameterized.Parameters(name = "{0}")
    public static Collection<Object[]> testData() {
        return Arrays.asList(new Object[][]{
                {
                        "Тест 1: Верхняя кнопка, Анна",
                        OrderButton.UPPER,
                        "Анна", "Каренина", "Ломоносовский проспект, 18", "Университет",
                        "+79169998800", "31.05.2026", "сутки", "чёрный жемчуг"
                },
                {
                        "Тест 2: Верхняя кнопка, Екатерина",
                        OrderButton.UPPER,
                        "Екатерина", "Великая", "Екатерининский дворец,1", "Бутырская",
                        "+79168889966", "09.07.2026", "двое суток", "серая безысходность"
                },
                {
                        "Тест 3: Средняя кнопка, Петр",
                        OrderButton.MIDDLE,
                        "Петр", "Рюрикович", "Москва, Лубянка, 28", "Лубянка",
                        "89162356535", "16.10.2026", "четверо суток", "чёрный жемчуг"
                }
        });
    }

    @Test
    public void testOrderFlow() {

        mainPage.openMainPage();
        mainPage.acceptCookiesButton();


        if (orderButton == OrderButton.UPPER) {
            mainPage.clickOrderUpperButton();
        } else {
            mainPage.clickOrderMiddleButton();
        }

        orderPage.waitForOrderPageLoaded();

        orderPage.fillName(name);
        orderPage.fillSurname(surname);
        orderPage.fillAddress(address);
        orderPage.fillStation(station);
        orderPage.fillPhone(phone);
        orderPage.clickNextButton();

        orderPage.fillDate(date);
        orderPage.selectRentalPeriod(rentalPeriod);
        orderPage.selectColor(color);
        orderPage.clickFinalOrderButton();

        orderPage.clickYesOrderButton();

         String successMessage = orderPage.getSuccessMessage();
         assertTrue(successMessage.contains("Заказ оформлен")
         );

    }
}
