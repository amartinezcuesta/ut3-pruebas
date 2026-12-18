package gimnasio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ClaseDirigidaTest {

    private ClaseDirigida spinning;
    private Socio Alex;

    @BeforeEach
    void prepararElGym (){
        spinning = new ClaseDirigida("Spinning", 2);
        Alex = new Socio("S-001", "Alex", true);
    }

    @Test
    @DisplayName("Un socio con la cuota al día entra si hay plaza")
    void socioConCuotaAlDiaEntra() {
        boolean inscrito = spinning.inscribir(Alex); // Actuar
        assertTrue(inscrito); // Comprobar
        assertEquals(1, spinning.plazasLibres());
    }

    @Test
    @DisplayName("El aforo no se puede superar")
    void aforoNoSePuedeSuperar() {
        Socio Marlene = new Socio("S-002", "Marlene", true);
        Socio Ellie = new Socio("S-003", "Ellie", true);
        spinning.inscribir(Alex);
        spinning.inscribir(Marlene);

        assertFalse(spinning.inscribir(Ellie)); // Comprobación

    }

    @ParameterizedTest(name = "un aforo de {0} no vale")
    @ValueSource(ints = {0, -1, -5})
    @DisplayName("No se puede crear una clase con aforo no positivo")
    void aforoNoValidoLanzaExcepcion(int aforo) {
        assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("Spinning", aforo));
    }

    @Test
    @DisplayName("Un socio con la cuota sin pagar no entra a las clases")
    void socioSinCuotaAlDiaNoEntra() {
        Socio Pedro = new Socio("S-002", "Pedro", false);
        boolean inscrito = spinning.inscribir(Pedro); // Actuar
        assertFalse(inscrito); // Comprobar
    }

}