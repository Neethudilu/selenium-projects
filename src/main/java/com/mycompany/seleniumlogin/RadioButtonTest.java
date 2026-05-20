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


/**
 *
 * @author HP
 */

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioButtonTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://testautomationpractice.blogspot.com/");
            driver.manage().window().maximize();


            WebElement maleRadio = driver.findElement(By.id("male"));
            WebElement femaleRadio = driver.findElement(By.id("female"));



            Thread.sleep(1000);


            if (!femaleRadio.isSelected()) {
                femaleRadio.click();
                System.out.println("Female radio button selected.");
            }
            if (!maleRadio.isSelected()) {
                maleRadio.click();
                System.out.println("Male radio button selected.");
            }
            // Verify state
            System.out.println("Male selected? " + maleRadio.isSelected());
            System.out.println("Female selected? " + femaleRadio.isSelected());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Thread.sleep(2000);
            driver.quit();
        }

    }
}
