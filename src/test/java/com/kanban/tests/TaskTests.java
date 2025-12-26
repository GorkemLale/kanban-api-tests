package com.kanban.tests;

import io.restassured.response.Response;
import org.junit.BeforeClass;
import org.junit.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

/**
 * TaskTests - Task endpoint'lerini test eder
 */
public class TaskTests extends BaseTest {
    
    private static String testBoardId;  // Test için board ID'si
    
    /**
     * Testlerden önce bir test board'u oluştur
     */
    @BeforeClass
    public static void createTestBoard() {
        System.out.println("\n🏗️  Test board'u oluşturuluyor...");
        
        String boardBody = "{"
            + "\"title\": \"Task Test Board\","
            + "\"description\": \"Task testleri için\","
            + "\"color\": \"#307FE2\""
            + "}";
        
        Response response = given()
            .spec(requestSpec)
            .body(boardBody)
        .when()
            .post("/boards")
        .then()
            .statusCode(201)
            .extract()
            .response();
        
        // Board ID'sini kaydet
        testBoardId = response.jsonPath().getString("data.id");
        System.out.println("✅ Test board oluşturuldu: " + testBoardId);
    }
    
    /**
     * TEST 1: Board'daki tüm task'ları getir (GET)
     * Endpoint: GET /api/tasks/:boardId
     */
    @Test
    public void testGetAllTasks() {
        System.out.println("\n📋 TEST: Tüm task'ları getir");
        
        given()
            .spec(requestSpec)
        .when()
            .get("/tasks/" + testBoardId)
        .then()
            .spec(responseSpec)
            .statusCode(200)                      // ✅ Status code
            .body("success", equalTo(true))       // ✅ Success kontrolü
            .body("data", notNullValue())         // ✅ Data var
            .time(lessThan(2000L));               // ✅ Hız kontrolü
        
        System.out.println("✅ Test başarılı!");
    }
    
    /**
     * TEST 2: Yeni task oluştur (POST)
     * Endpoint: POST /api/tasks/:boardId
     */
    @Test
    public void testCreateTask() {
        System.out.println("\n📝 TEST: Yeni task oluştur");
        
        String taskBody = "{"
            + "\"title\": \"Test Task\","
            + "\"description\": \"REST Assured ile oluşturuldu\","
            + "\"status\": \"todo\","
            + "\"priority\": \"high\","
            + "\"color\": \"#D93535\""
            + "}";
        
        given()
            .spec(requestSpec)
            .body(taskBody)                      // ✅ Request body
        .when()
            .post("/tasks/" + testBoardId)
        .then()
            .spec(responseSpec)
            .statusCode(201)                              // ✅ Status code
            .body("success", equalTo(true))               // ✅ Success
            .body("data.title", equalTo("Test Task"))     // ✅ Title doğru
            .body("data.status", equalTo("todo"))         // ✅ Status doğru
            .body("data.priority", equalTo("high"))       // ✅ Priority doğru
            .body("data.boardId", equalTo(testBoardId))   // ✅ BoardId doğru
            .time(lessThan(2000L));                       // ✅ Hız kontrolü
        
        System.out.println("✅ Test başarılı!");
    }
    
    /**
     * TEST 3: Geçersiz status ile task oluşturma (Negatif Test)
     */
    @Test
    public void testCreateTaskWithInvalidStatus() {
        System.out.println("\n❌ TEST: Geçersiz status ile task oluştur");
        
        String invalidTaskBody = "{"
            + "\"title\": \"Invalid Task\","
            + "\"status\": \"invalid_status\","  // Geçersiz status
            + "\"priority\": \"medium\","
            + "\"color\": \"#6A6DCD\""
            + "}";
        
        given()
            .spec(requestSpec)
            .body(invalidTaskBody)
        .when()
            .post("/tasks/" + testBoardId)
        .then()
            .statusCode(400)                     // ✅ Hata kodu 400 olmalı
            .body("success", equalTo(false))     // ✅ Success false olmalı
            .time(lessThan(2000L));
        
        System.out.println("✅ Negatif test başarılı!");
    }
}