package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleTest {

    @Test
    public void testing() throws Exception {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        String title = driver.getTitle();
        System.out.println("Title of the page is: " + title);

        // WebElement drop=driver.findElement(By.id("dropdown-class-example"));
        // Select dropDown=new Select(drop);
        // dropDown.selectByIndex(2);
        // driver.findElement(By.id("alertbtn")).click();
        // Alert al= driver.switchTo().alert();
        // System.out.println(al.getText());
        // al.accept();
        // driver.findElement(By.id("hide-textbox")).click();
        // String val = driver.findElement(By.id("displayed-text")).getAttribute("style");
        // Assert.assertTrue(val.contains("none"), "Textbox is  hidden");
        // System.out.println("Value of the attribute is: " + val);
        // driver.findElement(By.id("show-textbox")).click();
        // val = driver.findElement(By.id("displayed-text")).getAttribute("style");
        // Assert.assertTrue(val.contains("block"), "Textbox is not  visible");
        // WebElement tableName=driver.findElement(By.cssSelector(".tableFixHead"));
        // List<WebElement> rows=tableName.findElements(By.tagName("tr"));
        // int i,j;
        // for( i=0;i<rows.size();i++)
        // {
        //     List<WebElement> columns=rows.get(i).findElements(By.tagName("td"));
        //     for( j=0;j<columns.size();j++)
        //     {
        //         System.out.println(columns.get(j).getText());
        //     }
        // }
        // driver.switchTo().frame("courses-iframe");
        // driver.findElement(By.linkText("Courses")).click();

        /*
        WebElement footeLink = driver.findElement(By.id("gf-BIG"));
        List<WebElement> footerLinks = footeLink.findElements(By.tagName("a"));

        for (int i = 0; i < 5; i++) {

            footerLinks.get(i).sendKeys(Keys.chord(Keys.CONTROL, Keys.ENTER));

        }

        Set<String> windowHandles = driver.getWindowHandles();
        String parentWindow = driver.getWindowHandle();

        Iterator<String> iterator = windowHandles.iterator();
        while (iterator.hasNext()) {

            
            driver.switchTo().window(iterator.next());
            System.out.println(driver.getTitle());
            if(!driver.getTitle().equals("Practice Page")) {
                driver.close();
            }
        
        }

        driver.switchTo().window(parentWindow);
        System.out.println(driver.getTitle());*/
        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(By.id("mousehover"))).build().perform();

        //driver.close();
    }
}
