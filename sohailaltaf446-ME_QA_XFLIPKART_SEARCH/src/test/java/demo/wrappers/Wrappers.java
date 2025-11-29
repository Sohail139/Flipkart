package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Wrappers {

    public static void searchBox(WebDriver driver, WebElement searchElement, String searchText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(searchElement));
        searchElement.clear();
        searchElement.sendKeys(searchText);
        searchElement.sendKeys(Keys.ENTER);
    }

    public static void clickAnElement(WebDriver driver, WebElement toClick) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(toClick));
        toClick.click();
    }

    public static void ratingOfElements(WebDriver driver, double threshold) {
        List<WebElement> ratingElements = driver.findElements(By.xpath("//span[contains(@id,'productRating')]"));
        int count = 0;

        for (int i = 0; i < ratingElements.size(); i++) {
            try {
                // Refetch element to avoid stale reference
                WebElement ratingElement = driver.findElements(By.xpath("//span[contains(@id,'productRating')]")).get(i);
                double ratingValue = Double.parseDouble(ratingElement.getText().trim());
                if (ratingValue <= threshold) {
                    count++;
                }
            } catch (Exception e) {
                System.out.println("Skipping invalid/stale rating element: " + e.getMessage());
            }
        }

        System.out.println("Number of products with rating <= " + threshold + ": " + count);
    }

    public static void titleDiscount(List<WebElement> products, int minDiscount) {
        for (WebElement product : products) {
            try {
                WebElement titleElement = product.findElement(By.xpath(".//div[@class='KzDlHZ']"));
                List<WebElement> discountElements = product.findElements(By.xpath(".//div[@class='UkUFwK']"));
                String title = titleElement.getText();
                if (!discountElements.isEmpty()) {
                    String discountText = discountElements.get(0).getText();
                    int discountValue = Integer.parseInt(discountText.replaceAll("[^0-9]", ""));
                    if (discountValue > minDiscount) {
                        System.out.println("Title: " + title + " | Discount: " + discountValue + "%");
                    }
                }
            } catch (Exception e) {
                // Skip any missing or malformed product
            }
        }
    }
}
