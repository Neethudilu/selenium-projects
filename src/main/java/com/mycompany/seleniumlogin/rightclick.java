/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seleniumlogin;

/**
 *
 * @author pc
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;
/**
 *
 * @author HP
 */
public class rightclick {
    void right(){
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/context_menu");
        WebElement en=driver.findElement(By.id("hot-spot"));
        Actions mouse=new Actions(driver);
       
        mouse.contextClick(en).perform();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            System.getLogger(rightclick.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        String alertmsg=driver.switchTo().alert().getText();
        System.out.println("the alert message is "+alertmsg);
        driver.quit();
    }
    public static void main(String[] args){
    rightclick f=new rightclick();
    f.right();
}
}