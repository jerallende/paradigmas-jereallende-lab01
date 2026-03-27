object Main {
  def main(args: Array[String]): Unit = {
    println("--- Reddit Post Parser ---")
    val listaSuscripciones = FileIO.readSubscriptions("subscriptions.json")
    listaSuscripciones.foreach { sub =>
      println(s"Subreddit: ${sub._1}")
      println(s"URL: ${sub._2}")
      println("-" * 20)
    }
  }
}
/*object Main {
  def main(args: Array[String]): Unit = {
    val header = s"Reddit Post Parser\n${"=" * 40}"

    val subscriptions: List[String] = FileIO.readSubscriptions()

    val allPosts: List[(String, String)] = subscriptions.map { url =>
      println(s"Fetching posts from: $url")
      val posts = FileIO.downloadFeed(url)
      (url, posts)
    }

    val output = allPosts
      .map { case (url, posts) => Formatters.formatSubscription(url, posts) }
      .mkString("\n")

    println(output)
  }
}
*/
