package base

import config.ConfigManager
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.extension.ExtendWith
import org.openqa.selenium.WebDriver
import utils.Logger
import utils.RetryExtension

@ExtendWith(RetryExtension::class)
abstract class BaseTest {
    protected lateinit var driver: WebDriver
    protected val config = ConfigManager.config
    protected val log = Logger(this::class.java.simpleName)

    @BeforeEach
    fun setUp() {
        log.info("Initializing test execution context...")
    }

    @AfterEach
    fun tearDown() {
        log.info("Cleaning up test environment...")
        if (this::driver.isInitialized) {
            DriverFactory.quitDriver()
        }
    }

    protected fun initDriver() {
        if (!this::driver.isInitialized) {
            driver = DriverFactory.getDriver(config.browser, config.headless)
        }
    }
}
