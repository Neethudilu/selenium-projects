/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pc
 */
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import java.util.Scanner;
import org.openqa.selenium.WebElement;
 
 
 
public class LoginTest1 {
    void logintest1(){
    WebDriverManager.chromedriver().setup();
  
    WebDriver driver=new ChromeDriver();
    driver.get("https://practicetestautomation.com/practice-test-login/");
    WebElement username=driver.findElement(By.id("username"));
    username.sendKeys("student");
    WebElement password=driver.findElement(By.id("password"));
    password.sendKeys("Password123");
    driver.findElement(By.xpath("//button[@id='submit']")).click();
    String loginmessage=driver.findElement(By.xpath("//h1[@class='post-title']")).getText();
    System.out.println("Login message is" +loginmessage);
       
    driver.quit();
    
    
    
    }
    public static void main(String[] args){
        LoginTest1 obj=new LoginTest1();
        obj.logintest1();
    }
}
