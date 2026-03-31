import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class OrderTest extends BaseUITest{

    // Тест с верхней кнопкой "Заказать" и набором тестовых значений 1
    @Test
    public void OrderTest_UpperButton1(){
        mainPage.OpenMainPage();
        mainPage.AcceptCookiesButton();

        mainPage.ClickOrderUpperButton();

        orderPage.ClickAndFillNamePlaceHolder1();
        orderPage.ClickAndFillSurnamePlaceHolder1();
        orderPage.ClickAndFillAddressPlaceHolder1();
        orderPage.ClickAndFillStationPlaceHolder1();
        orderPage.ClickAndFillPhonePlaceHolder1();

        orderPage.ClickNextButton();

        orderPage.ClickAndFillDatePlaceHolder1();
        orderPage.ClickPickTimePlaceHolder1();
        orderPage.ClickColour1();

        orderPage.ClickFinalOrderButton();

        orderPage.ClickYesOrderButton();

        assertTrue("Сообщение об ошибке не отображается", orderPage.getErrorMessage().isDisplayed());

    }

    // Тест с верхней кнопкой "Заказать" и набором тестовых значений 2

    @Test
    public void OrderTestUpperButton2(){
        mainPage.OpenMainPage();
        mainPage.AcceptCookiesButton();

        mainPage.ClickOrderUpperButton();

        orderPage.ClickAndFillNamePlaceHolder2();
        orderPage.ClickAndFillSurnamePlaceHolder2();
        orderPage.ClickAndFillAddressPlaceHolder2();
        orderPage.ClickAndFillStationPlaceHolder2();
        orderPage.ClickAndFillPhonePlaceHolder2();

        orderPage.ClickNextButton();

        orderPage.ClickAndFillDatePlaceHolder2();
        orderPage.ClickPickTimePlaceHolder2();
        orderPage.ClickColour2();

        orderPage.ClickFinalOrderButton();

        orderPage.ClickYesOrderButton();

    }

    // Тест со средней кнопкой "Заказать" и набором тестовых значенийт 3
    @Test
    public void OrderTestMiddleBotton() {
        mainPage.OpenMainPage();
        mainPage.AcceptCookiesButton();

        mainPage.ClickOrderMiddleButton();

        orderPage.ClickAndFillNamePlaceHolder3();
        orderPage.ClickAndFillSurnamePlaceHolder3();
        orderPage.ClickAndFillAddressPlaceHolder3();
        orderPage.ClickAndFillStationPlaceHolder3();
        orderPage.ClickAndFillPhonePlaceHolder3();

        orderPage.ClickNextButton();

        orderPage.ClickAndFillDatePlaceHolder3();
        orderPage.ClickPickTimePlaceHolder3();
        orderPage.ClickColour1();

        orderPage.ClickFinalOrderButton();

        orderPage.ClickYesOrderButton();
    }

}

