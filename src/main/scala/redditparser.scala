import Domain.Post
import org.json4s._
import org.json4s.jackson.JsonMethods._

object RedditParser {
	// Necesario para que json4s pueda extraer tipos básicos (String, Double, etc.)
	// usando métodos como extractOpt.
	implicit val formats: DefaultFormats.type = DefaultFormats

	// Función pura: transforma un JSON de Reddit en una lista de Post.
	// No realiza IO, por lo que su salida depende solo del jsonString recibido.
	def parsePosts(jsonString: String): Option[List[Post]] = {
		try {
			// 1) Parseamos el texto JSON a su representación AST (JValue).
			val json = parse(jsonString)
			// 2) Navegamos hasta data.children, que contiene la lista de posts.
			val children = (json \ "data" \ "children").children
			// 3) Convertimos cada elemento a Post.
			// Usamos flatMap + Option para descartar de forma segura posts incompletos.
			Some(children.flatMap { child =>
				val data = child \ "data"

				// extractOpt evita excepciones: devuelve Some(valor) o None.
				// Si falta algún campo obligatorio, ese post se omite.
				for {
					subreddit <- (data \ "subreddit").extractOpt[String]
					title <- (data \ "title").extractOpt[String]
					selftext <- (data \ "selftext").extractOpt[String]
					createdUtc <- (data \ "created_utc").extractOpt[Double]
				score <- (data \ "score").extractOpt[Int]
				url <- (data \ "url").extractOpt[String]
			} yield {
				// Canonicalizamos el timestamp UNIX (segundos) a fecha legible UTC.
				val date = TextProcessing.formatDateFromUTC(createdUtc.toLong)

				// Post = (subreddit, title, selftext, date, score, url)
				(subreddit, title, selftext, date, score, url)
				}
			})
		} catch {
			case _: Exception => None
		}
	}
}
