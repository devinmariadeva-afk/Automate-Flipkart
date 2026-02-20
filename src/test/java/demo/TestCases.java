package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.beans.Transient;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    Wrappers wrapper = new Wrappers(driver);

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow testCase01 testCase02... format or what is provided in
     * instructions
     */
    @Test
    public void testCase01() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        System.out.println("Starting of testcase01");
        driver.get("https://www.flipkart.com/");
        System.out.println("Navigated to Flipkart homepage");
        // wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@title='Search
        // for Products, Brands and More']")));
        // WebElement searchBox = driver.findElement(By.xpath("//input[@title='Search
        // for Products, Brands and More']"));
        // wait.until(ExpectedConditions.presenceOfElementLocated(searchBox));
        WebElement searchBox = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//input[@title='Search for Products, Brands and More']")));
        wrapper.sendKeys(searchBox, "Washing Machine");
        Actions action1 = new Actions(driver);
        action1.sendKeys(Keys.ENTER).perform();
        WebElement showingSrchResult = driver.findElement(By.xpath("//span[@class='_Omnvo']"));
        wait.until(ExpectedConditions.textToBePresentInElement(
                showingSrchResult, "Washing Machine"));
        WebElement popularitytab = driver.findElement(By.xpath("//div[@class='s6YJlm']/div[text()='Popularity']"));
        wrapper.click(popularitytab);
        Thread.sleep(2000);

        List<WebElement> titles = driver.findElements(
                By.xpath("//div[contains(@class,'_4rR01T') or contains(@class,'s1Q9rs')]"));

        int nonWashingCount = 0;

        for (WebElement title : titles) {
            String productName = title.getText().toLowerCase();

            if (!productName.contains("washing")) {
                nonWashingCount++;
                System.out.println("Non-washing-machine product found: " + title.getText());
            }
        }

        if (nonWashingCount == 0) {
            System.out.println("All search results are Washing Machines");
        } else {
            System.out.println("Number of non-washing-machine products: " + nonWashingCount);
        }

        List<WebElement> ratingElements = driver.findElements(By.xpath(
                "//div[@class='nZIRY7']/div/div/a//child::div[@class='ZFwe0M row']/div//child::div[@class='a7saXW']/span[1]"));

        int countLessOrEqual4 = 0;

        for (WebElement ratingEl : ratingElements) {
            String ratingText = ratingEl.getText().trim();
            if (!ratingText.isEmpty() && Double.parseDouble(ratingText) <= 4.0) {
                countLessOrEqual4++;
            }
        }

        System.out.println("Count of items with rating ≤ 4 stars: " + countLessOrEqual4);
        System.out.println("End of testcase01");
    }

    @Test
    public void testCase02() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        System.out.println("Starting of testcase02");

        // Go to Flipkart
        driver.get("https://www.flipkart.com/");
        System.out.println("Navigated to Flipkart homepage");
        Thread.sleep(3000);

        // Close login popup if displayed
        try {
            WebElement closeBtn = driver.findElement(By.xpath("//button[@class='dSM5Ub l_8ZtH']"));
            wrapper.click(closeBtn);
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("No login popup displayed");
        }

        // Wait for search box and search "iPhone"
        WebElement searchBox = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//input[@title='Search for Products, Brands and More']")));
        wrapper.sendKeys(searchBox, "iPhone");
        Actions action2 = new Actions(driver);
        action2.sendKeys(Keys.ENTER).perform();
        // Wait for products to load (at least 1 title visible)
        Thread.sleep(3000);
        System.out.println("Searched for product: iPhone");
       
        List<WebElement> discountElements =driver.findElements( By.xpath("//span[contains(text(),'% off')]"));
        
        if(!discountElements.isEmpty()){
            String discountText =discountElements.get(0).getText();
            System.out.println("Discount fetched : "+discountText);
        }
        else{
            System.out.println("Discount fetched : 0% off");
        }

        System.out.println("End of testcase02");
    }

    @Test
    public void testCase03() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        System.out.println("Starting of testcase03");

        // Go to Flipkart
        driver.get("https://www.flipkart.com/");
        System.out.println("Navigated to Flipkart homepage");
        Thread.sleep(3000);

        // Close login popup if displayed
        try {
            WebElement closeBtn = driver.findElement(By.xpath("//button[@class='dSM5Ub l_8ZtH']"));
            wrapper.click(closeBtn);
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("No login popup displayed");
        }

        // Search for Coffee Mug
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@title='Search for Products, Brands and More']")));
        searchBox.clear();
        searchBox.sendKeys("Coffee Mug");
        searchBox.sendKeys(Keys.ENTER);

        // Wait for products to load
        // By productTitleLocator = By.xpath("//div[contains(@class,'_4rR01T') or
        // contains(@class,'s1Q9rs')]");
        // wait.until(ExpectedConditions.visibilityOfElementLocated(productTitleLocator));

        Thread.sleep(3000); // optional, give time for filters to load

        // Click 4★ & above filter
        try {
            WebElement fourStarFilter = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(text(),'4★ & above') or contains(text(),'4★ & above')]")));
            wrapper.click(fourStarFilter);
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("4 stars filter not found");
        }

        // Get all product cards
        List<WebElement> products = driver.findElements(By.xpath(
                "//div[contains(@class,'_1AtVbE') and .//div[contains(@class,'_4rR01T') or contains(@class,'s1Q9rs')]]"));

        // Store product info in a List
        class Product {
            String title;
            String imageUrl;
            int reviews;

            Product(String title, String imageUrl, int reviews) {
                this.title = title;
                this.imageUrl = imageUrl;
                this.reviews = reviews;
            }
        }

        List<Product> productList = new ArrayList<>();

        for (WebElement product : products) {
            try {
                // Title
                WebElement titleEl = product
                        .findElement(By.xpath(".//div[contains(@class,'_4rR01T') or contains(@class,'s1Q9rs')]"));
                String title = titleEl.getText().trim();

                // Image URL
                WebElement imgEl = product.findElement(By.xpath(".//img"));
                String imgUrl = imgEl.getAttribute("src");

                // Number of reviews (if available)
                int reviews = 0;
                try {
                    WebElement reviewEl = product.findElement(By.xpath(".//span[contains(@class,'_2_R_DZ')]"));
                    String reviewsText = reviewEl.getText().replaceAll("[^0-9]", "").trim();
                    if (!reviewsText.isEmpty()) {
                        reviews = Integer.parseInt(reviewsText);
                    }
                } catch (Exception ignored) {
                }

                productList.add(new Product(title, imgUrl, reviews));

            } catch (Exception e) {
                // Skip products with missing info
                continue;
            }
        }

        // Sort by reviews descending
        productList.sort((p1, p2) -> Integer.compare(p2.reviews, p1.reviews));

        // Print top 5 products
        // System.out.println("Top 5 Coffee Mugs with highest reviews (4★ & above):");
        for (int i = 0; i < Math.min(5, productList.size()); i++) {
            Product p = productList.get(i);
            System.out.println(
                    (i + 1) + ". Title: " + p.title + " | Image URL: " + p.imageUrl + " | Reviews: " + p.reviews);
        }

        System.out.println("End of testcase03");
    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}