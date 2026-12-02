public class GuardaRoupa {
    private double orcamento;

    public GuardaRoupa(double orcamento) {
        this.orcamento = orcamento;
    }

    /** Desconto entre 0 e 100. */
    public double precoComDesconto(double preco, double percentual) {
        if (percentual < 0 || percentual > 100) {
            throw new IllegalArgumentException("O desconto deve estar entre 0 e 100");
        }
        return preco - (preco * percentual / 100);
    }

    /** Orçamento inclui o valor exato. */
    public boolean cabeNoOrcamento(double preco) {
        return preco <= orcamento;
    }

    /** Gala é acima de 200 reais. */
    public boolean ehDeGala(double preco) {
        return preco > 200.0;
    }

    public void registrarCompra(double preco) {
        if (preco > orcamento) {
            throw new IllegalArgumentException("Orçamento insuficiente");
        }
        orcamento -= preco;
    }

    public double getOrcamento() {
        return orcamento;
    }
}
