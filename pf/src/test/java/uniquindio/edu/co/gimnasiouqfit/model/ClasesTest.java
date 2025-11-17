package uniquindio.edu.co.gimnasiouqfit.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ClasesTest {

    @Test
    void cupo() {
        Clases clases = new Clases("yoga", "9:00", 20, 0, new ArrayList<>(),
                new Entrenador("raul", "3213", "2325456", 200000, "yoga"));

   assertTrue(clases.getCupoMaximo()>0);



    }

}