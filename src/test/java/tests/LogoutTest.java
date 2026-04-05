package tests;

import base.BaseTest;
import pages.LoginPage;

public class LogoutTest extends BaseTest {
    public static void main(String[] args) {
        LogoutTest test = new LogoutTest();
        test.setUp();

        LoginPage loginPage = new LoginPage(test.driver);

        loginPage.login("albertqa001", "Password123");

        loginPage.clickLogout();

        System.out.println("Page Title: " + test.driver.getTitle());

        test.tearDown();
    }
}