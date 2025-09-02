import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.testng.Assert.assertTrue;

public class Tower {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.thig.com/");
        driver.manage().window().maximize();
        System.out.println("Open Website");


        Thread.sleep(3000);
        WebElement acceptAll = driver.findElement(By.cssSelector("button[data-cky-tag='accept-button']"));
        acceptAll.click();
        System.out.println("Clicked Accept All");

        Thread.sleep(3000);
        WebElement careers = driver.findElement(By.cssSelector("#menu-item-7285"));
        careers.click();
        System.out.println("Clicked Careers Button");

        Thread.sleep(3000);
        WebElement  currentOpenings= driver.findElement(By.cssSelector("a[href*='Tower-Hill-Insurance-Group-LLC']"));
        currentOpenings.click();
        System.out.println("Clicked Current Openingsa");

        Thread.sleep(3000);
        String originalTab = driver.getWindowHandle();
        for (String newTab : driver.getWindowHandles()) {
            if (!newTab.equals(originalTab)) {
                driver.switchTo().window(newTab);
                break;
            }
        }

        String pageText= driver.getPageSource();
        assertTrue(pageText.contains("Opportunities"));
        System.out.println("We are on correct page");

        Thread.sleep(3000);
        WebElement  dropDown= driver.findElement(By.cssSelector("#locationsDropdownList"));
        dropDown.click();
        Thread.sleep(3000);
        WebElement  locations= driver.findElement(By.cssSelector("#locationsDropdownList__listbox__option__1"));
        locations.click();
        System.out.println("Clicked Location Gainesville, FL");

        Thread.sleep(3000);
        WebElement  search= driver.findElement(By.cssSelector("#searchText"));
        search.sendKeys("Software Test Engineer");
        System.out.println("Software Test Engineer");

        Thread.sleep(3000);
        driver.quit();
        System.out.println("Closed Browser");
    }
}
