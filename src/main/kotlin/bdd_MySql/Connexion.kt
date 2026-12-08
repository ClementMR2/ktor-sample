package fr.btsciel.bdd_MySql

import java.sql.Connection
import java.sql.DriverManager
import java.sql.SQLException

class Connexion(url :String, username:String, password:String) {
    lateinit var conn : Connection

    init {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver")

            conn = DriverManager.getConnection(url, username, password)

            println("Connexion SQL réussie !")

        } catch (e: ClassNotFoundException) {
            println("Driver MySQL introuvable : ${e.message}")

        } catch (e: SQLException) {
            println("Erreur SQL : ${e.message}")
        }
    }

    fun fermerConnexion() {
        conn.close()
    }

    fun getConnexion() : Connection {
        return conn
    }
}