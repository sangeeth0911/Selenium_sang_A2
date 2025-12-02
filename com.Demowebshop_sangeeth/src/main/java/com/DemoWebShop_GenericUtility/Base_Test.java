package com.DemoWebShop_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.Demowebshop_POM.Home_page;
import com.Demowebshop_POM.Login_page;
import com.Demowebshop_POM.Welcome_page;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Base_Test {
	public WebDriver driver;
	public static WebDriver sDriver;
	public FileUtility fileUtility = new FileUtility();
	public ExtentSparkReporter spark;
	public ExtentReports reports;
	public ExtentTest test;
	public Welcome_page welcomepage;
	public Login_page loginpage;
	public Home_page homepage;
	public WebDriverUtility webDriverUtility = new WebDriverUtility();

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Database connected");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("pre conditions");
		spark = new ExtentSparkReporter(FrameWorkConstants.reportsPath);
		reports = new ExtentReports();
		reports.attachReporter(spark);
		test = reports.createTest("Address");

	}

	@BeforeClass
	public void beforeClass() throws IOException {
		System.out.println("Launcch Browser");
		String browser = fileUtility.readDataFromPropertyFile("browsername");
		String url = fileUtility.readDataFromPropertyFile("url");
		
		
//       String browser = System.getProperty("browsername");
//        String url = System.getProperty("baseurl");
        
		
		
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else {
			System.out.println("Enter valid Browser Name");
		}
		sDriver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get(url);
	}

	@BeforeMethod
	public void beforeMethod() throws IOException {
		System.out.println("Login");
		welcomepage = new Welcome_page(driver);
		welcomepage.getLoginLink().click();

		loginpage = new Login_page(driver);
		loginpage.getEmailTextField().sendKeys(fileUtility.readDataFromPropertyFile("username"));
		loginpage.getPasswordTextField().sendKeys(fileUtility.readDataFromPropertyFile("password"));
//		System.out.println(fileUtility.readDataFromPropertyFile("username"));
//		System.out.println(fileUtility.readDataFromPropertyFile("password"));
		loginpage.getLoginBtn().click();

		homepage = new Home_page(driver);
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("Logout");
		homepage.getLogOutBtn().click();
	}

	@AfterClass
	public void afterClass() throws InterruptedException {
		System.out.println("close Browser");
		Thread.sleep(3000);
		driver.quit();
	}

	@AfterTest
	public void afterTest() {
		System.out.println("post conditions");
		reports.flush();
	}

	@AfterSuite
	public void afterdSuite() {
		System.out.println("Database disconnected");
	}
}
