package com.automation.bdd.ui.framework.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = { "src/test/resources/sauce-demo-ui-features" }, glue = {
		"com.automation.bdd.ui.framework.hooks",
		"com.automation.bdd.ui.framework.stepdef" }, plugin = { "pretty" }, tags = "@Negative1")
public class AbcSmokeTestRunner extends AbstractTestNGCucumberTests {

}
