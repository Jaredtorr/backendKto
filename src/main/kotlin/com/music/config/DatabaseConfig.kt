
package com.music.config
import org.jetbrains.exposed.sql.Database

object DatabaseConfig {
    fun connect() {
        try {
        Database.connect(
            url="jdbc:postgresql://localhost:5432/Music",
            driver="org.postgresql.Driver",
            user="postgres",
            password="postgres"
        )
        } catch (e: Exception) {
            println("Error conectando la base de datos: ${e.message}")
            e.printStackTrace()
        }
    }
}
