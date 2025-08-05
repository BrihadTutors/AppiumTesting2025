import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;

//created By Sumeet for PHX--LEARNINGS
public class Test {

    public static void main(String[] args) throws MalformedURLException, URISyntaxException {
        DesiredCapabilities capbilities=new DesiredCapabilities();
        capbilities.setCapability("deviceName","sumeetAdhav");
        capbilities.setCapability("udid","emulator-5554");
        capbilities.setCapability("automationName","UiAutomator2");
        capbilities.setCapability("platformName","ANDROID");
        capbilities.setCapability("platformVersion","16");
        capbilities.setCapability("appPackage","com.google.android.apps.photos");
        capbilities.setCapability("appActivity","com.google.android.apps.photos.home.HomeActivity");

        URL url=new URL("http://127.0.0.1:4723/");

        AppiumDriver<MobileElement> driver=new AppiumDriver<MobileElement>(url,capbilities);

        System.out.println("Application Started Successfully");
        //options.setApp("C:\\Users\\10832576\\IdeaProjects\\AppiumRaw\\src\\main\\resources\\ApiDemos-d
    }
}
