package org.single.responsibility.principle.PageComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.single.responsibility.principle.AbstarctComponents.AbstractComponent;

public class NavigationBar extends AbstractComponent {

    WebDriver driver;

    By flights =  By.cssSelector("a[title= 'Flights']");
    By links = By.cssSelector("a");

    public NavigationBar(WebDriver driver, By navSelector) {
        super(driver, navSelector);
    }

    public String getNavFlightAttribute() {
        return findElement(flights).getAttribute("class");

    }

    public int getLinksinNavBar() {
        return findElements(links).size();
    }
}
