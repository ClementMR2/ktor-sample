package fr.btsciel

import fr.btsciel.modules.configureHttp
import fr.btsciel.modules.configureRouting
import fr.btsciel.modules.configureSerialization
import io.ktor.server.application.Application
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty

fun main(args: Array<String>) {
    embeddedServer(Netty, port=8080, host="0.0.0.0", module = Application::module).start(true)
}

fun Application.module() {
    configureRouting()
    configureSerialization()
    configureHttp()
}
