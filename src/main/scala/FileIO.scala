import scala.io.Source
import scala.util.Using
import org.json4s._
import org.json4s.jackson.JsonMethods._

// JSON4S transforma un texto JSON en una estructura JValue.
// JsonMethods.parse es la función que hace esa conversión.

object FileIO {
  // Subscription representa una suscripción como (nombre, url).
  type Subscription = (String, String)

  // Lee el archivo subscriptions.json y devuelve la lista de suscripciones.
  def readSubscriptions(path: String): Option[List[Subscription]] = {
    try { // Abrimos el archivo usando la ruta recibida por parámetro.
      val source = scala.io.Source.fromFile(path)
      try {
        // Leemos todo el contenido del archivo en un String.
        val jsonText = source.mkString
        // Parseamos el texto JSON a un JValue para poder extraer campos.
        val json = parse(jsonText)
        // Formato por defecto requerido por json4s para usar extract.
        implicit val formats = org.json4s.DefaultFormats
        // Extraemos como lista de mapas y luego convertimos cada entrada
        // a la tupla (name, url).
        val tempSubList = json.extract[List[Map[String, String]]]
        Some(tempSubList.map ( s =>
          (s.getOrElse("name",""), s.getOrElse("url",""))))
      } finally {
        // Cerramos el archivo para evitar fugas de recursos.
        source.close()
      }
    } catch {
      case _: Exception => None
    }
  }
  

  // Descarga segura del feed JSON desde una URL.
  // Using garantiza el cierre del Source incluso si ocurre una excepción.
  // Se devuelve Option[String] para expresar declarativamente éxito (Some)
  // o falla durante la descarga/lectura del stream (None).
  def downloadFeed(url: String): Option[String] = {
    Using(Source.fromURL(url)) { source =>
      source.mkString
    }.toOption
  }
}
