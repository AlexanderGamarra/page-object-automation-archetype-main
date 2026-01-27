package steps;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.UdemyLoginPage;

public class UdemyLoginSteps {


    private static final Logger LOGGER = LoggerFactory.getLogger(UdemyLoginSteps.class);
    private UdemyLoginPage page;

    public void open() {
        LOGGER.info("Open WebPage");
        page.open();
    }

    public void writeUserName(String userName) {

        LOGGER.info("Write UserName");
        page.userTbx.sendKeys(userName);
    }

    public void writePassword(String password) {
        LOGGER.info("Write Password");
        page.passwordTbx.sendKeys(password);
    }

    public void enterLogInButton() {
        page.logInBtn.click();
    }
}
