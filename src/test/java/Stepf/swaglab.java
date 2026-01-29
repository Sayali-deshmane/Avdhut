package Stepf;

import Core.Driverfactory;
import Pages.Checkout;
import Pages.Homepage;
import Pages.Loginpage;
import Utility.Utils;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;

public class swaglab {
    Loginpage login = new Loginpage(Driverfactory.driver);
    Homepage home = new Homepage(Driverfactory.driver);
    Checkout check=new Checkout(Driverfactory.driver);
    @Given("user is on loginpage")
    public void user_is_on_loginpage() throws IOException {
        String URLvalue= Utils.getpfdata("URL");
        Driverfactory.driver.get(URLvalue);

    }
    @When("user enter user {string}")
    public void user_enter_user(String UNkey) throws IOException {
        String Uvalue=Utils.getpfdata(UNkey);
        login.us(Uvalue);

    }
    @When("user enter {string}")
    public void user_enter(String Passkey) throws IOException {
        String passvalue=Utils.getpfdata(Passkey);
        login.pass(passvalue);

    }
    @When("user click login button")
    public void user_click_login_button() {
        login.login();
    }

    @Then("user is on add to cart page verify with {string}")
    public void userIsOnAddToCartPageVerifyWith(String text) {
        String textt= login.getSwagLabHomePageText();
        Assert.assertEquals(textt,text);

    }

    @Given("is on homepage")
    public void isOnHomepage() {
        System.out.println("Is on homepage");
    }

    @When("user is click on first product")
    public void userIsClickOnFirstProduct() {
        home.add1();
    }

    @And("user is click on second product")
    public void userIsClickOnSecondProduct() {
        home.add2();
    }

    @Then("user click on buy button")
    public void userClickOnBuyButton() {
        home.button();
    }

    @And("wait for {int} second")
    public void waitForSecond(int int1) throws InterruptedException {
        Thread.sleep(int1*2000);
    }

    @And("user is click on checkout button")
    public void userIsClickOnCheckoutButton() {
        home.check();
    }

    @And("user enter firstname {string}")
    public void userEnterFirstname(String fn) {
        check.setFirstName(fn);
    }

    @And("user enter lastname {string}")
    public void userEnterLastname(String l) {
        check.setLastName(l);
    }

    @And("user enter pincode {string}")
    public void userEnterPincode(String pinn) {
        check.setCode(pinn);
    }

    @And("user click on submit button")
    public void userClickOnSubmitButton() {
        check.clickSubmit();
    }

    @And("user click on finish button")
    public void userClickOnFinishButton() {
        check.clickFinish();
    }

    @And("user should visible {string}")
    public void userShouldVisible(String MSG) {
        String act=check.msg();
        Assert.assertEquals(act,MSG);


    }
}
