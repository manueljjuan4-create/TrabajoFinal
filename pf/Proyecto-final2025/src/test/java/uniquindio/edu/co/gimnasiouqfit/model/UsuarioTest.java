package uniquindio.edu.co.gimnasiouqfit.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void testSetEdadPositiva() {
        Usuario usuario = new Usuario("Ana", "456", "301222333", 18,
                new Membresia(TipoMembresia.MEMBRESIABASICA, TipoCostoMembresia.MENSUAL_50000, "12 de mayo", "12 de junio"));

        usuario.getEdad();

        assertTrue(usuario.getEdad() > 0);

    }

}