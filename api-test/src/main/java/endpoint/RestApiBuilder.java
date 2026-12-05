package endpoint;

import config.ApiProperties;
import io.restassured.filter.log.ErrorLoggingFilter;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class RestApiBuilder {

    RequestSpecification rs;

    public RestApiBuilder() {
        rs = given();
    }

    public static RestApiBuilder getBuilder() {
        return new RestApiBuilder();
    }

    public static RestApiBuilder getBuilder(String url) {
        return new RestApiBuilder().setURL(url);
    }

    public static RequestSpecification getBaseRS() {
        RequestSpecification rs;

        String url = ApiProperties.apiConfig.url();
        String path = "/goods";
        String login = ApiProperties.apiConfig.login();
        String password = ApiProperties.apiConfig.password();

        rs = getBuilder(url)
                .setBasePath(path)
                .addAuth(login, password)
                .getRS();

        switch (ApiProperties.apiConfig.logMode()) {
            case ALL:
                // Логирует запрос и ответ
                rs.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
                break;
            case FAIL:
                // Логирует запрос и ответ ТОЛЬКО если упала проверка в .then()
                rs.filter(new ErrorLoggingFilter());
                break;
            case NONE:
                break;
        }

        return rs;
    }

    public RestApiBuilder setURL(String url) {
        rs = this.rs.baseUri(url);

        return this;
    }

    public RestApiBuilder addAuth(String login, String password) {
        rs = rs.auth().basic(login, password);

        return this;
    }

    public RestApiBuilder addCookie(String name, String value) {
        rs = rs.cookies(Map.of(name, value));

        return this;
    }

    public RestApiBuilder setBasePath(String path) {
        rs = rs.basePath(path);

        return this;
    }

    public RequestSpecification getRS() {
        return rs;
    }

}
