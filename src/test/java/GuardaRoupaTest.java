import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GuardaRoupaTest {
    private GuardaRoupa guardaRoupa;

    @BeforeEach
    void prepararGuardaRoupa() {
        guardaRoupa = new GuardaRoupa(500.00);
    }

    @Test
    @DisplayName("Desconto de 10% em R$ 200 deve resultar em R$ 180")
    void calculaDescontoValido() {
        assertEquals(180.00, guardaRoupa.precoComDesconto(200.00, 10), 0.01);
    }

    @Test
    @DisplayName("Desconto negativo deve ser rejeitado")
    void rejeitaDescontoNegativo() {
        // Errado: percentual negativo aumenta o preço; correto: lançar IllegalArgumentException.
        assertThrows(IllegalArgumentException.class,
                () -> guardaRoupa.precoComDesconto(100.00, -1));
    }

    @Test
    @DisplayName("Desconto acima de 100% deve ser rejeitado")
    void rejeitaDescontoAcimaDeCem() {
        // Errado: desconto maior que 100 gera preço negativo; correto: lançar IllegalArgumentException.
        assertThrows(IllegalArgumentException.class,
                () -> guardaRoupa.precoComDesconto(100.00, 101));
    }

    @Test
    @DisplayName("Preço abaixo do orçamento cabe")
    void aceitaPrecoAbaixoDoOrcamento() {
        assertTrue(guardaRoupa.cabeNoOrcamento(499.99));
    }

    @Test
    @DisplayName("Preço igual ao orçamento também cabe")
    void aceitaPrecoIgualAoOrcamento() {
        // Errado: comparação estrita rejeita igualdade; correto: igualdade deve ser aceita.
        assertTrue(guardaRoupa.cabeNoOrcamento(500.00));
    }

    @Test
    @DisplayName("Preço acima do orçamento não cabe")
    void rejeitaPrecoAcimaDoOrcamento() {
        assertFalse(guardaRoupa.cabeNoOrcamento(500.01));
    }

    @Test
    @DisplayName("Preço abaixo de R$ 200 não é de gala")
    void precoAbaixoDeDuzentosNaoEhDeGala() {
        assertFalse(guardaRoupa.ehDeGala(199.99));
    }

    @Test
    @DisplayName("Preço exatamente R$ 200 não é acima de R$ 200")
    void precoIgualADuzentosNaoEhDeGala() {
        // Errado: >= classifica o limite como gala; correto: somente valores maiores que 200.
        assertFalse(guardaRoupa.ehDeGala(200.00));
    }

    @Test
    @DisplayName("Preço acima de R$ 200 é de gala")
    void precoAcimaDeDuzentosEhDeGala() {
        assertTrue(guardaRoupa.ehDeGala(200.01));
    }

    @Test
    @DisplayName("Duas compras são descontadas do orçamento em sequência")
    void registraDuasCompras() {
        guardaRoupa.registrarCompra(100.00);
        guardaRoupa.registrarCompra(150.00);

        assertEquals(250.00, guardaRoupa.getOrcamento(), 0.01);
    }

    @Test
    @DisplayName("Compra acima do orçamento lança exceção sem alterar o saldo")
    void rejeitaCompraAcimaDoOrcamento() {
        assertThrows(IllegalArgumentException.class,
                () -> guardaRoupa.registrarCompra(500.01));

        assertEquals(500.00, guardaRoupa.getOrcamento(), 0.01);
    }
}
