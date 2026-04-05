
import Domain.Post


object Main {
  def main(args: Array[String]): Unit = {
    println(s"Reddit Post Parser\n${"=" * 40}")
    val subscriptions = FileIO.readSubscriptions("subscriptions.json")
      .getOrElse(List.empty)

    val allPosts: List[Post] = subscriptions.flatMap { case (name, url) =>
      FileIO.downloadFeed(url) match {
        case Some(jsonString) =>
          RedditParser.parsePosts(jsonString).getOrElse(List.empty)
        case None =>
          List.empty[Post]
      }
    }
    val validPosts: List[Post] = EmptyPostFilter.emptyPostFilter(allPosts)

    val allContent = validPosts.map(_._3).mkString(" ")
    val tokens = WordProcessor.tokenize(allContent)
    val filteredWords = WordProcessor.filtered(tokens)
    val definitiveWords = WordProcessor.removeStopwords(filteredWords)
    // Mostramos un resumen basico para validar extraccion
    validPosts.foreach { case (sub, title, _, date) =>
      println(s"[$date] r/$sub: $title")
    }
    val data: Map[String, List[Post]] = validPosts.groupBy(_._1)
    InteractiveSys.interactiveSistem(data)
  }
}
