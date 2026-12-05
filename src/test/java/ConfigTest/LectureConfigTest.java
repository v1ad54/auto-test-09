package ConfigTest;

import config.PROPS;
import org.junit.jupiter.api.Test;

public class LectureConfigTest {

    @Test
    void test() {
        System.out.println(PROPS.appConfig.url());
        System.out.println(PROPS.apiConfig.url());
    }

}
