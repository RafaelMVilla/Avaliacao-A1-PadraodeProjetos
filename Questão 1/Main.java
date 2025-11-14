public class Main {

    public static void main(String[] args) {

        SistemaRelatorios sistema = new SistemaRelatorios();

        FabricaRelatorios fabricaDiaria = new FabricaRelatorioDiario();
        System.out.println("Gerando Relatório Diário:");
        sistema.gerarRelatorioOperacional(fabricaDiaria);

        FabricaRelatorios fabricaSemanal = new FabricaRelatorioSemanal();
        System.out.println("Gerando Relatório Semanal:");
        sistema.gerarRelatorioOperacional(fabricaSemanal);

    }
}
