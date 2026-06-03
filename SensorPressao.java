import java.util.Random;

public class SensorPressao extends ComponenteEspacial implements Sensor {
    private double limiteAlerta = 1.5; 

    public SensorPressao(String id, String nome) {
        super(id, nome);
    }

    @Override
    public void executarAutodiagnostico() {
        System.out.println("Calibrando barômetro de estado sólido do " + getNome() + "... OK!");
    }

    @Override
    public double lerValor() {
        return 0.5 + new Random().nextDouble() * 1.3;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado();
    }

    @Override
    public String retornarTipo() {
        return "Pressão (atm)";
    }

    public double getLimiteAlerta() { return limiteAlerta; }
}