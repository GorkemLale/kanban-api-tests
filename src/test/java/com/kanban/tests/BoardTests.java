package com.kanban.tests;

import io.restassured.response.Response;
import org.junit.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

/**
 * BoardTests - Board endpoint'lerini test eder
 * BaseTest'ten miras alır, ortak ayarları kullanır
 */
public class BoardTests extends BaseTest {  // inheritasyoooon. Burada dosya adı = Sınıf adı olmak zorunda. Çünkü az önce sonuna s takısı koymadığım için hata aldım ;)
    
    /**
     * TEST 1: Tüm board'ları getir (GET)
     * Endpoint: GET /api/boards
     */
    @Test
    public void testGetAllBoards() {
        System.out.println("\n📋 TEST: Tüm board'ları getir");
        
        given()  // Hazırlık aşamasııı. normalde bu kısımda her testte alta uzun uzun baseUri, header falan yazardık ama burada BaseTest'ten ön tanımlı specification'ları kullanıyoruz.
            .spec(requestSpec)  // BaseTest'teki ayarları kullan
        .when()
            .get("/boards")  // GET isteği at. önünde prefix vaaaar, biz bunu BaseTest'te tanımladık.
        .then()
            .spec(responseSpec)  // BaseTest'teki kontrolleri kullan. sadece expectContentType'ı tanımlamıştık :)
            .statusCode(200)     // ✅ Status code 200 olmalı
            .body("success", equalTo(true))  // ✅ success: true olmalı
            .body("data", notNullValue())    // ✅ data var olmalı
            .time(lessThan(2000L));          // ✅ 2 saniyeden hızlı olmalı  // Ahan da buradaki L harfi long değişken için. Burada C#'a benzerlik görüyorum.
        
        System.out.println("✅ Test başarılı!");
    }
    
    /**
     * TEST 2: Yeni board oluştur (POST)
     * Endpoint: POST /api/boards
     */
    @Test
    public void testCreateBoard() {
        System.out.println("\n📝 TEST: Yeni board oluştur");
        
        // Request body hazırla
        String requestBody = "{"
            + "\"title\": \"Test Board\","
            + "\"description\": \"REST Assured ile oluşturuldu\","
            + "\"color\": \"#6A6DCD\""
            + "}";
        
        given()
            .spec(requestSpec)
            .body(requestBody)  // ✅ Request body ekle
        .when()
            .post("/boards")    // POST isteği at
        .then()
            .spec(responseSpec)
            .statusCode(201)    // ✅ Status code 201 (Created) olmalı
            .body("success", equalTo(true))              // ✅ success kontrolü
            .body("data.title", equalTo("Test Board"))   // ✅ Title doğru mu?  NESSSTEED (iç içe) nokta notasyonu
            .body("data.color", equalTo("#6A6DCD"))      // ✅ Color doğru mu?
            .body("data.id", notNullValue())             // ✅ ID oluşturulmuş mu?
            .time(lessThan(2000L));                      // ✅ Hız kontrolü
        
        System.out.println("✅ Test başarılı!");
    }
}