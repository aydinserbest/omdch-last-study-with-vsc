package com.example.selenium;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTest {

  private final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

  private void setDriver(WebDriver driver) {
    this.driver.set(driver);
  }
  
  protected WebDriver getDriver(){
    return this.driver.get();
  }

  @Parameters("browser")
  @BeforeMethod()
  public void startDriver(@Optional("chrome") String browser) {
    browser = System.getProperty("browser" ,browser);
    setDriver(new DriverManager().initializeDriver(browser));
    System.out.println("current thread: " + Thread.currentThread().threadId() + 
    ", " + "DRIVER = " + getDriver());
  }

  @AfterMethod()
  public void quitDriver() {
    System.out.println("current thread: " + Thread.currentThread().threadId() + 
    ", " + "DRIVER = " + getDriver());
    getDriver().quit();
  }
  
}
