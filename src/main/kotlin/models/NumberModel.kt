package com.github.emberlyte.models

import org.jetbrains.exposed.v1.core.Table

object NumberModel: Table("numbers") {
    val id = integer("id").autoIncrement()
    val number = long("number")

    override val primaryKey = PrimaryKey(id)
}
