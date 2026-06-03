public class DadosMissao {
    private String coordenadas;
    private double nivelCombustivel; 
    private String trajetoria;
    private int numeroTripulantes;
    private final String codigoAcesso = "NASA2026";

    public DadosMissao(String coordenadas, double nivelCombustivel, String trajetoria, int numeroTripulantes) {
        this.coordenadas = coordenadas;
        setNivelCombustivel(nivelCombustivel);
        this.trajetoria = trajetoria;
        setNumeroTripulantes(numeroTripulantes);
    }

    public String getCoordenadas(String senha) {
        if (this.codigoAcesso.equals(senha)) {
            return this.coordenadas;
        }
        return "[ACESSO NEGADO: Senha Incorreta]";
    }

    public void setCoordenadas(String coordenadas, String senha) {
        if (this.codigoAcesso.equals(senha)) {
            this.coordenadas = coordenadas;
            System.out.println("Coordenadas atualizadas.");
        } else {
            System.out.println("Erro: Senha inválida para alteração.");
        }
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    public void setNivelCombustivel(double nivelCombustivel) {
        if (nivelCombustivel < 0 || nivelCombustivel > 100) {
            System.out.println("Erro: Nível de combustível deve ser entre 0% e 100%.");
            return;
        }
        this.nivelCombustivel = nivelCombustivel;
        
        if (this.nivelCombustivel < 20.0) {
            System.out.println("\n[ALERTA CRÍTICO] Nível de combustível abaixo de 20%! (" + this.nivelCombustivel + "%)");
        }
    }

    public String getTrajetoria() { return trajetoria; }
    public void setTrajetoria(String trajetoria) { this.trajetoria = trajetoria; }
    public int getNumeroTripulantes() { return numeroTripulantes; }

    public void setNumeroTripulantes(int numeroTripulantes) {
        if (numeroTripulantes < 0) {
            System.out.println("Erro: Quantidade de tripulantes não pode ser negativa.");
            return;
        }
        this.numeroTripulantes = numeroTripulantes;
    }
}