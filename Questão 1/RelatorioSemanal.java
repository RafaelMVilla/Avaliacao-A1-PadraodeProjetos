public class RelatorioSemanal implements Relatorio {

    @Override
    public void prepararDados() {
        System.out.println("[Relatório Semanal] Coletando dados consolidados da semana (KPI, SLA, custos)...");
    }

    @Override
    public void priorizarMetricas() {
        System.out.println("[Relatório Semanal] Priorizando métricas estratégicas: nível de serviço, custo por entrega, produtividade...");
    }

    @Override
    public void formatar() {
        System.out.println("[Relatório Semanal] Formatando com gráficos e resumo executivo para gestores...");
    }

    @Override
    public void gerarArquivo() {
        System.out.println("[Relatório Semanal] Gerando arquivo CSV do relatório semanal para BI.");
    }
}
