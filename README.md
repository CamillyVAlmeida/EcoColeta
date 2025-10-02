# EcoColeta - Sistema de Gestão de Pontos de Coleta Seletiva

## Sobre o Projeto

O **EcoColeta** é um sistema distribuído em Java para gestão de pontos de coleta seletiva, desenvolvido como parte de um projeto integrador. O sistema permite que administradores gerenciem pontos de coleta e que cidadãos consultem informações sobre locais de descarte de resíduos.

##  Arquitetura do Sistema

O sistema utiliza uma arquitetura cliente-servidor com comunicação via sockets TCP:

- **Servidor**: `ServidorEcoColeta.java` - Gerencia os dados e processa requisições
- **Cliente**: `ClienteEcoColeta.java` - Interface de usuário para interação com o sistema
- **Modelo**: `PontoDeColeta.java` - Classe que representa um ponto de coleta

## 📁 Estrutura do Projeto

```
EcoColetaJava/
└── src/
    └── main/
        └── java/
            └── br/
                └── com/
                    └── ecocoleta/
                        ├── ServidorEcoColeta.java    # Servidor principal
                        ├── ClienteEcoColeta.java     # Cliente com interface
                        └── PontoDeColeta.java        # Modelo de dados
```

##  Como Executar

### Pré-requisitos
- Java 8 ou superior
- IDE Java (IntelliJ IDEA, Eclipse, VS Code) ou terminal

### Passos para Execução

1. **Compilar o projeto**:
   ```bash
   cd EcoColetaJava/src/main/java
   javac br/com/ecocoleta/*.java
   ```

2. **Iniciar o Servidor**:
   ```bash
   java br.com.ecocoleta.ServidorEcoColeta
   ```
   
   O servidor será iniciado na porta **12345** e exibirá:
   ```
   ✅ Servidor EcoColeta iniciado na porta 12345
   ```

3. **Executar o Cliente** (em outro terminal):
   ```bash
   java br.com.ecocoleta.ClienteEcoColeta
   ```

## Funcionalidades

### Menu Administrador
- **Listar pontos**: Visualiza todos os pontos de coleta cadastrados
- **Cadastrar ponto**: Adiciona novos pontos com nome, endereço, horário e tipos de resíduos
- **Atualizar ponto**: Modifica informações de pontos existentes
- **Remover ponto**: Remove pontos de coleta do sistema
- **Buscar por ID**: Localiza um ponto específico pelo identificador
- **Ver tipos de resíduos**: Lista todos os tipos de resíduos aceitos no sistema

### Menu Cidadão
- **Listar pontos**: Consulta todos os pontos disponíveis
- **Buscar por ID**: Encontra um ponto específico
- **Ver tipos de resíduos**: Consulta quais tipos de resíduos são aceitos

## Modelo de Dados

### PontoDeColeta
Cada ponto de coleta possui:
- **ID**: Identificador único (gerado automaticamente)
- **Nome**: Nome do ponto de coleta
- **Endereço**: Localização física
- **Horário de Funcionamento**: Período de atendimento
- **Tipos de Resíduos**: Conjunto de materiais aceitos (ex: Plástico, Vidro, Papel, Metal, etc.)

## Protocolo de Comunicação

O sistema utiliza comandos estruturados separados por ponto e vírgula (`;`):

### Comandos Disponíveis:
- `LISTAR` - Lista todos os pontos
- `CADASTRAR;Nome;Endereço;Horário;Tipo1,Tipo2` - Cadastra novo ponto
- `ATUALIZAR;ID;Nome;Endereço;Horário;Tipo1,Tipo2` - Atualiza ponto existente
- `REMOVER;ID` - Remove ponto
- `BUSCAR_ID;ID` - Busca ponto por ID
- `TIPOS_RESIDUOS` - Lista tipos de resíduos

### Resposta do Servidor:
- Dados solicitados ou mensagens de sucesso/erro
- Terminador `!END!` indica fim da resposta

## Tecnologias Utilizadas

- **Java**: Linguagem de programação principal
- **Sockets TCP**: Comunicação cliente-servidor
- **ConcurrentHashMap**: Armazenamento thread-safe dos dados
- **AtomicInteger**: Contador thread-safe para IDs
- **Streams API**: Processamento de coleções

## Exemplo de Uso

1. Inicie o servidor
2. Execute o cliente
3. Escolha "1" para acessar como Administrador
4. Selecione "2" para cadastrar um novo ponto:
   ```
   Digite o nome do ponto: EcoPonto Shopping
   Digite o endereço: Shopping Center, Loja 15
   Digite o horário de funcionamento: Seg-Dom 10:00-22:00
   Digite os tipos de resíduos: Plástico, Papel, Metal
   ```

## Dados Iniciais

O sistema já vem com 3 pontos de coleta pré-cadastrados:

1. **Ponto Verde Centro** - Rua Principal, 100
   - Horário: Seg-Sex 08:00-18:00
   - Resíduos: Plástico, Vidro

2. **Recicla Sul** - Avenida das Nações, 550
   - Horário: Seg-Sab 09:00-17:00
   - Resíduos: Papel, Metal, Orgânico

3. **Eco Ponto Norte** - Travessa dos Pinheiros, 30
   - Horário: 24 horas
   - Resíduos: Baterias, Eletrônicos

## 📋 Comandos de Compilação e Execução

### Compilação:
```bash
# Navegar para o diretório do código
cd EcoColetaJava/src/main/java

# Compilar todas as classes
javac br/com/ecocoleta/*.java
```

### Execução:
```bash
# Terminal 1 - Servidor
java br.com.ecocoleta.ServidorEcoColeta

# Terminal 2 - Cliente
java br.com.ecocoleta.ClienteEcoColeta
```

---
