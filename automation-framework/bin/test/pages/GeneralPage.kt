package pages

import org.openqa.selenium.WebDriver

class GeneralPage(private val driver: WebDriver) {
    fun navigateTo() {
        // Mock navigate to url from config
        driver.get("https://staging.example.com")
    }
}
