package com.automation.bdd.ui.framework.hooks;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import com.automation.bdd.ui.framework.config.ConfigReader;
import com.automation.bdd.ui.framework.utils.DriverManager;
import com.automation.bdd.ui.framework.utils.ExcelUtil;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;

public class ApplicationHooks {

	protected WebDriver driver;

	@Before
	public void setUp() {
		String browser = ConfigReader.getProperty("browser");
		invokeBrowser(browser);
	}

	@After
	public void quitBrowser() {
		getTdDriver().quit();
	}

	public WebDriver getTdDriver() {
		return DriverManager.getDriver();
	}

	private void invokeBrowser(String browser) {
		// 🔹 Disable password manager & breach popup
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);
		boolean incognitoFlag = Boolean.parseBoolean(ConfigReader.getProperty("incognitoMode"));
		boolean headlessFlag = Boolean.parseBoolean(ConfigReader.getProperty("headlessMode"));
		switch (browser.toLowerCase()) {
		case "chrome":
			ChromeOptions co = new ChromeOptions();
			co.setExperimentalOption("prefs", prefs);
			// Optional but useful in automation
			co.addArguments("--disable-notifications");
			co.addArguments("--start-maximized");
			if (incognitoFlag) {
				co.addArguments("--incognito");
			}
			if (headlessFlag) {
				co.addArguments("--headless=new");
			}
			driver = new ChromeDriver(co);
			DriverManager.setDriver(driver);
			break;
		case "edge":
			EdgeOptions eo = new EdgeOptions();
			eo.setExperimentalOption("prefs", prefs);
			// Optional but useful in automation
			eo.addArguments("--disable-notifications");
			eo.addArguments("--start-maximized");
			if (incognitoFlag) {
				eo.addArguments("--inprivate");
			}
			if (headlessFlag) {
				eo.addArguments("--headless=new");
			}
			driver = new EdgeDriver(eo);
			DriverManager.setDriver(driver);
			break;
		case "firefox":
			FirefoxProfile profile = new FirefoxProfile();
			// 🔹 Disable password manager & breach alert popup
			profile.setPreference("signon.rememberSignons", false);
			profile.setPreference("signon.autofillForms", false);
			profile.setPreference("signon.management.page.breach-alerts.enabled", false);
			// 🔹 Disable notifications
			profile.setPreference("dom.webnotifications.enabled", false);
			profile.setPreference("dom.push.enabled", false);
			FirefoxOptions fo = new FirefoxOptions();
			fo.setProfile(profile);
			// Optional but useful in automation
			fo.addArguments("--start-maximized"); // may not always work, so maximize after launch
			if (incognitoFlag) {
				fo.addArguments("--private-window");
			}
			if (headlessFlag) {
				fo.addArguments("-headless");
			}
			driver = new FirefoxDriver(fo);
			DriverManager.setDriver(driver);
			// Firefox maximize best practice
			getTdDriver().manage().window().maximize();
			break;

		default:
			throw new IllegalArgumentException("Given " + browser + " is invalid browser. Please give valid browser.");

		}
	}

	@AfterAll
	public static void tearDown() {
		ExcelUtil.closeExcel();
	}

}