package com.prueba.tasks;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class ShazamTasks {

    private static final String BASE_URL = "https://shazam.p.rapidapi.com";
    private static final String API_KEY = "80c91f90e7msh0c37d45f8c91e54p18258ejsn8d96f501bbf2";

    public static Response getSongDetails(String trackId) {
        return given()
            .header("x-rapidapi-key", API_KEY)
            .header("x-rapidapi-host", "shazam.p.rapidapi.com")
            .when()
            .get(BASE_URL + "/songs/v2/get-details?id=" + trackId + "&l=en-US")
            .then()
            //.statusCode(200)
            .extract().response();
    }

    public static Response detectSong(String lyrics) {
        return given()
            .header("x-rapidapi-key", API_KEY)
            .header("x-rapidapi-host", "shazam.p.rapidapi.com")
            .header("Content-Type", "text/plain")
            .body(lyrics)
            .when()
            .post(BASE_URL + "/songs/detect")
            .then()
            //.statusCode(200)
            .extract().response();
    }
}



