package com.parabank.api.tests;

import com.parabank.api.base.BaseTest;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class AccountTests extends BaseTest {

    @Test(priority = 1)
    public void testGetCustomerAccounts() {
        System.out.println("TEST: Müşteri Hesaplarını Listeleme (TC-03)");

        accountId = given()
                .header("Accept", "application/json")
                .pathParam("id", customerId)
                .when()
                .get("/customers/{id}/accounts")
                .then()
                .statusCode(200)
                .body("isEmpty()", is(false))
                .extract()
                .path("[0].id");

        System.out.println("Seçilen İlk Hesap ID: " + accountId);
        System.out.println("Durum: Başarılı\n");
    }

    @Test(priority = 2)
    public void testGetAccountDetails() {
        System.out.println("TEST: Hesap Detaylarını İnceleme (TC-04)");
        System.out.println("Sorgulanan Hesap ID: " + accountId);

        given()
                .header("Accept", "application/json")
                .pathParam("id", accountId)
                .when()
                .get("/accounts/{id}")
                .then()
                .statusCode(200)
                .body("id", is(accountId))
                .body("balance", notNullValue())
                .body("type", notNullValue());

        System.out.println("Durum: Başarılı\n");
    }

    @Test(priority = 3)
    public void testGetAccountTransactions() {
        System.out.println("TEST: Hesap Hareketlerini Listeleme (TC-05)");

        given()
                .header("Accept", "application/json")
                .pathParam("id", accountId)
                .when()
                .get("/accounts/{id}/transactions")
                .then()
                .statusCode(200)
                .body("isEmpty()", is(false));

        System.out.println("Durum: Başarılı\n");
    }
}