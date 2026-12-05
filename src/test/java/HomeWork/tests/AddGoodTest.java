package HomeWork.tests;

import HomeWork.pages.AdminPage;
import HomeWork.pages.MainPage;
import config.ApplicationProperties;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.ApiUtils;

import java.util.Random;

import static com.codeborne.selenide.Selenide.open;


/**
 * Тест: 2.3. Войти в админку и добавить товар. Проверить уведомление после добавления товара.
 */
public class AddGoodTest {

    /**
     * Id тестового товара
     */
    Integer id;
    /**
     * Наименование тестового товара
     */
    String goodName = ApplicationProperties.appConfig.prefGoodsName() +
            new Random().nextInt(
                    ApplicationProperties.appConfig.goodsRandomMinNum(),
                    ApplicationProperties.appConfig.goodsRandomMaxNum()
            );
    /**
     * Цена полученного товара
     */
    int goodPrice = new Random().nextInt(
            ApplicationProperties.appConfig.goodsRandomMinPrice(),
            ApplicationProperties.appConfig.goodsRandomMaxPrice()
    );

    /**
     * Главная страница
     */
    private MainPage mainPage;

    /**
     * Страница "Администрирование"
     */
    private AdminPage adminPage;


    @BeforeEach
    void openBrowser() {
        // Выводим параметры конфигурации
        ApplicationProperties.printAllConfig();

        // Откроем окно на главной странице
        open(ApplicationProperties.appConfig.url());
        mainPage = new MainPage();

        // Откроем страницу "Администрирование"
        adminPage = mainPage.clickAdminButton();
    }

    @Test
    void addGoodTest() {
        // Проверим что форма авторизации отображается корректно
        adminPage.assertThat()
                .allElementsLoginFormAreVisible();

        adminPage.loginAs(ApplicationProperties.appConfig.login(), ApplicationProperties.appConfig.password())     // Авторизуемся в админке
                .assertThat().allElementsAddGoodsFormAreVisible()   // Проверим что страница админки отображается корректно
                .actual().addGoods(goodName, goodPrice)  // Добавим товар
                .assertThat().toastIsVisible();     // Проверим уведомление после добавления товара
    }

    @AfterEach
    void deleteTestData() {
        // Вернемся на главную страницу
        open(ApplicationProperties.appConfig.url());

        // Получим Id созданного в тесте товара
        id = mainPage.getGoodsCardId(goodName, goodPrice);

        // Удаление товара через Utils класс
        if (id != null) {
            ApiUtils.deleteGood(id);
        }
    }

}
