package herokuapp.basetest;

import java.time.Duration;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import utility.DriverFactory;

public class BaseTest {

    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {

        try {
            Reporter.log("Launching browser: " + browser, true);

            DriverFactory.initDriver(browser);

            if (DriverFactory.getDriver() == null) {
                throw new RuntimeException("Driver is NULL after initialization");
            }

            DriverFactory.getDriver().manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));
            DriverFactory.getDriver().manage().window().maximize();

            DriverFactory.getDriver()
                    .get("https://the-internet.herokuapp.com/");

            Reporter.log("Application launched successfully", true);

        } catch (Exception e) {
            Reporter.log("ERROR in BaseTest.setUp(): " + e.getMessage(), true);
            e.printStackTrace();
            throw new RuntimeException("BaseTest setup failed", e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        try {
            Reporter.log("Closing browser", true);
            DriverFactory.quitDriver();
        } catch (Exception e) {
            Reporter.log("ERROR in tearDown(): " + e.getMessage(), true);
        }
    }
}
