public class FabricaRelatorioEmergencial implements FabricaRelatorios {

    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioEmergencial();
    }
}
