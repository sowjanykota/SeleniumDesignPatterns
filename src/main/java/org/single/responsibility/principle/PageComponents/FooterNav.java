package org.single.responsibility.principle.PageComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.single.responsibility.principle.AbstarctComponents.AbstractComponent;

public class FooterNav extends AbstractComponent {
    WebDriver driver;

    By flights = By.cssSelector("a[title='Flights']");
    By link = By.cssSelector("a");

    public FooterNav(WebDriver driver, By footerSelector) {
        super(driver, footerSelector);
    }

    public String selectFlight() {
        //findElement(flights).click();
        return findElement(flights).getAttribute("class");
    }
    public int getLinksCountInFooter() {
        return findElements(link).size();
    }


}
