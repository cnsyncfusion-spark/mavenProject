import org.jetbrains.annotations.TestOnly;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;


public class SeleniumProgram {

    public static void main(String[] args) {
                    WebDriver driver = new ChromeDriver();
                    driver.manage().window().maximize();
                    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

                    String expectedUl = "https://www.saucedemo.com/inventory.html";

                        driver.get("https://www.saucedemo.com/");
                        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
                        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
                        driver.findElement(By.xpath("//input[@id='login-button']")).click();

                       String pagetitle= driver.getTitle();
                       String ActualUrl =driver.getCurrentUrl();

                        if(ActualUrl.equals(expectedUl)){
                            System.out.println("Title Is Correct "+pagetitle);
                        }
                        driver.findElement(By.xpath("(//button[@class='btn btn_primary btn_small btn_inventory '])[1]")).click();
                    driver.findElement(By.xpath("(//button[@class='btn btn_primary btn_small btn_inventory '])[2]")).click();
                    driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
                List<WebElement> list = driver.findElements(By.xpath("//div[@class='cart_item']"));
               int listSize = list.size();
               if(listSize==2){
                   System.out.println("count is correct");
               }else{
                   System.out.println("count is not correct");
               }

    driver.close();
    }
}
