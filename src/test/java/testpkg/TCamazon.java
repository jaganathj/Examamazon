package testpkg;

import basepkg.BCamazon;
import pagepkg.*;
import utilspkg.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class TCamazon extends BCamazon {

    @Test
    public void amazonFlow() throws Exception {

        HomePage home = new HomePage(driver);
        home.searchLaptop();

        SearchPage search = new SearchPage(driver);
        search.clickFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.switchWindow();
        product.addToCart();

        Assert.assertEquals(product.getCartCount(), "1");

        driver.findElement(By.id("nav-cart")).click();

        CartPage cart = new CartPage(driver);
        cart.removeProduct();

        Assert.assertTrue(cart.isCartEmpty());

        ScreenshotUtil.capture(driver);
    }
}