package test_package;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import page_package.Dbh_page;

public class Dbh_test {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://doublehorse.in/");	
		driver.manage().window().maximize();
		
		 try {
		        Thread.sleep(3000); // wait a bit for popup to appear
		        
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        js.executeScript(
		            "var popup = document.getElementById('pop-up-widget');" +
		            "if(popup) popup.style.display='none';"
		        );
		        System.out.println("Popup hidden using JS.");
		    } catch (Exception e) {
		        System.out.println("Popup not found or already closed.");
		    }
		}

	
	
	@Test()
	public void account() throws Exception
	{
		
		Dbh_page dbh=new Dbh_page(driver);
		

		dbh.account();
		boolean value = dbh.symbol();
		if (value==true)
		{
			System.out.println("Logo Is Present");
		}
		else
		{
			System.out.println("Logo is not Present");
			}
		
		dbh.values("roja.antony27@gmail.com", "Alliswell@2025");
		dbh.login();
		dbh.menu();
		dbh.jaggery();
		dbh.address("Roja","Kochi - Edachira");
		dbh.remove();

	}
	
	
	
	
	

}
