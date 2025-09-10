package practica4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.Year;

public class PeliculaTest {

    @Test
    void testConstructorYPersistenciaDatos() {
        Pelicula p = new Pelicula("El Padrino", "Francis Ford Coppola", 1972, "Drama", 175);

        // Solo hay getter de título; el resto se valida vía getInformacion()
        assertEquals("El Padrino", p.getTitulo());

        String info = p.getInformacion();
        assertTrue(info.contains("Titulo: El Padrino"));
        assertTrue(info.contains("Director: Francis Ford Coppola"));
        assertTrue(info.contains("Año de estreno: 1972"));
        assertTrue(info.contains("Genero: Drama"));
        assertTrue(info.contains("Duracion 175 min"));

        // La línea de 'Clásica' depende de la lógica (>25 años)
        String clasicaEsperada = p.esClasica() ? "Clásica: Sí" : "Clásica: No";
        assertTrue(info.contains(clasicaEsperada));
    }

    @Test
    void testEsClasica_BordeDe25Anios() {
        int actual = Year.now().getValue();

        // Más de 25 años → clásica
        Pelicula vieja = new Pelicula("Vieja", "Dir", actual - 26, "Género", 100);
        assertTrue(vieja.esClasica());

        // Exactamente 25 años → NO clásica (porque usa > 25)
        Pelicula borde = new Pelicula("Borde", "Dir", actual - 25, "Género", 100);
        assertFalse(borde.esClasica());

        // 10 años → NO clásica
        Pelicula reciente = new Pelicula("Reciente", "Dir", actual - 10, "Género", 100);
        assertFalse(reciente.esClasica());
    }

    @Test
    void testToString_DevuelveMismaInfoQueGetInformacion() {
        Pelicula p = new Pelicula("Matrix", "Hermanas Wachowski", 1999, "Ciencia Ficción", 136);
        assertEquals(p.getInformacion(), p.toString());
    }
}
