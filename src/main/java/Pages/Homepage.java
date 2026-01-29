package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
    @FindBy (xpath = "//button[@id='add-to-cart-sauce-labs-backpack']")
    private WebElement bag;
    @FindBy (xpath = "//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']")
    private WebElement laight;
    @FindBy (xpath = "//a[@class='shopping_cart_link']")
    private WebElement buybutton;
    @FindBy (xpath = "//button[contains(@class,'btn btn_action btn_medium')]")
    private WebElement checkout;
    public Homepage(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }
    public void add1()
    {
        bag.click();
    }
    public void add2()
    {
        laight.click();
    }
    public void button()
    {
        buybutton.click();
    }
    public void check()
    {
        checkout.click();
    }


}
