package smoke;

import config.ApiProperties;
import dto.GoodsDto;
import endpoint.Urls;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


/**
 * Домашнее задание по лекции
 * <p>
 * Написать 4 метода с автотестами, которые будут делать запрос к эндпоинту GET /goods/list учебного API:
 * <p>
 * 1. Метод с использованием инструкций given(), when(), then() — проверить:
 * - код ответа;
 * - что тело ответа пустое;
 * <p>
 * 2. Метод с использованием RequestSpecification — проверить:
 * - код ответа;
 * - что тело ответа пустое;
 * <p>
 * 3. Метод, который будет создавать один товар через эндпоинт POST /goods/add и проверять,
 * что GET /goods/list вернул его в списке через встроенные проверки REST Assured.
 * <p>
 * 4. Метод, который будет создавать один товар через эндпоинт POST /goods/add и проверять,
 * что GET /goods/list вернул его в списке через AssertJ.
 */
public class HomeworkLectureTest {

    @BeforeEach
    void printConfig() {
        ApiProperties.printConfig();
    }

    /**
     * 1. Метод с использованием инструкций given(), when(), then() — проверить:
     * - код ответа;
     * - что тело ответа пустое;
     */
    @Test
    public void givenWhenThenTest() {

        Response response = (Response) given()
                .baseUri(ApiProperties.apiConfig.url())
                .basePath("/goods")
                .queryParam("page", 0)
                .queryParam("size", 1000000)
                .log().all()
                .when()
                .get(Urls.LIST)
                .then()
                .log().all()
                .statusCode(200)
                .body(not(emptyString()))
                .extract().response();
    }

    private RequestSpecification getRS() {
        return given()
                .baseUri(ApiProperties.apiConfig.url())
                .basePath("/goods")
                .queryParam("page", 0)
                .queryParam("size", 1000000)
                .auth().basic("admin", "secret123")
                .log().all();
    }

    /**
     * 2. Метод с использованием RequestSpecification — проверить:
     * - код ответа;
     * - что тело ответа пустое;
     */
    @Test
    public void requestSpecificationTest() {

        RequestSpecification rs = getRS();

        given()
                .spec(rs)
                .when()
                .get(Urls.LIST)
                .then()
                .log().all()
                .statusCode(200)
                .body(not(emptyString()))
                .extract().response();
    }

    /**
     * 3. Метод, который будет создавать один товар через эндпоинт POST /goods/add и проверять,
     * что GET /goods/list вернул его в списке через встроенные проверки REST Assured.
     */
    @Test
    public void addAndListGoodsRestAssuredTest() {
        // Создаем спецификацию подключения к сервису
        RequestSpecification rs = getRS();

        // Создаем товар (POST /add) и запоминаем его id
        int id = given()
                .spec(rs)
                .when()
                .contentType(ContentType.JSON)
                .body(new GoodsDto(
                        ApiProperties.apiConfig.prefGoodsName() +
                                new Random().nextInt(
                                        ApiProperties.apiConfig.goodsRandomMinNum(),
                                        ApiProperties.apiConfig.goodsRandomMaxNum()
                                ),
                        new Random().nextInt(
                                ApiProperties.apiConfig.goodsRandomMinPrice(),
                                ApiProperties.apiConfig.goodsRandomMaxPrice()
                        )
                ))
                .post(Urls.ADD)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .path("data.id");

        // Запрашиваем список товаров (GET /list) и проверяем что в нем есть товар с нужным id
        given()
                .spec(rs)
                .when()
                .get(Urls.LIST)
                .then()
                .log().all()
                .statusCode(200)
                .body(String.format("goods.find { it.id == %d }", id), notNullValue());
    }


    /**
     * 4. Метод, который будет создавать один товар через эндпоинт POST /goods/add и проверять,
     * что GET /goods/list вернул его в списке через AssertJ.
     */
    @Test
    public void addAndListGoodsAssertJTest() {
        // Создаем спецификацию подключения к сервису
        RequestSpecification rs = getRS();

        // Создаем товар (POST /add) и запоминаем его id
        Integer id = given()
                .spec(rs)
                .when()
                .contentType(ContentType.JSON)
                .body(new GoodsDto(
                        "Goods " + new Random().nextInt(1000, 10000),
                        new Random().nextInt(0, 100)
                ))
                .post(Urls.ADD)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .path("data.id");

        // Запрашиваем список товаров (GET /list)
        Response response = given()
                .spec(rs)
                .when()
                .get(Urls.LIST)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .response();

        // Проверка того что в теле ответа, в массиве goods есть элемент содержащий "id" равный id
        Assertions.assertThat(response.jsonPath().getList("goods.id", Integer.class))
                .as("Список должен содержать товар с id = '%d'", id)
                .contains(id);

    }

}
