package SourceDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

@Test
public class cases {
	
	
	WebDriver driver=new EdgeDriver();
	
	String TheUrl = "https://www.saucedemo.com/";
	String thewebsite = "https://web.whatsapp.com/";
	
	String UserName = "standard_user";
	String Password = "secret_sauce";
	String FirstName = "Ola";
	String LastName = "Yaser";
	String PostelCode = "2001";
	
	@BeforeTest
	
		public void Mytest() throws InterruptedException {
		
		driver.get(TheUrl);
		
		driver.manage().window().maximize();
		
	//	Thread.sleep(3000);
		
	//	driver.navigate().to(thewebsite);
		
	//	Thread.sleep(3000);
		
	//	driver.navigate().back();
	//	Thread.sleep(3000);
		
	//	driver.navigate().forward();
//	driver.navigate().refresh();
		
	}
	
	@Test(priority = 1)
	public void login() throws InterruptedException {
		
	WebElement UserNameInputField =	driver.findElement(By.id("user-name"));
	
	WebElement PasswordInputField =	driver.findElement(By.id("password"));
	
	WebElement LoginbuttonInputField =	driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
	
	// WebElement AddToCard = driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
	
//	WebElement Logout = driver.findElement(By.id("logout_sidebar_link"));
	
	UserNameInputField.sendKeys(UserName);
	
	PasswordInputField.sendKeys(Password);
	
	LoginbuttonInputField.click();
	
//	driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]")).click();
//	driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
//	driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-bolt-t-shirt\"]")).click();
//	driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-fleece-jacket\"]")).click();
//	driver.findElement(By.xpath("//*[@id=\"add-to-cart-test.allthethings()-t-shirt-(red)\"]")).click();
//	Thread.sleep(3000);
//	driver.findElement(By.xpath("//*[@id=\"react-burger-menu-btn\"]")).click();
//	Thread.sleep(3000);
//	driver.findElement(By.id("logout_sidebar_link")).click();
	
//	Logout.click();
		
		
	}
	
	@Test(priority = 2)
	public void AddNewItemToTheCart() {
		
		WebElement AddToCard = driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
		
		AddToCard.click();
		
		
	}
	
	@Test (priority = 3)
	
	public void CheckTheCard() {
		
	//	driver.navigate().to("https://www.saucedemo.com/cart.html");
		
		driver.findElement(By.className("shopping_cart_link")).click();
		
	}
	
	@Test (priority = 4)
	
	public void checkoutcart() {
		
		WebElement Checkout = driver.findElement(By.id("checkout"));
		
		Checkout.click();
	//Element	
		WebElement FirstNameInputField = driver.findElement(By.id("first-name"));
		WebElement LastNameInputField = driver.findElement(By.id("last-name"));
		WebElement PostalCodeInputField = driver.findElement(By.id("postal-code"));
	//Action	
		FirstNameInputField.sendKeys(FirstName);
		LastNameInputField.sendKeys(LastName);
		PostalCodeInputField.sendKeys(PostelCode);
		
	//EndTheCheckout
		
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("finish")).click();
		
	}
	
	@AfterTest 
	
	public void FinshingTheTest () {
		

	}
	

		
	}
		
		
	

