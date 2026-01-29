package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout {
    @FindBy (xpath = "//input[@placeholder='First Name']")
    private WebElement FirstName;
    @FindBy (xpath = "//input[@placeholder='Last Name']")
    private WebElement LastName;
    @FindBy (xpath = "//input[@placeholder='Zip/Postal Code']")
    private WebElement code;
    @FindBy (xpath = "//input[@type='submit']")
    private WebElement submit;
    @FindBy (xpath = "//button[@data-test='finish']")
    private WebElement finish;
    @FindBy (xpath = "//h2[text()='Thank you for your order!']")
    private WebElement  Message;

    public Checkout(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }
    public void setFirstName(String firstname)
    {
        FirstName.sendKeys(firstname);
    }
    public  void setLastName(String lastname)
    {
        LastName.sendKeys(lastname);
    }
    public void setCode(String pincode)
    {
        code.sendKeys(pincode);
    }
    public void clickSubmit()
    {
        submit.click();
    }
    public void clickFinish()
    {
        finish.click();
    }
    public String msg()
    {
        String actual=Message.getText();
            return actual;
    }

}
