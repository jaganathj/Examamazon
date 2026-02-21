package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PCamazon {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.id("twotabsearchtextbox");
    By searchBtn = By.id("nav-search-submit-button");

    public void searchLaptop() {
        driver.findElement(searchBox).sendKeys("Laptop");
        driver.findElement(searchBtn).click();
    }
}