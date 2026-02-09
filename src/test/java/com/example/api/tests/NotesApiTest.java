package com.example.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class NotesApiTest {
//sidhu and neetu
    static {
        RestAssured.baseURI = "http://localhost:9090";
    }

    static int noteId;

    // GET all notes
    @Test(priority = 1)
    public void getAllNotes() {
        given()
        .when()
            .get("/note")
        .then()
            .statusCode(200)
            .body("$", notNullValue());
    }

    // CREATE note
    @Test(priority = 2)
    public void addNote() {

        given()
            .contentType(ContentType.JSON)
            .body("{\"title\":\"Automation Note\",\"description\":\"Created by automation\"}")
        .when()
            .post("/note")
        .then()
            .statusCode(200);

        // Fetch ID of newly created note
        Response response =
        given()
        .when()
            .get("/note")
        .then()
            .extract().response();

        noteId = response.jsonPath().getInt("[0].id");
    }

    // UPDATE note                                            
    @Test(priority = 3)
    public void updateNote() {

        given()
            .contentType(ContentType.JSON)
            .body("{\"title\":\"Updated Automation\",\"description\":\"Updated via PUT\"}")
        .when()
            .put("/note/" + noteId)
        .then()
            .statusCode(200);
    }

    // DELETE note
    @Test(priority = 4)
    public void deleteNote() {

        given()
        .when()
            .delete("/note/" + noteId)
        .then()
            .statusCode(200);
    }
}

