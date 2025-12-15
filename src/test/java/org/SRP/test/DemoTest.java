package org.SRP.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.single.responsibility.principle.PageObjects.TravelHomePage;
import org.testng.annotations.Test;

public class DemoTest {

    @Test
    public void flighTest() {
        WebDriver driver = new ChromeDriver();

        TravelHomePage travelHomePage = new TravelHomePage(driver);
        travelHomePage.goTo();
        System.out.println(travelHomePage.getFooterNav().selectFlight());
        System.out.println(travelHomePage.getNavigationBar().getNavFlightAttribute());
        System.out.println(travelHomePage.getNavigationBar().getLinksinNavBar());
        System.out.println(travelHomePage.getFooterNav().getLinksCountInFooter());
        driver.quit();
    }
}
