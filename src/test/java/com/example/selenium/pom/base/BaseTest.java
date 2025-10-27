package com.example.selenium.pom.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.example.selenium.pom.factory.DriverManager;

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
/*
 
driver alanı ThreadLocal<WebDriver> tipinde (BaseTest.java:11). ThreadLocal, her thread’e özel değer saklayan bir konteyner; bu yüzden içindeki gerçek WebDriver örneğine ulaşmak için get() çağırman gerekir.

return this.driver; deseydik, geri dönen şey ThreadLocal<WebDriver> olurdu, yani test koduna konteyneri vermiş olurduk; driver.findElement(...) gibi çağrılar yapılamazdı.
return this.driver.get(); ise o anda çalışan thread’in sakladığı gerçek WebDriver nesnesini döndürür, test kodu normal şekilde driver API’sini kullanmaya devam eder.
 */
