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
        get("/etudiants") {
            call.respond(Gestion().getAllEtudiants())
        }
        get("/etudiant/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()

            if (id == null) {
                call.respondText("ID invalide")
                return@get
            }

            call.respond(Gestion().getEtudiant(id) as Any)
        }
    }
}