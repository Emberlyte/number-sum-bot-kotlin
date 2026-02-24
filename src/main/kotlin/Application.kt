package com.github.emberlyte

import com.github.emberlyte.database.DatabaseFactory
import com.github.emberlyte.service.DataBaseService
import dev.inmo.tgbotapi.extensions.api.send.sendMessage
import dev.inmo.tgbotapi.extensions.api.telegramBot
import dev.inmo.tgbotapi.extensions.behaviour_builder.buildBehaviourWithLongPolling
import dev.inmo.tgbotapi.types.ChatId
import dev.inmo.tgbotapi.types.RawChatId
import io.github.cdimascio.dotenv.dotenv
import korlibs.time.minutes
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.slf4j.LoggerFactory


private val logger = LoggerFactory.getLogger("BotLogger")

suspend fun main() {

    logger.info("Starting application...")

    val dotenv = dotenv {
        directory = "/app"
        ignoreIfMalformed = true
        ignoreIfMissing = true
    }
    val botToken = dotenv["BOT_TOKEN"]
    val telegramChannelId = dotenv["TELEGRAM_CHANNEL_ID"]

    val channelChatId = ChatId(RawChatId(telegramChannelId.toLong()))

    val bot = telegramBot(botToken)

    logger.info("Initializing database...")
    DatabaseFactory.init()
    logger.info("Database initialized!")

    val dataBaseService = DataBaseService()

    coroutineScope {
        launch {
            while (isActive) {
                val message = dataBaseService.incrementNumber(1)
                bot.sendMessage(channelChatId, message.toString())

                logger.info("Message sent! Number: ${message.toString()}")

                delay(10.minutes)
            }
        }
    }
}
