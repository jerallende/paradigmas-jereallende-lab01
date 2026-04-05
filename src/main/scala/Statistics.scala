import Domain.Post

// Objeto dedicado a calcular estadísticas de posts usando operaciones funcionales.
// Mantiene el paradigma funcional: funciones puras sin efectos secundarios.
object Statistics {

	// Calcula el score total acumulado de posts usando foldLeft.
	// foldLeft es una función de alto orden que recorre la colección con un acumulador.
	//
	// Parámetros:
	//   - posts: lista de posts a procesar
	//   - acumulador inicial: 0 (valor neutro para la suma)
	//   - función: (acum, post) => acum + post._5 (suma el score de cada post al acumulador)
	//
	// Ejemplo visual:
	//   posts = [(r, t, s, d, 10, u), (r, t, s, d, 5, u)]
	//   foldLeft(0)((acc, post) => acc + post._5)
	//   = 0 + 10 + 5 = 15
	def totalScore(posts: List[Post]): Int = {
		posts.foldLeft(0) { (acum, post) =>
			acum + post._5  // post._5 contiene el score
		}
	}

	// Calcula palabras más frecuentes en los títulos de los posts.
	// Retorna lista de (palabra, cantidad) ordenada por cantidad descendente.
	// Paradigma funcional: transforma strings -> palabras -> frecuencias usando map, flatMap, groupBy.
	def topWords(posts: List[Post], limit: Int): List[(String, Int)] = {
		posts
			.flatMap(_._2.toLowerCase.split("\\W+").toList)  // _._2 es el título
			.filter(_.length > 2)  // ignorar palabras muy cortas
			.groupBy(identity)     // agrupar palabras idénticas
			.map { case (word, ocurrencias) => (word, ocurrencias.length) }  // contar frecuencia
			.toList
			.sortBy(-_._2)         // ordenar por frecuencia descendente
			.take(limit)           // tomar solo los primeros N
	}

	// Obtiene los primeros N posts (útil para mostrar "top posts").
	// Función pura: no modifica nada, solo extrae.
	def firstNPosts(posts: List[Post], n: Int): List[Post] = {
		posts.take(n)
	}

	// Genera un reporte de estadísticas para una lista de posts.
	// Combina todas las estadísticas en un formato legible.
	def generateSubredditReport(subredditName: String, posts: List[Post]): String = {
		val totalScoreValue = totalScore(posts)
		val topWordsResult = topWords(posts, 5)
		val top5 = firstNPosts(posts, 5)

		val report = new StringBuilder()
		report.append(s"\n========== r/$subredditName ==========\n")
		report.append(s"Total Score: $totalScoreValue\n")

		report.append("\nTop Words:\n")
		topWordsResult.foreach { case (word, count) =>
			report.append(s"  - $word: $count\n")
		}

		report.append("\nPrimeros 5 Posts:\n")
		top5.zipWithIndex.foreach { case ((sub, title, _, date, score, url), idx) =>
			report.append(s"  ${idx + 1}. [$date] (score: $score) $title\n")
			report.append(s"     $url\n")
		}

		report.toString()
	}
}
