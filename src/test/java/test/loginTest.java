package test;

import base.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.loginPage;

import java.util.List;

public class loginTest extends baseClass {


    @Test
    public void loginTest() throws InterruptedException {


        loginPage page = new loginPage(driver);
        page.loginPage("standard_user","secret_sauce");
        Assert.assertTrue(driver.getTitle().contains("Swag Labs"));


        driver.findElement(By.xpath("(//button[@class='btn btn_primary btn_small btn_inventory '])[1]")).click();
        driver.findElement(By.xpath("(//button[@class='btn btn_primary btn_small btn_inventory '])[2]")).click();

        //verify badge text
        String badgeText = driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).getText();
        Assert.assertEquals(badgeText, "2");
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).isDisplayed();

        //open cart
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();

        //verify list items
        List<WebElement> list = driver.findElements(By.xpath("//div[@class='cart_item']"));
        int listSize = list.size();
        if(listSize==2){
            System.out.println("count is correct");
        }else{
            System.out.println("count is not correct");
        }

        //navigate back
        driver.navigate().to("https://www.saucedemo.com/inventory.html");

        //remove item
        driver.findElement(By.xpath("(//button[text()='Remove'])[1]")).click();
        //open cart
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        //verify list items
        List<WebElement> list2 = driver.findElements(By.xpath("//div[@class='cart_item']"));
        int listSize2 = list2.size();
        if(listSize2==1){
            System.out.println("count is correct");
        }else{
            System.out.println("count is not correct");
        }
    }

}
