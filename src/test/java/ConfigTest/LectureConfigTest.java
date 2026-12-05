package ConfigTest;

import config.ApplicationProperties;
import org.junit.jupiter.api.Test;

public class LectureConfigTest {

    @Test
    void test() {
        System.out.println(ApplicationProperties.appConfig.url());
        System.out.println(ApplicationProperties.apiConfig.url());
    }

}
