package fr.btsciel.bdd_MySql

import java.sql.Connection
import java.sql.DriverManager
import java.sql.SQLException

class Connexion(url :String, username:String, password:String) {
    lateinit var conn : Connection

    init {
        try {
            Class.forName("com.mysql.jdbc.Driver")
        } catch(e : ClassNotFoundException) {
            println("Driver not found")
        }

        try {
            conn = DriverManager.getConnection(url, username, password)
        } catch (e: SQLException) {
            println("Error in Connexion")
        }
    }

    fun fermerConnexion() {
        conn.close()
    }

    fun getConnexion() : Connection {
        return conn
    }
}