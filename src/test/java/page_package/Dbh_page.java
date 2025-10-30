package page_package;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;


public class Dbh_page {	
	
WebDriver driver;
	
	By account=By.xpath("//a[@class='wt-header__panel__link wt-icon']//*[name()='svg']");	
	By dbh_email=By.id("CustomerEmail");
	By dbh_password=By.id("CustomerPassword");
	By signin=By.xpath("//button[normalize-space()='Sign in']");
	By hamburger=By.xpath("//span[normalize-space()='Home page']");
	By jaggery=By.xpath("//div[@aria-label='4 / 6']//img[@class='card__img']");
	By select=By.id("ProductSubmitButton-template--20113437950175__main");	
	By send=By.xpath("//span[@class='wt-newsletter__send__text']");
	By viewaddress=By.xpath("//*[contains(text(),'View addresses')]");
	By add=By.xpath("//button[normalize-space()='Add a new address']");
	By address_name=By.xpath("//input[@id='AddressFirstNameNew']");
	By add_line=By.xpath("/html[1]/body[1]/main[1]/div[1]/div[1]/div[1]/form[1]/label[2]/input[1]");
	By country=By.xpath("//select[@id='AddressCountryNew']");
	By province=By.xpath("//select[@id='AddressProvinceNew']");
	By submit=By.xpath("//button[normalize-space()='Add address']");
	By logo=By.xpath("//img[@class='wt-header__logo__img']");
	By delete=By.xpath("(//button[@aria-label='Delete 1'])[1]");
	
	
	
	public Dbh_page(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public void values(String email, String password)
	{
		driver.findElement(dbh_email).sendKeys(email);
		driver.findElement(dbh_password).sendKeys(password);
	}
	
	public boolean symbol() throws Exception
	{
		WebElement icon = driver.findElement(logo);
		boolean present = icon.isDisplayed();
		File screenshot=icon.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(screenshot,new File("./screenshot//logo.png"));
		return present;

	}

	
	public void account()
	{
		driver.findElement(account).click();
	}
	
	public void login()
	{
		driver.findElement(signin).click();
	}
	public void menu()
	{
		driver.findElement(hamburger).click();
	}
	public void jaggery()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
        WebElement element = driver.findElement(jaggery);
        js.executeScript("arguments[0].scrollIntoView();", element);
        element.click();
        driver.findElement(select).click();
        driver.navigate().back();
        driver.navigate().back();
	}
	
	public void remove()
	{
		
		driver.findElement(delete).click();
		driver.switchTo().alert().accept();
	}	
	
	
	public void address(String a_name, String address_line)
	{
		driver.findElement(account).click();
		driver.findElement(viewaddress).click();
		driver.findElement(add).click();
		driver.findElement(address_name).sendKeys(a_name);
		driver.findElement(add_line).sendKeys(address_line);
			
		WebElement location = driver.findElement(province);
		Select state=new Select(location);
		state.selectByValue("Kerala");
		
		driver.findElement(submit).click();
		driver.navigate().refresh();
	}


	
	
	}

	


