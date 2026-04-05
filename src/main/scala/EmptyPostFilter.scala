import Domain.Post
import org.json4s._
import org.json4s.jackson.JsonMethods._

object EmptyPostFilter {
	//recibimos una lista de posts y devolvemos la misma lista sin los post
    // vacíos de contenido o sin título
    def emptyPostFilter(posts: List[Post]): List[Post] = {
        //filter general para la lista
        posts.filter{ post=>
            //accedemos al título y contenido para comprobar las condiciones
            val title = post._2
            val selftext = post._3
            
            //agregamos las condiciones (.tim para mostrar el contenido sin espacios)
            title.trim.nonEmpty && selftext.trim.nonEmpty
        }
    }
}
