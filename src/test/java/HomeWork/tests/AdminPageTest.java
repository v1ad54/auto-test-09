package HomeWork.tests;

import HomeWork.pages.AdminPage;
import HomeWork.pages.MainPage;
import config.ApplicationProperties;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

public class AdminPageTest {

    /**
     * Главная страница
     */
    private MainPage mainPage;

    /**
     * Страница "Администрирование"
     */
    private AdminPage adminPage;


    @BeforeEach
    public void setUp() {
        // Выводим параметры конфигурации
        ApplicationProperties.printAllConfig();

        // Откроем окно на главной странице
        open(ApplicationProperties.appConfig.url());
        mainPage = new MainPage();

        // Откроем страницу "Администрирование"
        adminPage = mainPage.clickAdminButton();
    }

    @Test
    public void adminPageTest(){
        // Проверим что форма авторизации отображается корректно
        adminPage.assertThat()
                .allElementsLoginFormAreVisible();

        // Авторизуемся в админке
        adminPage.loginAs(ApplicationProperties.appConfig.login(), ApplicationProperties.appConfig.password());

        // Проверим что страница админки отображается корректно
        adminPage.assertThat()
                .allElementsAddGoodsFormAreVisible();

    }


    @AfterEach
    void deleteTestData() {

    }

}
