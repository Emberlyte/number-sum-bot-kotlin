package com.github.emberlyte.service

import com.github.emberlyte.models.NumberModel
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.jetbrains.exposed.v1.jdbc.update

class DataBaseService {

    init {
        transaction {
            SchemaUtils.create(NumberModel)
            if (NumberModel.selectAll().empty()) {
                NumberModel.insert {
                    it[number] = 0L
                }
            }
        }
    }

    fun incrementNumber(targetId: Int): Long? {
        return transaction<Long?> {
            val row = NumberModel.selectAll()
                .where { NumberModel.id eq targetId }
                .singleOrNull() ?: return@transaction null

            val updated = row[NumberModel.number] + 1L

            NumberModel.update({ NumberModel.id eq targetId }) {
                it[number] = updated
            }

            updated
        }
    }
}