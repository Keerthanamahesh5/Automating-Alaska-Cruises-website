package AlaskaCruises;

import java.io.File;
import java.time.Duration;
import java.util.List;
 
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class RoyalCaribbeanCruiseTest {
    public static void main(String[] args) throws InterruptedException {
 
        WebDriver driver = new ChromeDriver();
 
        // Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
 
        try {
            // 1. Launch the website
            driver.get("https://www.royalcaribbean.com/alaska-cruises");
            driver.manage().window().maximize();
 
            // 2. Book Now
            WebElement bookNowBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='promoHeroCTAButton']")));
            bookNowBtn.click();
 
//            // 3. Filter by Months
//            WebElement monthDropdown = driver.findElement(By.xpath("//button[@data-testid='date-filter-button']"));
//            monthDropdown.click();
//            
//            WebElement month1 = driver.findElement(By.xpath("//div[@class='MonthsCalendar_root__wcg9ct0']/div/div[2]/div/div[2]/button[5]"));
//            month1.click();
//            
//            String m=month1.getText();
//            if(m.equalsIgnoreCase("MAY")) {
//            	System.out.println("May month");
//            }
//           
//            
//            WebElement month2 = driver.findElement(By.xpath("//div[@class='MonthsCalendar_root__wcg9ct0']//button[6]"));
//            month2.click();
//            
//            WebElement month3 = driver.findElement(By.xpath("//div[@class='MonthsCalendar_root__wcg9ct0']/div/div[2]/div/div[2]/button[7]"));
//            month3.click();
//            
//            WebElement month4 = driver.findElement(By.xpath("//div[@class='MonthsCalendar_root__wcg9ct0']/div/div[2]/div/div[2]/button[8]"));
//            month4.click();
            
            // Filter by Months (Data-driven)
            WebElement monthDropdown = driver.findElement(By.xpath("//button[@data-testid='date-filter-button']"));
            monthDropdown.click();

            String filePath=".//testData//MiniProject_months.xlsx";
            String sheetName="Sheet1";
            int rowCount=ExcelUtils.getRowCount(filePath,sheetName);
           
            
            for (int i = 1; i <= rowCount; i++) {   // start at 1 bcoz row 0 is header
                String monthFromExcel = ExcelUtils.getCellData(filePath, sheetName, i, 0).trim();

             // Collect all month buttons
                List<WebElement> months = driver.findElements(
                        By.xpath("(//div[@class='Year_months__qs7vkd2'])[2]//button//span"));
                
            // Iterate and click based on Excel data
            for (WebElement monthBtn : months) {
                String monthName = monthBtn.getText().trim();
                if (monthName.equalsIgnoreCase(monthFromExcel)) {
                    monthBtn.click();
                    System.out.println("Selected: " + monthName);
                    break;
                }
                
                }
            
            }
 
            // Apply button
            WebElement applyButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='search-all-selected-filters-button']")));
            applyButton.click();
 
            // 4. Filter by Departure Port
            WebElement portFilter = driver.findElement(By.xpath("//button[@data-testid='departure-port-filter-button']"));
            portFilter.click();
            WebElement firstPort = driver.findElement(By.xpath("//div[@class='FilterOptions_options__1hrtzg62']/button[11]"));
            firstPort.click();
            
            WebElement apply = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='search-all-selected-filters-button']")));
            apply.click();
 
            // 6. Filter by Length of Cruise
            WebElement lengthFilter = driver.findElement(By.xpath("//button[@data-testid='number-of-nights-filter-button']"));
            lengthFilter.click();
            WebElement firstLength = driver.findElement(By.xpath("//div[@class='FilterOptions_options__1hrtzg62']/button[2]"));
            firstLength.click();
            
            WebElement aplyBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='search-all-selected-filters-button']")));
            aplyBtn.click();
 
            // 8. Sort by Price
            WebElement sortDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-testid='sort-by-results-dropdown']")));
            sortDropdown.click();
            WebElement sortLowToHigh = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='styles__Modal-sc-5d55c2e3-3 jbfIdC']//li[2]")));
            sortLowToHigh.click();
                     
         // 9. Display number of results
            List<WebElement> result = driver.findElements(By.xpath("//div[@id='cruise-results-wrapper']//div[@class='CruiseCard-styles__CruiseCardBase-sc-c980be92-0 RefinedCruiseCard-styles__RefinedCruiseCardBase-sc-769f74cd-0 iirDCV TulqT']"));
            System.out.println("Total Cruise Results Found: " + result.size());
            Thread.sleep(2000);            
            
            File screenshotFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshotFile, new File("./Screenshot/img.jpg"));
           
 
        } catch (Exception e) {
            e.getMessage();
        } finally {
        	Thread.sleep(3000);
        	driver.quit();
        }
    }
}