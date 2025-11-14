public class RelatorioDiario implements Relatorio {

    @Override
    public void prepararDados() {
        System.out.println("[Relatório Diário] Coletando dados das entregas do dia (rotas, atrasos, ocorrências)...");
    }

    @Override
    public void priorizarMetricas() {
        System.out.println("[Relatório Diário] Priorizando métricas operacionais: tempo médio de entrega, atrasos e falhas...");
    }

    @Override
    public void formatar() {
        System.out.println("[Relatório Diário] Formatando em layout enxuto para acompanhamento diário pelo time operacional...");
    }

    @Override
    public void gerarArquivo() {
        System.out.println("[Relatório Diário] Gerando arquivo PDF do relatório diário.");
    }
}
