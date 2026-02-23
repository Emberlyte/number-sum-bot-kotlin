package com.github.emberlyte.database

import com.github.emberlyte.models.NumberModel
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.suspendTransaction
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

object DatabaseFactory {
    fun init() {
        val driverClassName = "org.sqlite.JDBC"
        val jdbcUrl = "jdbc:sqlite:./data.db"

        Database.connect(jdbcUrl, driverClassName)

        transaction {
            SchemaUtils.create(NumberModel)
        }

        suspend fun <T> dbQuery(block: suspend () -> T): T =
            suspendTransaction { block() }
    }
}