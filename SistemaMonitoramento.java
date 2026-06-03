import java.util.Scanner;

public class SistemaMonitoramento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        SensorTemperatura sensorTemp = new SensorTemperatura("ST-01", "Sensor Térmico do Casco");
        SensorPressao sensorPressao = new SensorPressao("SP-01", "Sensor Barométrico de Cabine");
        SensorRadiacao sensorRad = new SensorRadiacao("SR-01", "Sensor de Raios Cósmicos");

        sensorTemp.ligar();
        sensorPressao.ligar();
        sensorRad.ligar();

        PropulsaoQuimica motorQuimico = new PropulsaoQuimica();
        PropulsaoEletrica motorEletrico = new PropulsaoEletrica();

        DadosMissao missao = new DadosMissao("05° 23' N, 46° 12' W", 85.0, "Órbita de Marte", 6);
        boolean rodando = true;

        System.out.println("-----------------------------------------------------");
        System.out.println("  SISTEMA DE MONITORAMENTO ESPACIAL INICIALIZADO     ");
        System.out.println("-----------------------------------------------------");

        while (rodando) {
            System.out.println("\n--- MENU DE CONTROLE PRINCIPAL ---");
            System.out.println("1. Verificar Sensores (Telemetria)");
            System.out.println("2. Controlar Propulsão (Motores)");
            System.out.println("3. Gerenciar Dados da Missão");
            System.out.println("4. Simular Alertas Automáticos");
            System.out.println("5. Exibir Status Completo da Nave");
            System.out.println("6. Encerrar Sistema");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("\n--- LEITURA DOS SENSORES ---");
                    System.out.printf("%s: %.2f °C\n", sensorTemp.getNome(), sensorTemp.lerValor());
                    System.out.printf("%s: %.2f atm\n", sensorPressao.getNome(), sensorPressao.lerValor());
                    System.out.printf("%s: %.2f mSv/h\n", sensorRad.getNome(), sensorRad.lerValor());
                    break;

                case 2:
                    System.out.println("\n--- PAINÉL DE PROPULSÃO ---");
                    System.out.println("1. Ligar/Desligar Motor Químico (Status: " + (motorQuimico.isLigado() ? "LIGADO" : "DESLIGADO") + ")");
                    System.out.println("2. Ligar/Desligar Motor Elétrico (Status: " + (motorEletrico.isLigado() ? "LIGADO" : "DESLIGADO") + ")");
                    System.out.println("3. Acelerar Motor Químico");
                    System.out.println("4. Acelerar Motor Elétrico");
                    System.out.print("Opção: ");
                    int opProp = scanner.nextInt();
                    
                    if (opProp == 1) {
                        if (motorQuimico.isLigado()) motorQuimico.desligarMotor(); else motorQuimico.ligarMotor();
                    } else if (opProp == 2) {
                        if (motorEletrico.isLigado()) motorEletrico.desligarMotor(); else motorEletrico.ligarMotor();
                    } else if (opProp == 3) {
                        System.out.print("Digite a potência (0-100): ");
                        double pot = scanner.nextDouble();
                        motorQuimico.acelerar(pot);
                        System.out.printf("Empuxo: %.2f kN\n", motorQuimico.calcularEmpuxo());
                    } else if (opProp == 4) {
                        System.out.print("Digite a potência (0-100): ");
                        double pot = scanner.nextDouble();
                        motorEletrico.acelerar(pot);
                        System.out.printf("Empuxo: %.2f kN\n", motorEletrico.calcularEmpuxo());
                    }
                    break;

                case 3:
                    System.out.println("\n--- GERENCIAMENTO DE DADOS ---");
                    System.out.println("1. Visualizar Coordenadas (Requer Senha)");
                    System.out.println("2. Alterar Nível de Combustível");
                    System.out.print("Opção: ");
                    int opDados = scanner.nextInt();
                    scanner.nextLine();

                    if (opDados == 1) {
                        System.out.print("Digite o código de acesso: ");
                        String senha = scanner.nextLine();
                        System.out.println("Coordenadas: " + missao.getCoordenadas(senha));
                    } else if (opDados == 2) {
                        System.out.print("Definir nova % de combustível: ");
                        double comb = scanner.nextDouble();
                        missao.setNivelCombustivel(comb);
                    }
                    break;

                case 4:
                    System.out.println("\n--- TRIAGEM AUTOMÁTICA DE SISTEMAS (ALERTAS) ---");
                    double tempVal = sensorTemp.lerValor();
                    double radVal = sensorRad.lerValor();

                    if (tempVal > sensorTemp.getLimiteAlerta() + 10) {
                        System.out.printf("[CRÍTICO] Temperatura crítica no casco! Atual: %.2f°C\n", tempVal);
                    } else if (tempVal > sensorTemp.getLimiteAlerta()) {
                        System.out.printf("[ALERTA] Temperatura acima do limite seguro. Atual: %.2f°C\n", tempVal);
                    } else {
                        System.out.println("[OK] Temperatura está dentro do padrão seguro.");
                    }

                    if (radVal > sensorRad.getLimiteAlerta()) {
                        System.out.printf("[ATENÇÃO] Radiação Cósmica Elevada! Atual: %.2f mSv/h\n", radVal);
                    } else {
                        System.out.println("[OK] Níveis de radiação normais.");
                    }
                    break;

                case 5:
                    System.out.println("\n---------------------------------------------");
                    System.out.println("         RELATÓRIO DE STATUS COMPLETO        ");
                    System.out.println("---------------------------------------------");
                    System.out.println("Tripulação: " + missao.getNumeroTripulantes() + " astronautas.");
                    System.out.println("Trajetória: " + missao.getTrajetoria());
                    System.out.println("Combustível Restante: " + missao.getNivelCombustivel() + "%");
                    System.out.println("Motor Químico: " + (motorQuimico.isLigado() ? "LIGADO (" + motorQuimico.getPotenciaAtual() + "%)" : "DESLIGADO"));
                    System.out.println("Motor Elétrico: " + (motorEletrico.isLigado() ? "LIGADO (" + motorEletrico.getPotenciaAtual() + "%)" : "DESLIGADO"));
                    System.out.println("---------------------------------------------");
                    break;

                case 6:
                    rodando = false;
                    System.out.println("\nDesconectando dos sistemas da nave. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}