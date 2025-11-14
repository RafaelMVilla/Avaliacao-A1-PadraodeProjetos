public class ModeloAgressivo implements EstrategiaCalculoRisco {

    @Override
    public String calcularPerfilRisco(Cliente cliente) {
    
        double pontuacao = 0.0;

        pontuacao += cliente.getToleranciaRisco() * 3;
        pontuacao += cliente.getHorizonteInvestimentoAnos() * 2;
        pontuacao += cliente.getPatrimonio() / 100_000.0;
        pontuacao -= cliente.getIdade() * 0.1;

        String perfil;
        if (pontuacao >= 40) {
            perfil = "Perfil Agressivo Alto";
        } else if (pontuacao >= 25) {
            perfil = "Perfil Agressivo";
        } else {
            perfil = "Perfil Moderado com Tendência a Agressivo";
        }

        return String.format("Modelo Agressivo - Cliente %s: %s (pontuação: %.2f)",
                cliente.getNome(), perfil, pontuacao);
    }
}
