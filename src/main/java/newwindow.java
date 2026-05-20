/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pc
 */
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
/**
 *
 * @author HP
 */
public class newwindow {
    
    public static void main(String[] args){
            WebDriverManager.chromedriver().setup();
            WebDriver driver=new ChromeDriver();
            driver.get("https://the-internet.herokuapp.com/windows");
            String parentHandle = driver.getWindowHandle();
            driver.manage().window().fullscreen();
            WebElement new1=driver.findElement(By.xpath("//a[normalize-space()='Click Here']"));
            new1.click();
            Set<String> allHandles = driver.getWindowHandles();
            List<String> handlelist =new ArrayList<>(allHandles);
            String firstwindow=handlelist.get(0);
            String secondwindow=handlelist.get(1);
            System.out.println(allHandles);
           driver.switchTo().window(secondwindow);
            System.out.println("the title of the new window opened is"+driver.getTitle());
           System.out.println("the url of the new window opened is"+driver.getCurrentUrl());
           driver.switchTo().window(firstwindow);
            /*for (String handle : allHandles) {
    driver.switchTo().window(handle);
    if (driver.getTitle().equals("new window")) {
        // Found the right window, break the loop
        break;
    }*/
 
 
           //driver.navigate().to("https://the-internet.herokuapp.com/windows/new");
           //driver.navigate().back();
           System.out.println(driver.getWindowHandle());
 
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            System.getLogger(newwindow.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
           System.out.println("the title of the new window opened is"+driver.getTitle());
           System.out.println("the url of the new window opened is"+driver.getCurrentUrl());
           
            driver.quit();
    }
}