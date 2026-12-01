package dev.confusedalex.thegoldeconomy

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.bukkit.plugin.java.JavaPlugin
import java.net.URI
import java.util.function.Consumer

class UpdateChecker(private val plugin: JavaPlugin) {
    companion object {
        const val MODRINTH_URL = "https://modrinth.com/plugin/thegoldeconomy"
        private const val VERSIONS_API = "https://api.modrinth.com/v2/project/thegoldeconomy/version"
    }

    fun getVersion(consumer: Consumer<String>) {
        plugin.server.asyncScheduler.runNow(plugin) {
            try {
                val connection = URI.create(VERSIONS_API).toURL().openConnection()
                connection.setRequestProperty("User-Agent", "confusedalex/GoldEconomy/${plugin.description.version}")
                val body = connection.getInputStream().bufferedReader().use { it.readText() }
                Json.parseToJsonElement(body).jsonArray.firstOrNull()
                    ?.let { consumer.accept(it.jsonObject["version_number"]!!.jsonPrimitive.content) }
            } catch (e: Exception) {
                plugin.logger.info("Unable to check for updates: ${e.message}")
            }
        }
    }
}
