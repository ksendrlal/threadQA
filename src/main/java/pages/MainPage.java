package pages;

import pages.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public By categoryCards = By.xpath("//div[@class='card mt-4 top-card']//h5[contains(text(), '')]");
    public By categoryCardElements = By.xpath("//div[@class='card mt-4 top-card']//h5[contains(text(), 'Elements')]");
    public static final int COUNT_CATEGORY_CARDS = 6;

    /* findElements - находит все элементы по заданному локатору
    size - считает количество найденных элементов
     */
    public int getCategoryCount(){
        return driver.findElements(categoryCards).size();
    }

    public ElementsPage openElements(){
        driver.findElement(categoryCardElements).click();
        return new ElementsPage(driver);
    }
}
