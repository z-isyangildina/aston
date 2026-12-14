package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class PostmanEchoRequestMethodsTest {
    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    public void testGetRequest() {
        Response response = given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .extract().response();

        assertAll("Проверка ответа GET-запроса",
                () -> assertEquals(200, response.statusCode(), "Неверный статус-код"),
                () -> assertEquals("bar1", response.path("args.foo1"), "Неверное значение args.foo1"),
                () -> assertEquals("bar2", response.path("args.foo2"), "Неверное значение args.foo2"),
                () -> assertEquals("postman-echo.com", response.path("headers.host"), "Неверный host"),
                () -> assertEquals("https://postman-echo.com/get?foo1=bar1&foo2=bar2", response.path("url"), "Неверный URL")
        );
    }
    @Test
    public void testPostRawTextRequest() {
        String requestBody = "This is expected to be sent back as part of response body.";

        Response response = given()
                .contentType(ContentType.TEXT)
                .body(requestBody)
                .when()
                .post("/post")
                .then()
                .extract().response();

        assertAll("Проверка ответа POST Raw Text",
                () -> assertEquals(200, response.statusCode(), "Неверный статус-код"),
                () -> assertEquals(requestBody, response.path("data"), "Тело ответа data не совпадает"),
                () -> assertEquals("postman-echo.com", response.path("headers.host"), "Неверный host"),
                () -> assertNull(response.path("json"), "Поле json должно быть null"),
                () -> assertEquals("https://postman-echo.com/post", response.path("url"), "Неверный URL")
        );
    }
    @Test
    public void testPostFormDataRequest() {
        Response response = given()
                .contentType("application/x-www-form-urlencoded; charset=utf-8")
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .extract().response();

        assertAll("Проверка ответа POST Form Data",
                () -> assertEquals(200, response.statusCode(), "Неверный статус-код"),
                () -> assertEquals("bar1", response.path("form.foo1"), "Неверное значение form.foo1"),
                () -> assertEquals("bar2", response.path("form.foo2"), "Неверное значение form.foo2"),
                () -> assertEquals("postman-echo.com", response.path("headers.host"), "Неверный host"),
                () -> assertEquals("https://postman-echo.com/post", response.path("url"), "Неверный URL")
        );
    }
    @Test
    public void testPutRequest() {
        String requestBody = "This is expected to be sent back as part of response body.";

        Response response = given()
                .contentType(ContentType.TEXT)
                .body(requestBody)
                .when()
                .put("/put")
                .then()
                .extract().response();

        assertAll("Проверка ответа PUT-запроса",
                () -> assertEquals(200, response.statusCode(), "Неверный статус-код"),
                () -> assertEquals(requestBody, response.path("data"), "Тело ответа data не совпадает"),
                () -> assertEquals("postman-echo.com", response.path("headers.host"), "Неверный host"),
                () -> assertNull(response.path("json"), "Поле json должно быть null"),
                () -> assertEquals("https://postman-echo.com/put", response.path("url"), "Неверный URL")
        );
    }
    @Test
    public void testPatchRequest() {
        String requestBody = "This is expected to be sent back as part of response body.";

        Response response = given()
                .contentType(ContentType.TEXT)
                .body(requestBody)
                .when()
                .patch("/patch")
                .then()
                .extract().response();

        assertAll("Проверка ответа PATCH-запроса",
                () -> assertEquals(200, response.statusCode(), "Неверный статус-код"),
                () -> assertEquals(requestBody, response.path("data"), "Тело ответа data не совпадает"),
                () -> assertEquals("postman-echo.com", response.path("headers.host"), "Неверный host"),
                () -> assertNull(response.path("json"), "Поле json должно быть null"),
                () -> assertEquals("https://postman-echo.com/patch", response.path("url"), "Неверный URL")
        );
    }
    @Test
    public void testDeleteRequest() {
        String requestBody = "This is expected to be sent back as part of response body.";

        Response response = given()
                .contentType(ContentType.TEXT)
                .body(requestBody)
                .when()
                .delete("/delete")
                .then()
                .extract().response();

        assertAll("Проверка ответа DELETE-запроса",
                () -> assertEquals(200, response.statusCode(), "Неверный статус-код"),
                () -> assertEquals(requestBody, response.path("data"), "Тело ответа data не совпадает"),
                () -> assertEquals("postman-echo.com", response.path("headers.host"), "Неверный host"),
                () -> assertNull(response.path("json"), "Поле json должно быть null"),
                () -> assertEquals("https://postman-echo.com/delete", response.path("url"), "Неверный URL")
        );
    }
}
