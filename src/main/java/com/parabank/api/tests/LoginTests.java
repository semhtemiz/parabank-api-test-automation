package com.parabank.api.tests;

import com.parabank.api.base.BaseTest;
import com.parabank.api.utils.ConfigReader;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class LoginTests extends BaseTest {

    @Test
    public void testLoginSuccess() {
        System.out.println("TEST: Kullanıcı Girişi (TC-01)");

        String user = ConfigReader.getProperty("username");
        String pass = ConfigReader.getProperty("password");

        customerId = given()
                .header("Accept", "application/json")
                .when()
                .get("/login/" + user + "/" + pass)
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .time(lessThan(5000L))
                .extract()
                .path("id");

        System.out.println("Bulunan Müşteri ID: " + customerId);
        System.out.println("Durum: Başarılı\n");
    }
}