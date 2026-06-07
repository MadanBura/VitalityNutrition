package base

import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.firefox.FirefoxDriver
import org.openqa.selenium.firefox.FirefoxOptions
import java.time.Duration

object DriverFactory {
    private val driverThreadLocal = ThreadLocal<WebDriver>()

    fun getDriver(browser: String, headless: Boolean): WebDriver {
        if (driverThreadLocal.get() == null) {
            val driver = when (browser.lowercase()) {
                "chrome" -> {
                    val options = ChromeOptions().apply {
                        if (headless) {
                            addArguments("--headless=new")
                        }
                        addArguments("--no-sandbox")
                        addArguments("--disable-dev-shm-usage")
                    }
                    ChromeDriver(options)
                }
                "firefox" -> {
                    val options = FirefoxOptions().apply {
                        if (headless) {
                            addArguments("-headless")
                        }
                    }
                    FirefoxDriver(options)
                }
                else -> throw IllegalArgumentException("Browser $browser not supported")
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10))
            driver.manage().window().maximize()
            driverThreadLocal.set(driver)
        }
        return driverThreadLocal.get()
    }

    fun quitDriver() {
        driverThreadLocal.get()?.let {
            it.quit()
            driverThreadLocal.remove()
        }
    }
}
