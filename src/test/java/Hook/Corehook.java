package Hook;

import Core.Driverfactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Corehook {
    @Before
    public void openbrowser()
    {
        Driverfactory.InitializeBrowser("chrome");
    }
    @After
    public void closebrowser()
    {
        Driverfactory.driver.quit();
    }
}
