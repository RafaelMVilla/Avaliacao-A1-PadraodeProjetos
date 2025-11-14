public class ModeloModerado implements EstrategiaCalculoRisco {

    @Override
    public String calcularPerfilRisco(Cliente cliente) {
        
        double pontuacao = 0.0;

        pontuacao += cliente.getToleranciaRisco() * 2;
        pontuacao += cliente.getHorizonteInvestimentoAnos() * 1.5;
        pontuacao += cliente.getPatrimonio() / 150_000.0;
        pontuacao -= cliente.getIdade() * 0.15;

        String perfil;
        if (pontuacao >= 25) {
            perfil = "Perfil Moderado para Agressivo";
        } else if (pontuacao >= 15) {
            perfil = "Perfil Moderado";
        } else {
            perfil = "Perfil Moderado para Conservador";
        }

        return String.format("Modelo Moderado - Cliente %s: %s (pontuação: %.2f)",
                cliente.getNome(), perfil, pontuacao);
    }
}
