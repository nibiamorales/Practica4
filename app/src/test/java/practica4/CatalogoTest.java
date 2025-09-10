package practica4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CatalogoTest {

    private Catalogo catalogo;
    private Pelicula p1;
    private Pelicula p2;

    @BeforeEach
    void setUp() {
        catalogo = new Catalogo();
        p1 = new Pelicula("El Señor de los Anillos", "Peter Jackson", 2001, "Fantasía", 178);
        p2 = new Pelicula("Forrest Gump", "Robert Zemeckis", 1994, "Drama", 142);
    }

    @Test
    void testConstructorCatalogoIniciaVacio() {
        String listado = catalogo.getPeliculas();
        assertEquals("No hay películas en el catálogo.\n", listado);
        assertTrue(catalogo.toString().contains("Catálogo con 0 película(s)"));
    }

    @Test
    void testAgregarPelicula_IgnoraNull_Y_AgregaCorrecto() {
        // Agregar null NO debe tronar ni agregar
        catalogo.agregarPelicula(null);
        assertEquals("No hay películas en el catálogo.\n", catalogo.getPeliculas());
        assertTrue(catalogo.toString().contains("Catálogo con 0 película(s)"));

        // Agrega una
        catalogo.agregarPelicula(p1);
        String lista1 = catalogo.getPeliculas();
        assertTrue(lista1.contains("— Película #1 —"));
        assertTrue(lista1.contains("Titulo: El Señor de los Anillos"));
        assertFalse(lista1.contains("— Película #2 —"));
        assertTrue(catalogo.toString().contains("Catálogo con 1 película(s)"));

        // Agrega otra
        catalogo.agregarPelicula(p2);
        String lista2 = catalogo.getPeliculas();
        assertTrue(lista2.contains("— Película #1 —"));
        assertTrue(lista2.contains("— Película #2 —"));
        assertTrue(lista2.contains("Titulo: Forrest Gump"));
        assertTrue(catalogo.toString().contains("Catálogo con 2 película(s)"));
    }

    @Test
    void testGetPeliculas_FormatoYContenido() {
        catalogo.agregarPelicula(p1);
        catalogo.agregarPelicula(p2);

        String listado = catalogo.getPeliculas();

        // Encabezados y separadores
        assertTrue(listado.contains("— Película #1 —"));
        assertTrue(listado.contains("------------------------------"));
        assertTrue(listado.contains("— Película #2 —"));

        // Contenido de p1
        assertTrue(listado.contains("Titulo: El Señor de los Anillos"));
        assertTrue(listado.contains("Director: Peter Jackson"));
        assertTrue(listado.contains("Año de estreno: 2001"));
        assertTrue(listado.contains("Genero: Fantasía"));
        assertTrue(listado.contains("Duracion 178 min"));

        // Contenido de p2
        assertTrue(listado.contains("Titulo: Forrest Gump"));
        assertTrue(listado.contains("Director: Robert Zemeckis"));
        assertTrue(listado.contains("Año de estreno: 1994"));
        assertTrue(listado.contains("Genero: Drama"));
        assertTrue(listado.contains("Duracion 142 min"));
    }

    @Test
    void testBuscarPeliculaPorTitulo_Encontrada_NoEncontrada_CaseInsensitive_Edges() {
        catalogo.agregarPelicula(p1);
        catalogo.agregarPelicula(p2);

        // Encontrada exacta
        Pelicula r1 = catalogo.buscarPeliculaPorTitulo("Forrest Gump");
        assertNotNull(r1);
        assertEquals("Forrest Gump", r1.getTitulo());

        // Encontrada case-insensitive
        Pelicula r2 = catalogo.buscarPeliculaPorTitulo("el señor de los anillos");
        assertNotNull(r2);
        assertEquals("El Señor de los Anillos", r2.getTitulo());

        // No encontrada
        Pelicula r3 = catalogo.buscarPeliculaPorTitulo("Titanic");
        assertNull(r3);

        // Edge: null o vacío → regresa null (tu método imprime y regresa null)
        assertNull(catalogo.buscarPeliculaPorTitulo(null));
        assertNull(catalogo.buscarPeliculaPorTitulo("   "));
    }
}
