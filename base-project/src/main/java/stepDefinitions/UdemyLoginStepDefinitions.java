package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import steps.UdemyLoginSteps;

public class UdemyLoginStepDefinitions {

    @Steps
    UdemyLoginSteps udemyLoginSteps;

    @When("enter to the main website")
    public void enterToTheMainWebsite() {
        udemyLoginSteps.open();
    }


    @When("write username {string}")
    public void writeUsername(String userName) {udemyLoginSteps.writeUserName(userName);}

    @And("write password {string}")
    public void writePassword(String password) {udemyLoginSteps.writePassword(password);}

    @Then("press the login button")
    public void pressTheLoginButton() {udemyLoginSteps.enterLogInButton();}
}
