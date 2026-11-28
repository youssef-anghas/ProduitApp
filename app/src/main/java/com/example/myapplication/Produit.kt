
open class Produit(
    var numero: Int,
    var libelle: String,
    var poids: Double,
    var prix: Double
) {

    open fun afficher() {
        println("Numero : $numero, Libelle : $libelle, Poids : $poids, Prix : $prix")
    }

    fun getPrice(): Double {
        return prix
    }
}
open class Produit(val numero: Int, val libelle: String, val poids: Double, val prix: Double) {
    open fun afficher() {
        println("$numero, $libelle, $poids, $prix")
    }
    fun getPrice(): Double {
        return prix
    }
}
class Telephone(
    numero: Int, libelle: String, poids: Double, prix: Double,
    val tailleEcran: Double, val osVersion: String
) : Produit(numero, libelle, poids, prix) {

    override fun afficher() {
        super.afficher()
        println("$tailleEcran, $osVersion")
    }

    fun estNouveau(): Boolean {
        val parties = osVersion.split(" ")
        val numeroVersion = parties[1].toInt()
        return numeroVersion >= 14
    }
}

fun main() {
    val liste = ArrayList<Produit>()
    liste.add(Produit(1, "Stylo", 0.1, 5.0))
    liste.add(Telephone(2, "Samsung", 0.2, 300.0, 6.5, "Android 14"))
    liste.add(Telephone(3, "Nokia", 0.3, 80.0, 5.0, "Android 11"))
    var trouve: Produit? = null

    for (p in liste) {
        if (p.getPrice() > 100.0) {
            trouve = p
            break
        }
    }
    if (trouve != null) {
        trouve.afficher()
    }
}