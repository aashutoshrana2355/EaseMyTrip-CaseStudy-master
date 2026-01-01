package com.easemytrip;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.utility.Helper;

public class EaseMyTripCaseStudy {

	WebDriver driver;
	
	@Test
	public void easeTrip () {
		
		driver = Helper.startBrowser("Edge");
		driver.get("https://www.easemytrip.com");
		WebElement RadioButton_ParentItem = driver.findElement(By.xpath("//nav[@id='divFamilyFare']//ul"));

        List<WebElement> items = RadioButton_ParentItem.findElements(By.xpath(".//li//label"));
        int count = items.size() -2;

          System.out.println("RadioButtons Are:-");
          for (WebElement item : items) {
     
                   System.out.println(item.getText());
    
             }

        
		System.out.println("Total Count Of RadioButtons Are :- " +count);
		
		 
		
		
		
		driver.quit();
		
	}
	
	
}
