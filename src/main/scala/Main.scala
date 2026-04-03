import Domain.Post
import WordProcessor

object Main {
  def main(args: Array[String]): Unit = {
    val header = s"Reddit Post Parser\n${"=" * 40}"
    println(header)

    // Leemos subscriptions.json y nos quedamos solo con las URLs.
    // readSubscriptions devuelve List[(nombre, url)], por eso tomamos _._2.
    val subscriptions = FileIO.readSubscriptions("subscriptions.json")
    val urls: List[String] = subscriptions.map(_._2)

    // Descargamos y parseamos cada feed.
    // flatMap permite combinar resultados y, cuando falla una descarga,
    // retornar lista vacía sin romper el flujo general.
    val allPosts: List[Post] = urls.flatMap { url =>
      println(s"Fetching posts from: $url")

      FileIO.downloadFeed(url) match {
        case Some(jsonString) =>
          RedditParser.parsePosts(jsonString)
        case None =>
          println(s"Error downloading feed from $url")
          List.empty[Post]
      }
    }

    // filtramos todos los Posts obtenidos quitando los vacíos en selftext y title
    val validPosts : List[Post] = EmptyPostFilter.emptyPostFilter(allPosts)

    val words = WordProcessor.tokenize(post.selftext){ post =>
      WordProcessor.tokenize(post.selftext)
    }
    val filteredWords = WordProcessor.filtered(words)
    val definitiveWords = WordProcessor.removeStopwords(filteredWords)

    // Mostramos un resumen básico para validar extracción.
    validPosts.foreach { case (sub, title, _, date) =>
      println(s"[$date] r/$sub: $title")
    }
  }
}
