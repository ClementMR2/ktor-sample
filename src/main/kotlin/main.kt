package fr.btsciel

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
