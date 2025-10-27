package com.example.selenium.pom.factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.example.selenium.constants.BrowserType;

public class DriverManager {
  public WebDriver initializeDriver(String browser) {
    return createDriver(browser);  // BaseTest burayı çağırır
}

private WebDriver createDriver(String browser) {
    WebDriver driver = switch (BrowserType.valueOf(browser.toUpperCase())) {
        case CHROME -> new ChromeDriver();
        case FIREFOX -> new FirefoxDriver();
        default -> throw new IllegalStateException("Invalid browser name: " + browser);
    };

    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    return driver;
}


/* 
  public WebDriver initializeDriver(String browser) {
    WebDriver driver = createDriver(browser);
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    return driver;
  }

  private WebDriver createDriver(String browser) {
    return switch (BrowserType.valueOf(browser.toUpperCase())) {
      case CHROME -> new ChromeDriver(buildChromeOptions());
      case FIREFOX -> new FirefoxDriver(buildFirefoxOptions());
      default -> throw new IllegalStateException("Invalid browser name: " + browser);
    };
  }

  private ChromeOptions buildChromeOptions() {
    ChromeOptions options = new ChromeOptions();

    Map<String, Object> prefs = new HashMap<>();
    prefs.put("profile.password_manager_leak_detection", false);
    prefs.put("credentials_enable_service", false);
    prefs.put("profile.password_manager_enabled", false);
    prefs.put("autofill.profile_enabled", false);

    options.setExperimentalOption("prefs", prefs);
    options.addArguments("--disable-notifications");
    options.addArguments("--disable-save-password-bubble");
    options.addArguments("--disable-features=PasswordLeakDetection,PasswordCheck");

    return options;
  }

  private FirefoxOptions buildFirefoxOptions() {
    FirefoxOptions options = new FirefoxOptions();
    options.addPreference("signon.rememberSignons", false);
    options.addPreference("signon.autofillForms", false);
    options.addPreference("signon.autofillForms.http", false);
    options.addPreference("signon.generation.enabled", false);
    options.addPreference("extensions.formautofill.addresses.enabled", false);
    options.addPreference("extensions.formautofill.creditCards.enabled", false);
    return options;
  }
    */
}
