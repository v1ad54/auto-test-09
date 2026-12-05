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
 * Тест: 2.4. Войти в админку и отредактировать товар. Выйти на список товаров и проверить, что изменения применились.
 */
public class EditGoodTest {

    /**
     * Id тестового товара
     */
    static Integer id;

    /**
     * Наименование тестового товара
     */
    static String goodName = ApplicationProperties.appConfig.prefGoodsName() +
            new Random().nextInt(
                    ApplicationProperties.appConfig.goodsRandomMinNum(),
                    ApplicationProperties.appConfig.goodsRandomMaxNum()
            );

    /**
     * Цена полученного товара
     */
    static int goodPrice = new Random().nextInt(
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

        // Создаем тестовый товар
        id = ApiUtils.createGood(goodName, goodPrice);

        // Откроем окно на главной странице
        open(ApplicationProperties.appConfig.url());
        mainPage = new MainPage();

        // Откроем страницу "Администрирование"
        adminPage = mainPage.clickAdminButton();
    }

    @Test
    void editGoodTest() {
        // Сгенерируем новые название и цену товара
        goodName = ApplicationProperties.appConfig.prefChangeGoodsName() +
                new Random().nextInt(
                        ApplicationProperties.appConfig.goodsRandomMinNum(),
                        ApplicationProperties.appConfig.goodsRandomMaxNum()
                );
        goodPrice = new Random().nextInt(
                ApplicationProperties.appConfig.goodsRandomMinPrice(),
                ApplicationProperties.appConfig.goodsRandomMaxPrice()
        );

        adminPage.assertThat().allElementsLoginFormAreVisible() // Проверим, что форма авторизации отображается корректно
                .actual().loginAs(ApplicationProperties.appConfig.login(), ApplicationProperties.appConfig.password()) // Авторизуемся в админке
                .assertThat().allElementSaveGoodsIsVisible(id)   // Проверим, что все элементы редактирования товара видны
                .actual().editGoods(id, goodName, goodPrice);   // Изменим наименование и цену товара

        // Перейдем обратно на главную страницу
        open(ApplicationProperties.appConfig.url());

        // Проверим что на витрине есть товар с новым именем и ценой
        mainPage.assertThat()
                .goodCardIsVisible(goodName, goodPrice);
    }

    @AfterEach
    void deleteTestData() {
        // Удаление товара через Utils класс
        if (id != null) {
            ApiUtils.deleteGood(id);
        }
    }

}
