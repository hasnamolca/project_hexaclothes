package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddToCartPage;

public class AddToCartTest extends BaseTest {

    @Test(priority = 8)
    public void verifyAddToCartButton() {

        AddToCartPage cart = new AddToCartPage(driver);

        cart.clickAddToCart();

        System.out.println("Add to Cart button clicked successfully.");
    }


    @Test(priority = 9)
    public void verifyAddToCartButtonDisplayed() {

        AddToCartPage cart = new AddToCartPage(driver);

        boolean displayed = cart.isAddToCartButtonDisplayed();

        Assert.assertTrue(
                displayed,
                "Add to Cart button is not displayed."
        );

        System.out.println("Add to Cart button displayed successfully.");
    }


    @Test(priority = 10)
    public void verifyAddToCartButtonsAvailable() {

        AddToCartPage cart = new AddToCartPage(driver);

        int count = cart.getAddToCartButtonCount();

        System.out.println("Total Add to Cart buttons: " + count);

        Assert.assertTrue(
                count > 0,
                "No Add to Cart buttons found."
        );
    }


    @Test(priority = 11)
    public void verifyMultipleAddToCartButtons() {

        AddToCartPage cart = new AddToCartPage(driver);

        int count = cart.getAddToCartButtonCount();

        System.out.println(
                "Number of products with Add to Cart button: " + count
        );

        Assert.assertTrue(
                count > 1,
                "Multiple Add to Cart buttons were not found."
        );
    }


    @Test(priority = 12)
    public void verifyAddToCartPageObjectCreated() {

        AddToCartPage cart = new AddToCartPage(driver);

        Assert.assertNotNull(
                cart,
                "AddToCartPage object was not created."
        );

        System.out.println("AddToCartPage object created successfully.");
    }
}