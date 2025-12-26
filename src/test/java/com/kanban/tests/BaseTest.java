package com.kanban.tests;  // Dizin yapısıyla eşleşmeli, yoksa nanay

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.BeforeClass;  // ahan da buradan before annoteyşın'ını alıyoruz.

/**
 * BaseTest - Tüm test sınıflarının miras alacağı ana sınıf
 * Ortak ayarlar burada yapılır
 */
public class BaseTest {
    
    // Tüm testler bu değişkenleri kullanabilir  // Yani protected olması ileride tanımlayacağımız BoardTests, TaskTests gibi alt sınıfların erişebilmesini sağlıyor. static olması da tüm testlerin aynı değişkenleri kullanmasını sağlar. Yani nesneye değil sınıfa aittir. Böylece alandan tasarruf ederiz. Her objede yeni değişkenler oluşturulmaz yani.
    protected static RequestSpecification requestSpec;  // her istek için varsayılan ayarlar
    protected static ResponseSpecification responseSpec;  // her yanıt için varsayılan kontroller
    
    /**
     * @BeforeClass - Bu metod TÜM testlerden ÖNCE bir kez çalışır
     * Burada ortak ayarları yapıyoruz
     */
    @BeforeClass
    public static void setup() {
        
        // Base URI ayarla (Backend'in çalıştığı adres)
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 5000;  // Backend port'u
        RestAssured.basePath = "/api";  // API base path
        // Yani üsttekinde özetle bir prefix yani ön ek tanımlıyoruz gibisinden bişeee
        
        // Request Specification (İstek için varsayılan ayarlar)
        requestSpec = new RequestSpecBuilder()
            .setContentType(ContentType.JSON)  // Her istekte JSON gönder  // Yani Content-Type: application/json header'ı ekler.
            .setAccept(ContentType.JSON)       // JSON yanıt bekle
            .build();
        
        // Response Specification (Yanıt için varsayılan kontroller)
        responseSpec = new ResponseSpecBuilder()
            .expectContentType(ContentType.JSON)  // Yanıt JSON olmalı
            .build();
        
        // Logları açalım (istekleri ve yanıtları görmek için)
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();  // sıkıntı olursa request ve response'u yazdıracak. debug için göreceğiz hatayı yani.
        
        System.out.println("=================================================");
        System.out.println("Test Ortamı Hazır!");
        System.out.println("Base URL: " + RestAssured.baseURI + ":" + RestAssured.port + RestAssured.basePath);
        System.out.println("=================================================");
    }
}