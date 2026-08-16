package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    // ---------------------------------------------------------
    // TEST 1 - Verify Product Added To Cart
    // ---------------------------------------------------------

    @Test(priority = 1)
    public void verifyProductAddedToCart() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.openHomePage();

        product.clickFirstProduct();

        cart.clickAddToCart();

        cart.openCart();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart"),
                "Cart page was not opened."
        );

        Assert.assertTrue(
                cart.isProductPresent(),
                "Product is not present in cart."
        );

        System.out.println("Product added to cart successfully.");
    }


    // ---------------------------------------------------------
    // TEST 2 - Verify Cart Page Opens
    // ---------------------------------------------------------

    @Test(priority = 2)
    public void verifyCartPageOpens() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.openHomePage();

        product.clickFirstProduct();

        cart.clickAddToCart();

        cart.openCart();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/cart"),
                "Cart page did not open."
        );

        System.out.println("Cart page opened successfully.");
    }


    // ---------------------------------------------------------
    // TEST 3 - Verify Product Is Present In Cart
    // ---------------------------------------------------------

    @Test(priority = 3)
    public void verifyProductPresentInCart() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.openHomePage();

        product.clickFirstProduct();

        cart.clickAddToCart();

        cart.openCart();

        Assert.assertTrue(
                cart.isProductPresent(),
                "Product is not displayed in cart."
        );

        System.out.println("Product is displayed in cart successfully.");
    }


    // ---------------------------------------------------------
    // TEST 4 - Verify Checkout Button
    // ---------------------------------------------------------

    @Test(priority = 4)
    public void verifyCheckoutButtonDisplayed() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.openHomePage();

        product.clickFirstProduct();

        cart.clickAddToCart();

        cart.openCart();

        Assert.assertTrue(
                cart.isCheckoutButtonVisible(),
                "Proceed to Checkout button is not displayed."
        );

        System.out.println("Proceed to Checkout button displayed successfully.");
    }


    // ---------------------------------------------------------
    // TEST 5 - Verify Cart URL
    // ---------------------------------------------------------

    @Test(priority = 5)
    public void verifyCartURL() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.openHomePage();

        product.clickFirstProduct();

        cart.clickAddToCart();

        cart.openCart();

        String currentURL = driver.getCurrentUrl();

        System.out.println("Cart URL: " + currentURL);

        Assert.assertTrue(
                currentURL.contains("/cart"),
                "Current URL does not contain /cart."
        );
    }


    // ---------------------------------------------------------
    // TEST 6 - Verify Cart Contains Product
    // ---------------------------------------------------------

    @Test(priority = 6)
    public void verifyCartContainsProduct() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.openHomePage();

        product.clickFirstProduct();

        cart.clickAddToCart();

        cart.openCart();

        Assert.assertTrue(
                cart.isProductPresent(),
                "Cart does not contain the added product."
        );

        System.out.println("Cart contains the added product.");
    }


    // ---------------------------------------------------------
    // TEST 7 - Verify Checkout Button Can Be Clicked
    // ---------------------------------------------------------

    @Test(priority = 7)
    public void verifyCheckoutButtonCanBeClicked() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.openHomePage();

        product.clickFirstProduct();

        cart.clickAddToCart();

        cart.openCart();

        Assert.assertTrue(
                cart.isCheckoutButtonVisible(),
                "Checkout button is not visible."
        );

        cart.clickCheckout();

        System.out.println("Checkout button clicked successfully.");
    }


    // ---------------------------------------------------------
    // TEST 8 - Verify Cart Page Has Cart Text
    // ---------------------------------------------------------

    @Test(priority = 8)
    public void verifyCartPageContainsCartText() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.openHomePage();

        product.clickFirstProduct();

        cart.clickAddToCart();

        cart.openCart();

        Assert.assertTrue(
                driver.getPageSource()
                        .toLowerCase()
                        .contains("cart"),
                "Cart text was not found on the page."
        );

        System.out.println("Cart text found successfully.");
    }
}