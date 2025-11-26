package com.metlife.runner;
//configure the feature folder and stepdefn glue details

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/feature"}
        ,glue = {"com.metlife.steps","com.metlife.hooks"}
        ,plugin = {"pretty","html:target/cucumber-report.html"}
//        ,dryRun = true
        ,tags = "@new"
)

public class Runner extends AbstractTestNGCucumberTests {
}
