package fr.btsciel.modules

import fr.btsciel.bdd_MySql.Gestion
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello world!")
        }
        get("/getAll") {
            call.respond(Gestion().getAllEtudiants())
        }
        get("/get/{id}") {
            val id = call.parameters["id"]!!.toInt()

            call.respond(Gestion().getEtudiant(id) as Any)
        }
    }
}