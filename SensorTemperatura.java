import java.util.Random;

public class SensorTemperatura extends ComponenteEspacial implements Sensor {
    private double limiteAlerta = 80.0;

    public SensorTemperatura(String id, String nome) {
        super(id, nome);
    }

    @Override
    public void executarAutodiagnostico() {
        System.out.println("Verificando resistores térmicos do " + getNome() + "... OK!");
    }

    @Override
    public double lerValor() {
        this.temperatura = 15 + new Random().nextDouble() * 85; 
        return this.temperatura;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado() && this.temperatura < 100.0;
    }

    @Override
    public String retornarTipo() {
        return "Temperatura (°C)";
    }

    public double getLimiteAlerta() { return limiteAlerta; }
}