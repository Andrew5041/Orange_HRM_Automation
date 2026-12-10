package org.orange_hrm.helpers;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.orange_hrm.pages.BasePage;

public class Pagination extends BasePage {

    @FindBy(xpath = "//button[.//i[contains(@class, 'bi-chevron-right')]]")
    private WebElement nextPageButton;

    @FindBy(className = "oxd-loading-spinner")
    protected WebElement loadingSpinner;

    public void goToNextPage() {
        clickButton(nextPageButton);
        waitHelper.waitForInvisibility(loadingSpinner);
    }

    public boolean hasNextPage() {
        try {
            return nextPageButton.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
