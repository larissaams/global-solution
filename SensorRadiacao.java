import java.util.Random;

public class SensorRadiacao extends ComponenteEspacial implements Sensor {
    private double limiteAlerta = 500.0; 

    public SensorRadiacao(String id, String nome) {
        super(id, nome);
    }

    @Override
    public void executarAutodiagnostico() {
        System.out.println("Limpando câmara de ionização do " + getNome() + "... OK!");
    }

    @Override
    public double lerValor() {
        return 50 + new Random().nextDouble() * 600;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado();
    }

    @Override
    public String retornarTipo() {
        return "Radiação (mSv/h)";
    }

    public double getLimiteAlerta() { return limiteAlerta; }
}