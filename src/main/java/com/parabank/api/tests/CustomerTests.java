package com.parabank.api.tests;

import com.parabank.api.base.BaseTest;
import com.parabank.api.models.Customer;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class CustomerTests extends BaseTest {

    @Test
    public void testGetCustomerDetails() {

        System.out.println("TEST: Müşteri Detaylarını Getirme (TC-02)");
        System.out.println("İstek atılan Müşteri ID: " + customerId);

        Customer customer = given()
                .header("Accept", "application/json")
                .pathParam("id", customerId)
                .when()
                .get("/customers/{id}")
                .then()
                .statusCode(200)
                .extract()
                .as(Customer.class);

        System.out.println("Gelen Müşteri: " + customer.getFirstName() + " " + customer.getLastName());
        System.out.println("Müşteri SSN: " + customer.getSsn());

        Assert.assertEquals(customer.getId(), customerId, "Gelen ID ile sorgulanan ID eşleşmiyor");
        Assert.assertNotNull(customer.getFirstName(), "Müşterinin ismi null olamaz");
        Assert.assertEquals(customer.getFirstName(), "John", "Beklenen müşteri adı John olmalı");
        Assert.assertNotNull(customer.getSsn(), "Müşterinin kimlik numarası eksik");

        System.out.println("Durum: Başarılı\n");
    }
}