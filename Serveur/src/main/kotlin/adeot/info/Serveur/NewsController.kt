package adeot.info.Serveur

import org.springframework.web.bind.annotation.*

data class NewsRequest(
    val titre: String,
    val contenu: String
)

@RestController
@RequestMapping("/news")
class NewsController(private val newsService: NewsService) {

    @PostMapping
    fun ajouterNews(@RequestBody request: NewsRequest): News {
        return newsService.ajouterNews(request.titre, request.contenu)
    }

    @GetMapping
    fun getNews(): List<News> {
        return newsService.getAllNews()
    }
}