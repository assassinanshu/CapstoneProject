package utils;

public class Constant {

    // 🔹 BrowserStack credentials for authentication
    public static final String USERNAME = "anshumandas_d0wYlO";  // BrowserStack username
    public static final String ACCESS_KEY = "EzpTpMUo8uVyAfLG5Pak";  // BrowserStack access key

    // 🔹 BrowserStack Hub URL used to connect the Appium/Selenium driver remotely
    public static final String HUB_URL = 
        "http://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub";

    // 🔹 Application URL under test (OrangeHRM Demo site)
    public static final String APP_URL = 
        "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
}
