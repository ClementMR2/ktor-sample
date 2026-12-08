package fr.btsciel.bdd_MySql

import fr.btsciel.models.Etudiant

class Gestion(url : String = "jdbc:mysql://localhost:3306/etudiants", username : String = "root", password : String = "root") {
    var maConnexion: Connexion = Connexion(url, username, password)

    fun getEtudiant(id: Int) : Etudiant? {
        val prs = maConnexion.getConnexion().prepareStatement("SELECT * FROM info WHERE id = ?")
        prs.setInt(1, id)
        val rp = prs.executeQuery()

        return if (rp.next()) {
            Etudiant(
                rp.getInt("id"),
                rp.getString("firstname"),
                rp.getString("lastname"),
                rp.getString("age"),
                rp.getString("image")
            )
        } else null;
    }

    fun getAllEtudiants() : ArrayList<Etudiant?> {
        val prs = maConnexion.getConnexion().prepareStatement("SELECT * FROM info")
        val rp = prs.executeQuery()

        val etudiants = ArrayList<Etudiant?>()

        while (rp.next()) {
            etudiants.add(Etudiant(
                rp.getInt("id"),
                rp.getString("firstname"),
                rp.getString("lastname"),
                rp.getString("age"),
                rp.getString("image")
            ))

            //println("${rp.getString("firstname")} ${rp.getString("lastname")}")
        }

        return etudiants;
    }
}