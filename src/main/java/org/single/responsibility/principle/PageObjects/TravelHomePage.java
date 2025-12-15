package org.single.responsibility.principle.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.single.responsibility.principle.PageComponents.FooterNav;
import org.single.responsibility.principle.PageComponents.NavigationBar;

public class TravelHomePage {

    WebDriver driver;

    By footerSelector = By.cssSelector("div[id= 'traveller-home']");
    By navSelector = By.cssSelector("div[class= 'search-buttons-heading']");

    public TravelHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goTo() {
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
    }

    public NavigationBar getNavigationBar() {
        return new NavigationBar(driver, navSelector);
    }

    public FooterNav getFooterNav() {
        return new FooterNav(driver, footerSelector);
    }
}
