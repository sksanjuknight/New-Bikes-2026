package utilities;

import org.openqa.selenium.TakesScreenshot;
import factory.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;
import java.io.File;

public class ScreenshotUtil {
    public static String captureScreenshot(String name) throws Exception {
            TakesScreenshot ts = (TakesScreenshot) BaseClass.driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            String path = System.getProperty("user.dir") + "/screenshots/" + name + "_" + System.currentTimeMillis() + ".png";
            File dest = new File(path);
            FileHandler.copy(src, dest);
            return path;
        }
    }
