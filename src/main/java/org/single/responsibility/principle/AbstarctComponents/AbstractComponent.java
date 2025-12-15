package org.single.responsibility.principle.AbstarctComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AbstractComponent {
    WebDriver driver;
    WebElement element;
    
    public AbstractComponent(WebDriver driver, By webElement) {
        this.driver = driver;
        this.element = driver.findElement(webElement);

    }

    public WebElement findElement(By findElement) {
        return element.findElement(findElement);
    }

    public List<WebElement> findElements(By findElement) {
        return element.findElements(findElement);
    }
}
