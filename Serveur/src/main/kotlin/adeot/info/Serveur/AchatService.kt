package adeot.info.Serveur

import org.springframework.stereotype.Service

@Service
class AchatService {

    private val achats = mutableListOf<Int>()

    fun ajouterAchat(id: Int) {
        achats.add(id)
    }

    fun getAchats(): List<Int> {
        return achats
    }
}