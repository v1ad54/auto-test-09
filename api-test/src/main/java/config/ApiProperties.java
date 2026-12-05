package config;

import org.aeonbits.owner.ConfigFactory;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Общая точка доступа к конфигурации
 */
public class ApiProperties {

    /**
     * Настройки API для тестирования сайта
     */
    public static final ApiConfig apiConfig = ConfigFactory.create(ApiConfig.class);

    public static final Set<String> SECRET_KEY = Set.of("LOGIN", "PASSWORD");

    /**
     * Метод выводит все настройки API для тестирования сайта,
     * кроме LOGIN и PASSWORD
     */
    public static void printConfig() {
        Map<String, String> properties = new TreeMap<>();
        apiConfig.fill(properties);

        System.out.println("=== [Настройки API для тестирования сайта] ===");
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            String key = entry.getKey();
            if (!SECRET_KEY.contains(key.toUpperCase())) {
                System.out.println(key + "=" + entry.getValue());
            }
        }
    }

}
