package com.prueba.stepdefinitions;

import com.prueba.tasks.ShazamTasks;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ShazamSteps {

    private Response lastResponse;

    @Given("User has Shazam API credentials")
    public void userHasCredentials() {
        // Key configurada en Tasks
    }

    @When("User requests song details for {string}")
    public void userRequestsSongDetails(String trackId) {
        lastResponse = ShazamTasks.getSongDetails(trackId);
    }

    @When("User detects song {string}")
    public void userDetectsSong(String lyrics) {
        lastResponse = ShazamTasks.detectSong(lyrics);
    }

    @Then("response status is {int}")
    public void statusIs(int code) {
        int status = lastResponse.getStatusCode();
        System.out.println("Status: " + status);
        if (status != 204) { 
            System.out.println("Body preview: " + lastResponse.asString().substring(0, Math.min(500, lastResponse.asString().length())) + "...");
        }
        assertThat(status, is(code));
    }

    @Then("response contains track title")
    public void containsTitle() {
        String artist = lastResponse.jsonPath().getString("data[0].attributes.artistName");
        String album = lastResponse.jsonPath().getString("data[0].attributes.albumName");
        
        System.out.println("Artist: " + artist + ", Album: " + album);
        assertThat(artist, notNullValue());
        assertThat(album, notNullValue());
    }
}






