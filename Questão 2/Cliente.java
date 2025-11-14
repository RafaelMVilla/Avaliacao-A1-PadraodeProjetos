public class Cliente {

    private String nome;
    private int idade;
    private double patrimonio;
    private double rendaMensal;
    private int horizonteInvestimentoAnos;
    private int toleranciaRisco;

    public Cliente(String nome, int idade, double patrimonio, double rendaMensal,
                   int horizonteInvestimentoAnos, int toleranciaRisco) {
        this.nome = nome;
        this.idade = idade;
        this.patrimonio = patrimonio;
        this.rendaMensal = rendaMensal;
        this.horizonteInvestimentoAnos = horizonteInvestimentoAnos;
        this.toleranciaRisco = toleranciaRisco;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getPatrimonio() {
        return patrimonio;
    }

    public double getRendaMensal() {
        return rendaMensal;
    }

    public int getHorizonteInvestimentoAnos() {
        return horizonteInvestimentoAnos;
    }

    public int getToleranciaRisco() {
        return toleranciaRisco;
    }
}
