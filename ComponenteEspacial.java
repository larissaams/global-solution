public abstract class ComponenteEspacial {
    private String id;
    private String nome;
    private boolean status; 
    protected double temperatura;

    public ComponenteEspacial(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.status = false;
        this.temperatura = 25.0; 
    }

    public void ligar() {
        this.status = true;
        System.out.println("[" + nome + "] Ligado com sucesso.");
    }

    public void desligar() {
        this.status = false;
        System.out.println("[" + nome + "] Desligado.");
    }

    public abstract void executarAutodiagnostico();

    public String getNome() { return nome; }
    public boolean isLigado() { return status; }
    public double getTemperatura() { return temperatura; }
}