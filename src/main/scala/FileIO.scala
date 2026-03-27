import scala.io.Source
import org.json4s._
import org.json4s.jackson.JsonMethods._

//Cuando JSON4S lee un JSON, lo convierte en objetos de Scala. Todos heredan de JValue
//org.json4s.jackson.JsonMethods provee funciones clave como parse, Toma un JSON  y lo convierte en un JValue

object FileIO {
  type Subscription = (String, String) 
  // Pure function to read subscriptions from a JSON file
  def readSubscriptions(path: String): List[Subscription] = {
    //Abrimos el archivo usando la ruta proporcionada
    val source = scala.io.Source.fromFile(path)
    try {
      //Leemos todo el contenido del archivo y lo guardamos en un String
      val jsonText = source.mkString
      //Transformamos el String en un objeto JValue
      val json = parse(jsonText)
      //Configuramos el formato por defecto para la extracción
      implicit val formats = org.json4s.DefaultFormats
      //utlizamos .map para convertir cada elemento del JSON en una tupla (name, url)
      val tempSubList = json.extract[List[Map[String, String]]]
      tempSubList.map { s =>
        (s("name"), s("url"))}
    } finally {
      //evitar leaks
      source.close()
    }
     // List(
     // "https://www.reddit.com/r/scala/.json?count=10",
     // "https://www.reddit.com/r/learnprogramming/.json?count=10"
     //)
  }
  
  // Pure function to download JSON feed from a URL
  def downloadFeed(url: String): String = {
    val source = Source.fromURL(url)
    source.mkString
  }
}
