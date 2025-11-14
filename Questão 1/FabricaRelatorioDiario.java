public class FabricaRelatorioDiario implements FabricaRelatorios {

    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}
