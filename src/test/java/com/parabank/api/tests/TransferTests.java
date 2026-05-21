package com.parabank.api.tests;

import com.parabank.api.base.BaseTest;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TransferTests extends BaseTest {

    @Test
    public void testTransferMoney() {
        System.out.println("TEST: Para Transferi (TC-06)");
        System.out.println("Gönderen Hesap ID: " + accountId);
        System.out.println("Alıcı Hesap ID: 12456 | Tutar: $250");

        given()
                .header("Accept", "application/json")
                .queryParam("fromAccountId", accountId)
                .queryParam("toAccountId", 12456)
                .queryParam("amount", 250)
                .when()
                .post("/transfer")
                .then()
                .statusCode(200)
                .body(notNullValue());

        System.out.println("Durum: Başarılı\n");
    }
}