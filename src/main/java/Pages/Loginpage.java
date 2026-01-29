package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
    @FindBy (xpath = "//input[@placeholder='Username']")
    private WebElement user_name;
    @FindBy (xpath = "//input[@id='password']")
    private WebElement pass_word;
    @FindBy (xpath = "//input[@type='submit']")
    private WebElement  login_button;
    @FindBy (xpath = "//div[@class='app_logo']")
    private WebElement logo;

   public Loginpage(WebDriver driver)
   {
       PageFactory.initElements(driver, this);
   }
   public void us(String username)
   {
       user_name.sendKeys(username);
   }
   public void pass(String password)
   {
       pass_word.sendKeys(password);
   }
   public void login()
   {
       login_button.click();
   }
public String getSwagLabHomePageText()
{
    String actual=logo.getText();
    return actual;
}
}
