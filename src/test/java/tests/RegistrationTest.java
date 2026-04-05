package tests;

import base.BaseTest;
import pages.RegisterPage;

public class RegistrationTest extends BaseTest {
    public static void main(String[] args) {
        RegistrationTest test = new RegistrationTest();
        test.setUp();

        try {
            RegisterPage registerPage = new RegisterPage(test.driver);
            registerPage.clickRegisterLink();

            registerPage.registerUser(
                    "Albert",
                    "Demo",
                    "Ormoc City",
                    "Ormoc",
                    "Leyte",
                    "6541",
                    "09123456789",
                    "123456789",
                    "albertqa002",
                    "Password123"
            );

            String expectedTitle = "ParaBank | Customer Created";
            String actualTitle = test.driver.getTitle();

            System.out.println("Expected Title: " + expectedTitle);
            System.out.println("Actual Title: " + actualTitle);

            if (actualTitle.equals(expectedTitle)) {
                System.out.println("TEST PASSED");
            } else {
                System.out.println("TEST FAILED");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED - Exception occurred");
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}