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
/**
 *
 * @author HP
 * 
 */
public class ExtractText{
    void Extraction(){
                        WebDriverManager.chromedriver().setup();
                        WebDriver chrome=new ChromeDriver();
                        chrome.get("https://example.com/");
                        String heading=chrome.findElement(By.tagName("h1")).getText();
                        System.out.println("the page heading is"+heading);
                        String para=chrome.findElement(By.tagName("p")).getText();
                        System.out.println("the paragraph is"+para);
                        chrome.quit();
    
    }

  
    public static void main(String[] args){
     ExtractText e=new ExtractText();
     e.Extraction();
}
}
