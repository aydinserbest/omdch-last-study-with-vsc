package com.example.selenium;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;

public class BaseTest {

  private final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

  private void setDriver(WebDriver driver) {
    this.driver.set(driver);
  }
  
  protected WebDriver getDriver(){
    return this.driver.get();
  }

  @Before
  public void startDriver() {
    String browser = System.getProperty("browser", "chrome");
    setDriver(new DriverManager().initializeDriver(browser));
    System.out.println("current thread: " + Thread.currentThread().threadId() + 
    ", " + "DRIVER = " + getDriver());
  }

  @After
  public void quitDriver() {
    System.out.println("current thread: " + Thread.currentThread().threadId() + 
    ", " + "DRIVER = " + getDriver());
    getDriver().quit();
  }
  
}
