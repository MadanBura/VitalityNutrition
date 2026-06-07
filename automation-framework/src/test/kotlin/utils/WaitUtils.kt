package utils

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

object WaitUtils {
    fun waitForElementVisible(driver: WebDriver, locator: By, timeoutInSeconds: Long = 10): WebElement {
        val wait = WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
    }

    fun waitForElementClickable(driver: WebDriver, locator: By, timeoutInSeconds: Long = 10): WebElement {
        val wait = WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
        return wait.until(ExpectedConditions.elementToBeClickable(locator))
    }
}
