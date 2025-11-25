import articulos.AlbumMusica;
import articulos.Libro;
import articulos.Pelicula;
import articulos.Videojuego;
import usuarios.Administrador;
import usuarios.Cliente;

public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Libro 1", 2010, 6, "Autor 1", 100, Libro.Genero.FANTASIA);
        Libro libro2 = new Libro("Libro 2", 1900, 7, "Autor 2", 400, Libro.Genero.HISTORIA);

        Pelicula pelicula1 = new Pelicula("Película 1", 2009, 3.14, "Director 1", 120);
        Pelicula pelicula2 = new Pelicula("Película 2", 1998, 5.99, "Director 2", 200);

        AlbumMusica album1 = new AlbumMusica("Álbum 1", 2020, 8.5, "Autor 1", 14, false);
        AlbumMusica album2 = new AlbumMusica("Álbum 2", 2021, 1.25, "Autor 2", 1, true);

        Videojuego videojuego1 = new Videojuego("Juego 1", 2003, 6.78, "Director 1", "Plataformas 1", 3);
        Videojuego videojuego2 = new Videojuego("Juego 2", 1997, 4.56, "Director 2", "Plataformas 2", 18);

        Cliente cliente1 = new Cliente("Cliente 1", "abcd", 1, 2002, libro1, 33);
        Cliente cliente2 = new Cliente("Cliente 2", "1234", 2, 1998, videojuego1, 45);

        Administrador administrador1 = new Administrador("Admin 1", "admin", 3, 1999, Administrador.Rol.JEFE);

        administrador1.asignarArticulo(cliente1, album1);
    }
}