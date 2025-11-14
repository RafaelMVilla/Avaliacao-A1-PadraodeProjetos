public class SistemaRelatorios {

    public void gerarRelatorioOperacional(FabricaRelatorios fabrica) {
        System.out.println("=== Iniciando geração de relatório operacional ===");

    
        Relatorio relatorio = fabrica.criarRelatorio();

        relatorio.prepararDados();
        relatorio.priorizarMetricas();
        relatorio.formatar();
        relatorio.gerarArquivo();

        System.out.println("=== Fim da geração de relatório ===");
        System.out.println();
    }
}
