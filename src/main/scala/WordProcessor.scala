import Domain.Post
import org.json4s._
import org.json4s.jackson.JsonMethods._

object WordProcessor {
    def tokenize (text: String): List[String] = {
        val words = text.split("[^A-Za-zÁÉÍÓÚÑáéíóúñ]+").toList
        .filter(_.nonEmpty)    
    }
}