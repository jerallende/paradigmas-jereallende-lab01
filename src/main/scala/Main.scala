import Domain.Post

object Main {
  def main(args: Array[String]): Unit = {
    val header = s"Reddit Post Parser - Estadísticas\n${"=" * 50}"
    println(header)

    // Leemos subscriptions.json
    val subscriptions = FileIO.readSubscriptions("subscriptions.json")
      .getOrElse(List.empty)

    // Descargamos y parseamos los feeds de las suscripciones
    val allPosts: List[Post] = subscriptions.flatMap { case (name, url) =>
      println(s"Fetching posts from: $url")
      FileIO.downloadFeed(url) match {
        case Some(jsonString) =>
          RedditParser.parsePosts(jsonString) match {
            case Some(posts) =>
              println(s"  ✓ Parsed ${posts.length} posts")
              posts
            case None =>
              println(s"  ✗ Error parsing JSON from $url")
              List.empty[Post]
          }
        case None =>
          println(s"  ✗ Error downloading feed from $url")
          List.empty[Post]
      }
    }

    // Agrupamos los posts por subreddit (_._1 es el nombre del subreddit)
    val postsGroupedBySub: Map[String, List[Post]] = allPosts.groupBy(_._1)

    // Generamos informe para cada subreddit
    println(s"\n${"=" * 50}\nINFORME POR SUBREDDIT\n${"=" * 50}")

    postsGroupedBySub.foreach { case (subreddit, posts) =>
      // Construimos y imprimimos el reporte usando Statistics
      val report = Statistics.generateSubredditReport(subreddit, posts)
      println(report)
    }

    println(s"${"=" * 50}\nProceso completado.")
  }
}
