package adeot.info.Serveur

import org.springframework.stereotype.Service

@Service
class NewsService {

    private val newsList = mutableListOf<News>()
    private var currentId = 1

    fun ajouterNews(titre: String, contenu: String): News {
        val news = News(currentId++, titre, contenu)
        newsList.add(news)
        return news
    }

    fun getAllNews(): List<News> {
        return newsList
    }
}