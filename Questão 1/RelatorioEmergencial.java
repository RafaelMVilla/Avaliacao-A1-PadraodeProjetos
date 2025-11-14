public class RelatorioEmergencial implements Relatorio {

    @Override
    public void prepararDados() {
        System.out.println("[Relatório Emergencial] Coletando dados críticos em tempo real (ocorrências graves, incidentes, paradas)...");
    }

    @Override
    public void priorizarMetricas() {
        System.out.println("[Relatório Emergencial] Priorizando métricas de risco e impacto: entregas afetadas, rotas bloqueadas, clientes críticos...");
    }

    @Override
    public void formatar() {
        System.out.println("[Relatório Emergencial] Formatando relatório em layout de alerta, com destaque visual para incidentes...");
    }

    @Override
    public void gerarArquivo() {
        System.out.println("[Relatório Emergencial] Gerando relatório emergencial em formato HTML para envio imediato por e-mail.");
    }
}
