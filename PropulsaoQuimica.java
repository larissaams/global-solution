public class PropulsaoQuimica extends SistemaPropulsao {
    private double massaCombustivelSegundo; 

    public PropulsaoQuimica() {
        super("Química (Combustão Hidrogênio/Oxigênio)");
        this.massaCombustivelSegundo = 450.0; 
    }

    @Override
    public void acelerar(double porcentagem) {
        super.acelerar(porcentagem);
        if (isLigado() && porcentagem > 0) {
            System.out.println("Injetando propelente químico. Ignição em " + porcentagem + "% de empuxo.");
        }
    }

    @Override
    public double calcularEmpuxo() {
        return (getPotenciaAtual() / 100.0) * massaCombustivelSegundo * 9.8 * 3;
    }
}