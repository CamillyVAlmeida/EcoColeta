# Documento de Registro de Requisitos - Sistema EcoColeta

## Informações do Projeto
- **Nome do Sistema**: EcoColeta - Sistema de Gestão de Pontos de Coleta Seletiva
- **Versão**: 1.0
- **Data**: Dezembro 2024
- **Desenvolvedor**: Equipe de Desenvolvimento de Software

## Stakeholders

### Stakeholders Primários
- **Maria Silva** - Secretária do Meio Ambiente da Prefeitura Municipal
- **João Santos** - Coordenador de Sustentabilidade da Empresa Verde Ltda
- **Ana Costa** - Presidente da Associação de Moradores do Bairro Ecológico

### Stakeholders Secundários
- **Pedro Oliveira** - Cidadão preocupado com o meio ambiente
- **Carlos Mendes** - Empresário do setor de reciclagem
- **Lucia Fernandes** - Diretora de TI da Prefeitura Municipal

---

## REQUISITOS FUNCIONAIS

### RF001 - Gestão de Pontos de Coleta
**Descrição**: O sistema deve permitir que administradores cadastrem, visualizem, atualizem e removam pontos de coleta seletiva.

**Justificativa**: Maria Silva (Secretária do Meio Ambiente) precisa gerenciar eficientemente os pontos de coleta da cidade, garantindo que as informações estejam sempre atualizadas para os cidadãos.

**Critérios de Aceitação**:
- Administrador pode cadastrar novos pontos com nome, endereço, horário e tipos de resíduos
- Administrador pode listar todos os pontos cadastrados
- Administrador pode atualizar informações de pontos existentes
- Administrador pode remover pontos de coleta do sistema
- Sistema deve gerar ID único automaticamente para cada ponto

### RF002 - Consulta de Pontos por Cidadãos
**Descrição**: O sistema deve permitir que cidadãos consultem informações sobre pontos de coleta disponíveis.

**Justificativa**: Pedro Oliveira (Cidadão) precisa encontrar facilmente onde descartar seus resíduos recicláveis de forma adequada, contribuindo para a sustentabilidade local.

**Critérios de Aceitação**:
- Cidadão pode visualizar lista completa de pontos de coleta
- Cidadão pode buscar ponto específico por ID
- Sistema deve exibir informações completas: nome, endereço, horário e tipos de resíduos aceitos
- Interface deve ser intuitiva e de fácil navegação

### RF003 - Gerenciamento de Tipos de Resíduos
**Descrição**: O sistema deve permitir a definição e consulta dos tipos de resíduos aceitos em cada ponto de coleta.

**Justificativa**: Carlos Mendes (Empresário de Reciclagem) precisa saber quais materiais são coletados em cada local para otimizar suas rotas de coleta e processamento.

**Critérios de Aceitação**:
- Sistema deve permitir cadastro de múltiplos tipos de resíduos por ponto
- Tipos de resíduos devem incluir: Plástico, Vidro, Papel, Metal, Orgânico, Baterias, Eletrônicos
- Cidadãos podem consultar quais tipos são aceitos no sistema
- Administradores podem atualizar tipos de resíduos de pontos existentes

### RF004 - Sistema de Autenticação por Perfil
**Descrição**: O sistema deve diferenciar entre acesso de administradores e cidadãos, oferecendo funcionalidades específicas para cada perfil.

**Justificativa**: Lucia Fernandes (Diretora de TI) precisa garantir que apenas usuários autorizados tenham acesso às funcionalidades administrativas, mantendo a integridade dos dados.

**Critérios de Aceitação**:
- Sistema deve apresentar menu diferenciado para administradores e cidadãos
- Administradores têm acesso completo às funcionalidades de CRUD
- Cidadãos têm acesso apenas às funcionalidades de consulta
- Interface deve ser clara sobre o perfil ativo

### RF005 - Comunicação Cliente-Servidor
**Descrição**: O sistema deve implementar comunicação TCP entre cliente e servidor para troca de dados em tempo real.

**Justificativa**: João Santos (Coordenador de Sustentabilidade) precisa de um sistema confiável que permita acesso simultâneo de múltiplos usuários para consultar informações atualizadas.

**Critérios de Aceitação**:
- Servidor deve aceitar múltiplas conexões simultâneas
- Comunicação deve usar protocolo TCP na porta 12345
- Comandos devem seguir formato estruturado com separador ";"
- Sistema deve responder com dados solicitados ou mensagens de erro apropriadas

---

## REQUISITOS NÃO-FUNCIONAIS

### RNF001 - Performance e Escalabilidade
**Descrição**: O sistema deve suportar pelo menos 50 conexões simultâneas sem degradação significativa de performance.

**Justificativa**: Ana Costa (Presidente da Associação de Moradores) espera que o sistema atenda eficientemente todos os moradores do bairro durante horários de pico de uso.

**Critérios de Aceitação**:
- Tempo de resposta máximo de 2 segundos para consultas
- Suporte a pelo menos 50 clientes conectados simultaneamente
- Uso de estruturas thread-safe (ConcurrentHashMap, AtomicInteger)
- Processamento assíncrono de requisições

### RNF002 - Confiabilidade e Disponibilidade
**Descrição**: O sistema deve manter 99% de disponibilidade durante horário comercial e recuperar-se automaticamente de falhas de conexão.

**Justificativa**: Maria Silva (Secretária do Meio Ambiente) precisa garantir que os cidadãos sempre tenham acesso às informações dos pontos de coleta, especialmente em horários de maior demanda.

**Critérios de Aceitação**:
- Sistema deve funcionar ininterruptamente por pelo menos 8 horas
- Recuperação automática de falhas de conexão de rede
- Tratamento adequado de exceções com mensagens informativas
- Log de atividades para monitoramento

### RNF003 - Usabilidade e Interface
**Descrição**: A interface deve ser intuitiva, com navegação por menus numerados e mensagens claras em português.

**Justificativa**: Pedro Oliveira (Cidadão) representa usuários com diferentes níveis de familiaridade com tecnologia, necessitando de uma interface simples e acessível.

**Critérios de Aceitação**:
- Interface em linha de comando com menus numerados
- Mensagens e instruções em português brasileiro
- Feedback claro sobre ações realizadas (sucesso/erro)
- Tempo de aprendizado máximo de 5 minutos para usuários iniciantes

### RNF004 - Segurança e Integridade
**Descrição**: O sistema deve proteger a integridade dos dados e prevenir operações não autorizadas.

**Justificativa**: Lucia Fernandes (Diretora de TI) precisa garantir que apenas administradores autorizados possam modificar dados críticos do sistema.

**Critérios de Aceitação**:
- Separação clara entre perfis de usuário (Administrador/Cidadão)
- Validação de dados de entrada para prevenir inconsistências
- Verificação de existência de IDs antes de operações de atualização/remoção
- Proteção contra comandos malformados

### RNF005 - Compatibilidade e Portabilidade
**Descrição**: O sistema deve ser compatível com Java 8+ e executar em diferentes sistemas operacionais.

**Justificativa**: João Santos (Coordenador de Sustentabilidade) trabalha em ambiente corporativo que utiliza diferentes plataformas e precisa de compatibilidade ampla.

**Critérios de Aceitação**:
- Compatibilidade com Java 8, 11, 17 e versões superiores
- Execução em Windows, Linux e macOS
- Uso apenas de bibliotecas padrão do Java (sem dependências externas)
- Instruções claras de instalação e execução para diferentes plataformas

---

## Matriz de Rastreabilidade

| Requisito | Stakeholder | Prioridade | Status |
|-----------|-------------|------------|---------|
| RF001 | Maria Silva | Alta | Implementado |
| RF002 | Pedro Oliveira | Alta | Implementado |
| RF003 | Carlos Mendes | Média | Implementado |
| RF004 | Lucia Fernandes | Alta | Implementado |
| RF005 | João Santos | Alta | Implementado |
| RNF001 | Ana Costa | Média | Implementado |
| RNF002 | Maria Silva | Alta | Implementado |
| RNF003 | Pedro Oliveira | Alta | Implementado |
| RNF004 | Lucia Fernandes | Alta | Implementado |
| RNF005 | João Santos | Média | Implementado |

---

## Observações

- Todos os requisitos foram validados com os stakeholders durante reuniões de análise
- O sistema atual atende a todos os requisitos funcionais e não-funcionais especificados
- Possíveis melhorias futuras incluem persistência em banco de dados e interface gráfica
- Documento aprovado em: Dezembro 2024

---

**Documento elaborado pela equipe de desenvolvimento em colaboração com os stakeholders do projeto EcoColeta.**
