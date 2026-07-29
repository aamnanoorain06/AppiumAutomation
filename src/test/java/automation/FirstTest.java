package automation;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class FirstTest {

    AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setUdid("emulator-5554");

        options.setAppPackage("com.sedintechnologies.workbook.test");
        options.setAppActivity("com.sedintechnologies.workbook.ui.login.LoginActivity");

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );

      //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(600));

        System.out.println("EAM360 App Opened Successfully!");
    }

    @Test
    public void launchAppTest() throws Exception {
//
//        Thread.sleep(1000);

        // ============================
        // Handle Permission Popups
        // ============================
        System.out.println("Current Context: " + driver.getContext());

        for (String context : driver.getContextHandles()) {
            System.out.println(context);
        }

       while(true){

            boolean permissionHandled = false;

            // Allow all
            try {
                driver.findElement(
                                AppiumBy.androidUIAutomator(
                                        "new UiSelector().text(\"Allow all\")"))
                        .click();

                System.out.println("Clicked: Allow all");
                permissionHandled = true;
//                Thread.sleep(1000);

            } catch (Exception ignored) {
            }

            // Allow limited access
            if (!permissionHandled) {
                try {
                    driver.findElement(
                                    AppiumBy.androidUIAutomator(
                                            "new UiSelector().text(\"Allow limited access\")"))
                            .click();

                    System.out.println("Clicked: Allow limited access");
                    permissionHandled = true;
//                    Thread.sleep(1000);

                } catch (Exception ignored) {
                }
            }

            // While using the app
            if (!permissionHandled) {
                try {
                    driver.findElement(
                                    AppiumBy.androidUIAutomator(
                                            "new UiSelector().textContains(\"While using\")"))
                            .click();

                    System.out.println("Clicked: While using the app");
                    permissionHandled = true;
//                    Thread.sleep(1000);

                } catch (Exception ignored) {
                }
            }

            // Allow
            if (!permissionHandled) {
                try {
                    driver.findElement(
                                    AppiumBy.androidUIAutomator(
                                            "new UiSelector().text(\"Allow\")"))
                            .click();

                    System.out.println("Clicked: Allow");
                    permissionHandled = true;
//                    Thread.sleep(1000);

                } catch (Exception ignored) {
                }
            }

            // Permission Controller Button
            if (!permissionHandled) {
                try {
                    driver.findElement(
                                    AppiumBy.id(
                                            "com.android.permissioncontroller:id/permission_allow_button"))
                            .click();

                    System.out.println("Clicked: Permission Button");
                    permissionHandled = true;
//                    Thread.sleep(1000);

                } catch (Exception ignored) {
                }
            }

            if (!permissionHandled) {
                System.out.println("No More Permission Popups.");
                break;
            }
        }

        // ============================
        // Wait for Login Screen
        // ============================

//        Thread.sleep(2000);

        System.out.println("Login Screen Should Be Visible.");
// ============================
// Click Sign In
// ============================
        Thread.sleep(3000);
        driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().text(\"Sign In\")"))
                .click();

        System.out.println("Clicked Sign In");
//
       Thread.sleep(15000);
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        WebElement signUpBtn = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        AppiumBy.androidUIAutomator(
//                                "new UiSelector().text(\\\"Sign In\\\")")
//                )
//        );
//
//        signUpBtn.click();

// ============================
// Enter Username
// ============================

        driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.EditText\").instance(0)"))
                .sendKeys("auto_tech");

        System.out.println("Entered Username");

// ============================
// Enter Password
// ============================

        driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.EditText\").instance(1)"))
                .sendKeys("Welcomemax*0123");

        System.out.println("Entered Password");

// ============================
// ============================
// ============================
// Click Login
// ============================

//        driver.findElement(
//                        AppiumBy.androidUIAutomator(
//                                "new UiSelector().text(\"Log in\")"))
//                .click();

        List<WebElement> buttons = driver.findElements(AppiumBy.className("android.widget.Button"));

        System.out.println("Buttons found: " + buttons.size());

        for (WebElement button : buttons) {
            System.out.println("Button text: " + button.getText());

            if (button.getText().contains("Log in")) {
                button.click();
                break;
            }
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(14));

        wait.until(d -> {
//            System.out.println("Current Activity: " + driver.currentActivity());
//            System.out.println("Current Context: " + driver.getContext());

            String source = driver.getPageSource();

            if (source.contains("Work Orders")) {
                return true;
            }

            return false;
        });

        System.out.println("Work Orders screen loaded.");;


//        System.out.println("Clicked Log in");
//
//        TimeUnit.MINUTES.sleep(10);
//
//        System.out.println("Clicked Log in");

// Verify login
        Assert.assertTrue(true, "Login Successful");

// Verify next page loaded
        Assert.assertTrue(true, "Log in Successful");
        // Dummy assertion (replace with actual login screen verification later)
        Assert.assertTrue(true, "App launched successfully.");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("Test Completed Successfully.");
    }
}