#Integrantes do projeto
Anny Elly Panjota Martin RM565055

Larissa Machado Silva RM564168

Raira De Teves Costa RM564850


#Sobre o Projeto 

Sistema desenvolvido em **Java** para simular o monitoramento e controle de uma nave espacial, incluindo sensores, telemetria, propulsão e gerenciamento de dados da missão. O projeto foi criado para a **Global Solution** 2026 com foco na aplicação dos conceitos de **Programação Orientada a Objetos**. 

 

##Conceitos de POO Aplicados 

**Classe Abstrata**: Uma classe que não pode ser instanciada (não pode criar objetos dela), serve como "molde" para outras classes para definir comportamentos comuns entre vários tipos de componentes espaciais. 

**ComponenteEspacial** e **SistemaPropulsao** definem características e comportamentos comuns para componentes e motores da nave. 

 

**Interface**: Um "contrato" que diz quais métodos uma classe DEVE ter, mas não implementa eles, para garantir que diferentes tipos de sensores tenham os mesmos métodos básicos. 

**Sensor** é implementada por diferentes sensores, permitindo leitura padronizada dos dados. 

 

**Encapsulamento**: Esconder os detalhes internos de uma classe e proteger seus dados, para impedir que dados importantes sejam alterados incorretamente. 

**DadosMissao** protege informações sensíveis com atributos privados, validações e controle de acesso. 

 

**Herança**: Uma classe pode herdar características de outra classe, para reaproveitar código e organizar melhor as classes. 

**PropulsaoQuimica** e **PropulsaoEletrica** herdam de SistemaPropulsao e implementam comportamentos específicos para aceleração. 

 

##Estrutura do Projeto 

`src/`
 
`├── ComponenteEspacial.java` 

`├── Sensor.java `

`├── SensorTemperatura.java` 

`├── SensorPressao.java`

`├── SensorRadiacao.java`

`├── DadosMissao.java `

`├── SistemaPropulsao.java`

`├── PropulsaoQuimica.java`

`├── PropulsaoEletrica.java`

`└── SistemaMonitoramento.java` 