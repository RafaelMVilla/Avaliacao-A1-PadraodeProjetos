public class FabricaRelatorioSemanal implements FabricaRelatorios {

    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}
