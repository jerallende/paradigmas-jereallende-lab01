import java.time.{Instant, ZoneId}
import java.time.format.DateTimeFormatter

// Este objeto agrupa tipos de dominio usados en el proyecto.
object Domain {
	// Post representa la información completa de un post de Reddit:
	// (subreddit, title, selftext, date, score, url)
	// - subreddit: nombre del subreddit (ej: "scala")
	// - title: título del post
	// - selftext: contenido del post (puede estar vacío)
	// - date: fecha canonicalizada en UTC (ej: "2024-03-29 00:00:00")
	// - score: puntuación total del post (upvotes - downvotes)
	// - url: enlace directo al post en Reddit
	type Post = (String, String, String, String, Int, String)
}

object TextProcessing {
	// Formatter reutilizable para evitar reconstruir el patrón en cada llamada.
	// Se fija zona UTC para que el resultado sea consistente en cualquier máquina.
	private val utcFormatter: DateTimeFormatter =
		DateTimeFormatter
			.ofPattern("yyyy-MM-dd HH:mm:ss")
			.withZone(ZoneId.of("UTC"))

	// Función pura: recibe segundos UNIX UTC y devuelve fecha canónica legible.
	// Ejemplo: 1711718400 -> "2024-03-29 00:00:00"
	def formatDateFromUTC(utc: Long): String = {
		val instant = Instant.ofEpochSecond(utc)
		utcFormatter.format(instant)
	}
}
