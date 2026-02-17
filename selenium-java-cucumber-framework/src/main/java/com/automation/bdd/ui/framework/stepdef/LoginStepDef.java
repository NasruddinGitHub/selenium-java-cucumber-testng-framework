package com.automation.bdd.ui.framework.stepdef;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.automation.bdd.ui.framework.config.ConfigReader;
import com.automation.bdd.ui.framework.pages.LoginPage;
import com.automation.bdd.ui.framework.pages.ProductsPage;
import com.automation.bdd.ui.framework.utils.DriverManager;
import com.automation.bdd.ui.framework.utils.ExcelUtil;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef {

	@Given("I am on login page")
	public void iAmOnLoginPage() {
		DriverManager.getDriver().get(ConfigReader.getProperty("url"));
	}

	@When("I login with valid username and valid password")
	public void iLoginWithValidUsernameAndValidPassword() {
		LoginPage loginPage = new LoginPage();
		loginPage.login("standard_user", "secret_sauce");
	}

	@Then("I should be redirected to products page")
	public void iShouldBeRedirectedToProductsPage() {
		ProductsPage productsPage = new ProductsPage();
		boolean isProductsTitleShown = productsPage.isProductsTitleVisible();
		Assert.assertTrue(isProductsTitleShown, "Products title is not shown");
	}

	@When("I login with {string} username and {string} password")
	public void iLoginWithUsernameAndPassword(String username, String password) {
		LoginPage loginPage = new LoginPage();
		loginPage.login(username, password);
	}

	@Then("I should be able to view username and password mismatch error message in login page")
	public void iShouldBeSeenUsernameAndPasswordMismatchError() {
		LoginPage loginPage = new LoginPage();
		boolean isUsernamePasswordMismatchErrorShown = loginPage.isUsernamePasswordMismatchErrorShown();
		String expectedUsernamePasswordMismatchError = ExcelUtil.getData("LoginTests", "TC_003", 1);
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertTrue(isUsernamePasswordMismatchErrorShown,
				"Username and password mismatch error is not shown");
		softAssert.assertEquals(loginPage.getUsernamePasswordMismatchError(), expectedUsernamePasswordMismatchError);
		softAssert.assertAll();
	}

	@Then("I should view username is required error message")
	public void iShouldViewUsernameIsRequiredError() {
		LoginPage loginPage = new LoginPage();
		boolean isUsernameRequiredErrorShown = loginPage.isUsernameRequiredErrorShown();
		String expectedUsernameRequiredError = ExcelUtil.getData("LoginTests", "TC_006", 1);
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertTrue(isUsernameRequiredErrorShown, "Username required error is not shown");
		softAssert.assertEquals(loginPage.getUsernameRequiredError(), expectedUsernameRequiredError);
		softAssert.assertAll();
	}

	@Then("I should view password is required error message")
	public void iShouldViewPasswordIsRequiredError() {
		LoginPage loginPage = new LoginPage();
		boolean isPasswordRequiredErrorShown = loginPage.isPasswordRequiredErrorShown();
		String expectedPasswordRequiredError = ExcelUtil.getData("LoginTests", "TC_007", 1);
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertTrue(isPasswordRequiredErrorShown, "Password required error is not shown");
		softAssert.assertEquals(loginPage.getPasswordRequiredError(), expectedPasswordRequiredError);
		softAssert.assertAll();
	}

	@Then("I should view lockedout user error message")
	public void iShouldViewLockedoutUserError() {
		LoginPage loginPage = new LoginPage();
		boolean isLockedOutUserErrorShown = loginPage.isLockedOutUserErrorShown();
		String expectedLockedoutUserError = ExcelUtil.getData("LoginTests", "TC_009", 1);
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertTrue(isLockedOutUserErrorShown, "Lockedout error is not shown");
		softAssert.assertEquals(loginPage.getLockedOutUserError(), expectedLockedoutUserError);
		softAssert.assertAll();
	}
}
