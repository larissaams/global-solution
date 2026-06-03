public abstract class SistemaPropulsao {
    private String tipo;
    protected boolean ligado;
    protected double potenciaAtual; 

    public SistemaPropulsao(String tipo) {
        this.tipo = tipo;
        this.ligado = false;
        this.potenciaAtual = 0.0;
    }

    public void ligarMotor() {
        this.ligado = true;
        System.out.println("Motor do tipo [" + tipo + "] inicializado.");
    }

    public void desligarMotor() {
        this.ligado = false;
        this.potenciaAtual = 0.0;
        System.out.println("Motor do tipo [" + tipo + "] desligado.");
    }

    public void acelerar(double porcentagem) {
        if (!ligado) {
            System.out.println("Erro: Não é possível acelerar com o motor desligado.");
            return;
        }
        if (porcentagem < 0 || porcentagem > 100) {
            System.out.println("Erro: Potência inválida! Escolha entre 0 e 100.");
            return;
        }
        this.potenciaAtual = porcentagem;
    }

    public abstract double calcularEmpuxo();

    public String getTipo() { return tipo; }
    public boolean isLigado() { return ligado; }
    public double getPotenciaAtual() { return potenciaAtual; }
}