package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.BillPayPage;

public class BillPayTest extends BaseTest {
    public static void main(String[] args) {
        BillPayTest test = new BillPayTest();
        test.setUp();

        LoginPage loginPage = new LoginPage(test.driver);
        loginPage.login("albertqa001", "Password123");

        BillPayPage billPayPage = new BillPayPage(test.driver);
        billPayPage.openBillPay();
        billPayPage.payBill();

        String actualMessage = billPayPage.getSuccessMessage();
        String expectedMessage = "Bill Payment Complete";

        System.out.println("Expected Message: " + expectedMessage);
        System.out.println("Actual Message: " + actualMessage);

        if (actualMessage.equals(expectedMessage)) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }

        //test.tearDown();
    }
}