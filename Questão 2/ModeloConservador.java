public class ModeloConservador implements EstrategiaCalculoRisco {

    @Override
    public String calcularPerfilRisco(Cliente cliente) {
    
        double pontuacao = 0.0;

        pontuacao += (10 - cliente.getToleranciaRisco()) * 2;
        pontuacao += cliente.getIdade() * 0.2;
        pontuacao += cliente.getPatrimonio() / 200_000.0;
        pontuacao -= cliente.getHorizonteInvestimentoAnos() * 0.5;

        String perfil;
        if (pontuacao >= 25) {
            perfil = "Perfil Altamente Conservador";
        } else if (pontuacao >= 15) {
            perfil = "Perfil Conservador";
        } else {
            perfil = "Perfil Conservador para Moderado";
        }

        return String.format("Modelo Conservador - Cliente %s: %s (pontuação: %.2f)",
                cliente.getNome(), perfil, pontuacao);
    }
}
