package fr.btsciel.bdd_MySql

import fr.btsciel.models.Etudiant

class Gestion(url : String = "jdbc.mysql://localhost:3306/etudiants", username : String = "root", password : String = "root") {
    lateinit var maConnexion: Connexion

    init {
        maConnexion = Connexion(url, username, password)
    }
    
    fun getEtudiant(id: Int) : Etudiant? {
        val prs = maConnexion.getConnexion().prepareStatement("SELECT * FROM info WHERE id = ?")
        prs.setInt(1, id)
        val rp = prs.executeQuery()

        if (rp.next()) {
            return Etudiant(
                rp.getInt("id"),
                rp.getString("firstname"),
                rp.getString("lastname"),
                rp.getString("age"),
                rp.getString("image")
            )
        } else return null;
    }
}