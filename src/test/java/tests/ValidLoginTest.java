package tests;

import base.BaseTest;
import pages.LoginPage;

public class ValidLoginTest extends BaseTest {
    public static void main(String[] args) {
        ValidLoginTest test = new ValidLoginTest();
        test.setUp();

        try {
            LoginPage loginPage = new LoginPage(test.driver);
            loginPage.login("albertqa001", "Password123");

            String expectedTitle = "ParaBank | Accounts Overview";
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