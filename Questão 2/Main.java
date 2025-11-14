public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente(
                "Bitcoin",
                35,
                500_000.0,
                15_000.0,
                10,
                8
        );

        AnalisadorRisco riskAnalyzer = new AnalisadorRisco(new ModeloModerado());

        System.out.println("=== Utilizando Modelo Moderado ===");
        String resultadoModerado = riskAnalyzer.analisarCliente(cliente);
        System.out.println(resultadoModerado);
        System.out.println();

        riskAnalyzer.definirEstrategia(new ModeloAgressivo());
        System.out.println("=== Utilizando Modelo Agressivo ===");
        String resultadoAgressivo = riskAnalyzer.analisarCliente(cliente);
        System.out.println(resultadoAgressivo);
        System.out.println();

        riskAnalyzer.definirEstrategia(new ModeloConservador());
        System.out.println("=== Utilizando Modelo Conservador ===");
        String resultadoConservador = riskAnalyzer.analisarCliente(cliente);
        System.out.println(resultadoConservador);
    }
}
