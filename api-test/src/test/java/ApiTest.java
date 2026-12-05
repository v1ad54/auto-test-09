import assertion.BasicApiAssert;
import config.ApiProperties;
import endpoint.GoodsApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

public class ApiTest {

    @BeforeEach
    void printConfig() {
        ApiProperties.printConfig();
    }


    @Test
    void SimpleTest() {
        Response response = GoodsApi.addGoods(
                ApiProperties.apiConfig.prefGoodsName() +
                        new Random().nextInt(
                                ApiProperties.apiConfig.goodsRandomMinNum(),
                                ApiProperties.apiConfig.goodsRandomMaxNum()
                        ), 1.0f);
        response.prettyPrint();
        BasicApiAssert.assertThat(response)
                .statusCodeIsEqual(200);

        GoodsApi.getList().prettyPrint();
    }
}
