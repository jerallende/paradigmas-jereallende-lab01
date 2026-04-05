import scala.io.Source
import scala.util.Using
import org.json4s._
import org.json4s.jackson.JsonMethods._
import Domain.Post

// sistem interactivo para seleccionar un post de una suscripción en particular

object InteractiveSys {

    type Post = (String, String, String, String)
    def interactiveSistem(data: Map[String, List[Post]]): Unit = {
        //lista de nombre de subs
        val suscripciones = data.keys.toList

        mostrarSuscripciones(suscripciones)

        // opcion elegida
        val indexSub = leerOpcion(suscripciones.length)
        val subElegida = suscripciones(indexSub)
        //posts de la opcion elegida
        val posts = data(subElegida)

        mostrarPosts(posts)

        //post elegido
        val indexPost = leerOpcion(posts.length)
        val postElegido = posts(indexPost)
        //contenido del post elegido
        mostrarPostCompleto(postElegido)
    }

        //muestro laas subs enumerándolas desde 0 con el foreach
    def mostrarSuscripciones(suscripciones: List[String]): Unit = {
        println("\nSuscripciones:")
        suscripciones.zipWithIndex.foreach { case (s, i) =>
        println(s"${i + 1}. $s")
        }
  }

    //muestro los posts enumerándolos desde 0 con foreach
    def mostrarPosts(posts: List[Post]): Unit = {
        println("\nPosts:")
        posts.zipWithIndex.foreach { case (p, i) =>
        println(s"${i + 1}. ${p._2}")
        }
    }

    def mostrarPostCompleto(post: Post): Unit = {
        println(s"Título: ${post._2}")
        println(s"Contenido: ${post._3}")
    }

    def leerOpcion(max: Int): Int = {
        println("\nElegí una opción:")
        val input = scala.io.StdIn.readLine()
        //convertimos a numérico cualquier error
        val index = input.toIntOption.getOrElse(0) -1   

        //confirmamos rango
        if (index >= 0 && index < max) index
        else {
        println("Opción inválida, intentá de nuevo.")
        leerOpcion(max)
        }
    }
}