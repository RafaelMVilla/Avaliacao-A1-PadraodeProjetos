public class AnalisadorRisco {

    private EstrategiaCalculoRisco estrategia;

    public AnalisadorRisco(EstrategiaCalculoRisco estrategia) {
        this.estrategia = estrategia;
    }

    public void definirEstrategia(EstrategiaCalculoRisco estrategia) {
        this.estrategia = estrategia;
    }

    public String analisarCliente(Cliente cliente) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de cálculo de risco não definida.");
        }
        return estrategia.calcularPerfilRisco(cliente);
    }
}