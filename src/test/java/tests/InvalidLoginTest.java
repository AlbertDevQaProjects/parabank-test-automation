package tests;

import base.BaseTest;
import pages.LoginPage;

public class InvalidLoginTest extends BaseTest {
    public static void main(String[] args) {
        InvalidLoginTest test = new InvalidLoginTest();
        test.setUp();

        LoginPage loginPage = new LoginPage(test.driver);
        loginPage.login("wronguser", "wrongpass");

        System.out.println("Error Message: " + loginPage.getErrorMessage());

        test.tearDown();
    }
}