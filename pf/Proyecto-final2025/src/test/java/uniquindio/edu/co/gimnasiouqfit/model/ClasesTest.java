package uniquindio.edu.co.gimnasiouqfit.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CLasesTest {

    @Test
    void testCupoMaximo() {
        Clases clases = new Clases("yoga", "9:00", 8, 0, new ArrayList<>(),
                new Entrenador("raul", "3213", "2325456", 200000, "yoga"));
        clases.getCupoMaximo();

        assertTrue(clases.getCupoMaximo() > 0);

    }

}