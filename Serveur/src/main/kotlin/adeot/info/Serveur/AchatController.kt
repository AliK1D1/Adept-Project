package adeot.info.Serveur

import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/achats")
class AchatController(private val achatService: AchatService) {

    @PostMapping
    fun ajouterAchat(@RequestParam id: Int): String {
        achatService.ajouterAchat(id)
        return "Achat ajouté ✅"
    }

    @GetMapping
    fun getAchats(): List<Int> {
        return achatService.getAchats()
    }
}