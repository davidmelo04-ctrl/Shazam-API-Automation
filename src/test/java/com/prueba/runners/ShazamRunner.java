package com.prueba.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = {"src/test/resources/features"},
    glue = {"com.prueba.stepdefinitions"},
    tags = "@shazam or @api",
    plugin = {"pretty", "json:target/cucumber.json"}
)
public class ShazamRunner {}
