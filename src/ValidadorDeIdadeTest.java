import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidadorDeIdadeTest {
    @Test
    void maiordeIdade(){

        ValidadorDeIdade validar = new ValidadorDeIdade();

        boolean resultado = validar.maiordeIdade(19);
        assertTrue(resultado);
    }
    @Test
    void menordeIdade(){
        ValidadorDeIdade validar = new ValidadorDeIdade();

        boolean resultado = validar.maiordeIdade(17);
        assertFalse(resultado);
    }
    @Test
    void igualDezoito(){
        ValidadorDeIdade validar = new ValidadorDeIdade();

        boolean resultado = validar.maiordeIdade(18);
        assertTrue(resultado);
    }
}
