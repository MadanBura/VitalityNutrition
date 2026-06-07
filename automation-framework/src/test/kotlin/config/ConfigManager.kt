package config

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import java.io.File

data class AppConfig(
    val env: String = "staging",
    val baseUrl: String = "https://staging.api.example.com",
    val uiUrl: String = "https://staging.example.com",
    val browser: String = "chrome",
    val headless: Boolean = true,
    val timeout: Int = 10,
    val dbUrl: String = "jdbc:postgresql://localhost:5432/testdb",
    val dbUser: String = "postgres",
    val dbPassword: String = "password"
)

object ConfigManager {
    val config: AppConfig

    init {
        val mapper = ObjectMapper(YAMLFactory()).registerKotlinModule()
        val configFile = File("src/test/resources/config.yaml")
        config = if (configFile.exists()) {
            mapper.readValue(configFile, AppConfig::class.java)
        } else {
            val resourceStream = this::class.java.classLoader.getResourceAsStream("config.yaml")
            if (resourceStream != null) {
                mapper.readValue(resourceStream, AppConfig::class.java)
            } else {
                AppConfig()
            }
        }
    }
}
