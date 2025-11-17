package uniquindio.edu.co.gimnasiouqfit.model;

import org.junit.jupiter.api.Test;
import uniquindio.edu.co.gimnasiouqfit.model.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.ArrayList;

public class AdministradorTest {

    @Test
    public void testLoginSuccess() {
        Administrador admin = new Administrador("Juan", "313412", "3129312", 1000000,
                "admin@gmail.com", "1234", new ArrayList<>(), new ArrayList<>(), new ArrayList<>());

        assertEquals("admin@gmail.com",  admin.getCorreo());
        assertEquals("1234", admin.getContrasena());
    }

    @Test
    public void cantidadEstudiantesTest() {

        Clases clases = new Clases("yoga", "9:00", 20, 0, new ArrayList<>(),
                new Entrenador("raul", "3213", "2325456", 200000, "yoga"));
        Estudiante estudiante = new Estudiante("Maria", "32312", "3434343", 45,
                new Membresia(TipoMembresia.MEMBRESIABASICA, TipoCostoMembresia.MENSUAL_50000, "12 de mayo",
                        "12 de junio"));

        clases.agregarUsuario(estudiante);


        assertEquals(1, clases.cantidadObjetosLista());
    }
}
