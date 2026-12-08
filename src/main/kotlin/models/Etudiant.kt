package fr.btsciel.models

import kotlinx.serialization.Serializable

@Serializable
data class Etudiant(
    var id: Int? = null,
    var firstname: String? = null,
    var lastname: String? = null,
    var age: String? = null,
    var image: String? = null
)
