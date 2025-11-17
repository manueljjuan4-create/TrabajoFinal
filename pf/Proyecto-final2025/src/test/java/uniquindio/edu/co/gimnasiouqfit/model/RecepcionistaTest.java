package uniquindio.edu.co.gimnasiouqfit.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class RecepcionistaTest {

    @Test
    void testUsuarioMayorDe13() {
        Recepcionista recepcionista= new Recepcionista("Juan", "313412", "3129312", 1000000, new ArrayList<>(),
                new ArrayList<>());
        Estudiante estudiante = new Estudiante("Maria", "32312", "3434343", 45,
                new Membresia(TipoMembresia.MEMBRESIABASICA, TipoCostoMembresia.MENSUAL_50000, "12 de mayo", "12 de junio"));

        recepcionista.agregarUsuario(estudiante);


        assertTrue(recepcionista.getListUsuarios().contains(estudiante));
    }
}