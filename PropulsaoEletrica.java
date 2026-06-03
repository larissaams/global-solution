public class PropulsaoEletrica extends SistemaPropulsao {
    private double voltagemGrade; 

    public PropulsaoEletrica() {
        super("Elétrica (Propulsão por Íons)");
        this.voltagemGrade = 1500.0; 
    }

    @Override
    public void acelerar(double porcentagem) {
        super.acelerar(porcentagem);
        if (isLigado() && porcentagem > 0) {
            System.out.println("Campos magnéticos operando a " + voltagemGrade + "V. Feixe de íons estável.");
        }
    }

    @Override
    public double calcularEmpuxo() {
        return (getPotenciaAtual() / 100.0) * (voltagemGrade * 0.05);
    }
}
