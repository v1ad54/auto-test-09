package config;

import org.aeonbits.owner.ConfigFactory;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Общая точка доступа к конфигурации
 */
public class ApplicationProperties {

    /**
     * Настройки приложения
     */
    public static final AppConfig appConfig = ConfigFactory.create(AppConfig.class);

    /**
     * Настройки API для тестирования сайта
     */
    public static final ApiConfig apiConfig = ApiProperties.apiConfig;

    /**
     * Ключи которые нельзя выводить в консоль
     */
    public static final Set<String> SECRET_KEY = Set.of("LOGIN", "PASSWORD");


    ApplicationProperties() {
        // Сохраним selenide.timeout в переменные окружения и Selenide ее сам подтянет
        System.setProperty(
                "selenide.timeout",
                String.valueOf(appConfig.selenideTimeout())
        );
    }

    /**
     * Метод выводит все настройки приложения,
     * кроме LOGIN и PASSWORD
     */
    public static void printConfig() {
        Map<String, String> properties = new TreeMap<>();
        appConfig.fill(properties);

        System.out.println("=== [Настройки приложения] ===");
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            String key = entry.getKey();
            if (!SECRET_KEY.contains(key.toUpperCase())) {
                System.out.println(key + "=" + entry.getValue());
            }
        }
    }

    /**
     * Метод выводит все настройки,
     * кроме LOGIN и PASSWORD
     */
    public static void printAllConfig() {
        printConfig();
        ApiProperties.printConfig();
    }

}
