<div align="center">

# CampusHub

### Conectando estudantes, informações, oportunidades e experiências em um único ambiente universitário.

**Protótipo acadêmico de um ecossistema digital universitário desenvolvido em Java e JavaFX.**

</div>

---

## Sumário

- [1. Sobre o projeto](#1-sobre-o-projeto)
- [2. Problema, motivação e justificativa](#2-problema-motivação-e-justificativa)
- [3. Objetivos e público-alvo](#3-objetivos-e-público-alvo)
- [4. Como o CampusHub funciona](#4-como-o-campushub-funciona)
- [5. Módulos e estado atual de implementação](#5-módulos-e-estado-atual-de-implementação)
- [6. Tecnologias, bibliotecas e ferramentas](#6-tecnologias-bibliotecas-e-ferramentas)
- [7. Arquitetura e organização do código](#7-arquitetura-e-organização-do-código)
- [8. Banco de dados e persistência](#8-banco-de-dados-e-persistência)
- [9. Interface desktop com experiência mobile](#9-interface-desktop-com-experiência-mobile)
- [10. Como executar o projeto](#10-como-executar-o-projeto)
- [11. Equipe e divisão de responsabilidades](#11-equipe-e-divisão-de-responsabilidades)
- [12. Organização do repositório](#12-organização-do-repositório)
- [13. Testes e situação da validação](#13-testes-e-situação-da-validação)
- [14. Limitações conhecidas e próximos passos](#14-limitações-conhecidas-e-próximos-passos)
- [15. Possível evolução para um aplicativo mobile](#15-possível-evolução-para-um-aplicativo-mobile)
- [16. Referências e documentação](#16-referências-e-documentação)

---

## 1. Sobre o projeto

O **CampusHub** é um projeto acadêmico que propõe um ecossistema digital para reunir, em um único ambiente, diferentes ferramentas, informações e espaços de interação relacionados à vida universitária.

A proposta é facilitar o acesso dos estudantes a recursos acadêmicos e sociais que normalmente ficam distribuídos entre diferentes plataformas, sites, aplicativos e canais de comunicação. Em vez de funcionar apenas como uma agenda ou uma rede social, o CampusHub procura integrar áreas distintas da experiência universitária, como eventos, grupos, publicações, monitorias, materiais de estudo, agenda, atlética e informações sobre o campus.

O repositório contém um **protótipo funcional para desktop, desenvolvido em Java com JavaFX**, cuja interface foi concebida para reproduzir a proporção e alguns padrões de navegação de um aplicativo para smartphones. Portanto, trata-se de uma simulação de experiência mobile executada em ambiente desktop, e não de um aplicativo Android ou iOS nativo.

O projeto é desenvolvido pelo **Grupo 7**, no contexto da disciplina de Programação Orientada a Objetos.

> **Estado do projeto:** protótipo acadêmico em desenvolvimento. Algumas funcionalidades possuem persistência em SQLite; outras estão implementadas com dados mantidos em memória ou em caráter demonstrativo. A presença de uma tela ou de um controller não significa, por si só, que todo o fluxo do módulo esteja concluído.

## 2. Problema, motivação e justificativa

A rotina universitária envolve diferentes tipos de informação e atividade: avisos, eventos, grupos de estudo, oportunidades de monitoria, materiais, compromissos, atividades esportivas e informações sobre os espaços do campus. Frequentemente, esses elementos são divulgados em canais distintos, o que pode dificultar sua descoberta e o acompanhamento pelos estudantes.

O CampusHub nasce da ideia de reduzir essa fragmentação por meio de um ponto central de acesso. A motivação é oferecer uma experiência na qual o estudante possa encontrar informações e oportunidades da comunidade universitária sem precisar tratar cada necessidade como parte de um serviço isolado.

Do ponto de vista acadêmico, o projeto também permite aplicar conceitos de orientação a objetos, construção de interfaces gráficas, organização arquitetural, persistência relacional, controle de versão, modelagem e trabalho colaborativo.

A proposta é relevante porque combina um problema próximo da realidade dos estudantes com a oportunidade de desenvolver um sistema composto por diferentes módulos que compartilham dados e responsabilidades.

## 3. Objetivos e público-alvo

### Objetivo geral

Planejar e desenvolver um protótipo de plataforma universitária integrada, aplicando conceitos de programação orientada a objetos, interfaces gráficas, persistência de dados, arquitetura de software, modelagem e desenvolvimento colaborativo.

### Objetivos específicos

- Centralizar informações e recursos relacionados à experiência universitária.
- Permitir o cadastro e a autenticação de estudantes.
- Oferecer um perfil com informações do usuário.
- Facilitar a divulgação e a participação em eventos.
- Permitir a criação e a participação em grupos estudantis.
- Disponibilizar um espaço para publicações e compartilhamento de informações.
- Estruturar áreas de monitorias e materiais de estudo.
- Representar compromissos e atividades em uma agenda acadêmica.
- Reunir informações sobre atlética, modalidades, equipes e campeonatos.
- Apresentar uma representação visual do campus e de pontos de interesse.
- Aplicar operações CRUD às entidades pertinentes.
- Organizar o código com separação de responsabilidades inspirada em MVC e acesso a dados por DAOs.
- Construir uma base conceitual e técnica que possa orientar uma futura versão mobile.

### Público-alvo

O público principal são estudantes universitários que precisam acompanhar informações, atividades, oportunidades e comunidades relacionadas à universidade.

Em uma possível expansão, a plataforma também poderá atender centros acadêmicos, atléticas, organizadores de eventos, monitores, grupos de estudo e outros integrantes da comunidade universitária.

## 4. Como o CampusHub funciona

O fluxo geral previsto começa com o cadastro e a autenticação do estudante. Após entrar no sistema, o usuário acessa uma tela principal que funciona como ponto de entrada para os módulos disponíveis.

A partir dessa tela, pode navegar pelas áreas do CampusHub, consultar informações e executar ações de acordo com o estágio de implementação de cada módulo.

Um fluxo de utilização representativo é:

1. O estudante cria uma conta ou entra com suas credenciais.
2. Consulta e, quando disponível, atualiza as informações do perfil.
3. Explora eventos e pode participar ou cancelar sua participação.
4. Encontra grupos e pode ingressar ou sair deles.
5. Consulta o mural e pode criar, editar ou excluir publicações.
6. Acessa as áreas acadêmicas e os módulos complementares.
7. Consulta informações sobre atividades, atlética e campus conforme os recursos disponíveis no protótipo.

### Integração entre módulos

A proposta do CampusHub é que as áreas não funcionem como telas completamente isoladas. Alguns exemplos de relações previstas são:

- O perfil identifica o estudante que publica no mural, organiza um evento ou cria um grupo.
- Um evento pode ter um organizador e vários participantes.
- Um grupo pode ter um criador e vários membros.
- A agenda pode reunir compromissos pessoais e atividades acadêmicas.
- O mapa pode relacionar pontos de interesse a um campus.
- A tela principal pode apresentar informações resumidas provenientes de diferentes áreas.

Nem todas essas integrações estão concluídas. A situação efetiva de cada módulo é apresentada na próxima seção.

## 5. Módulos e estado atual de implementação

A tabela diferencia os recursos que possuem operações conectadas ao banco SQLite daqueles que trabalham com coleções em memória ou possuem caráter demonstrativo.

| Módulo | Funcionalidade proposta | Situação observada no código |
|---|---|---|
| **Cadastro e login** | Criar conta e autenticar estudantes | Implementado com persistência SQLite; há geração e verificação de hash e salt de senha. |
| **Perfil** | Consultar e atualizar informações do estudante | Há operações de consulta e atualização persistidas. A foto é referenciada por caminho de arquivo. |
| **Mural acadêmico** | Criar, consultar, editar e excluir publicações | CRUD conectado ao SQLite por `PublicacaoDAO`. |
| **Eventos** | Criar, consultar, editar, excluir e participar de eventos | CRUD e operações de participação conectados ao SQLite por `EventoDAO`. |
| **Grupos** | Criar comunidades e gerenciar membros | CRUD e operações de entrada e saída conectados ao SQLite por `GrupoDAO`. |
| **Monitorias** | Divulgar e consultar oportunidades de monitoria | Controller e modelo presentes; operações mantidas em memória, sem DAO persistente identificado. |
| **Materiais de estudo** | Compartilhar materiais por disciplina e tipo | Controller e modelo presentes; operações mantidas em memória, sem DAO persistente identificado. |
| **Agenda acadêmica** | Organizar compromissos e sugestões acadêmicas | Controller e modelo presentes; dados mantidos em memória, sem persistência SQLite identificada. |
| **Atividades acadêmicas** | Cadastrar e gerenciar atividades acadêmicas | Controller e modelo presentes; operações em memória. |
| **Atlética** | Apresentar informações da atlética | Estruturas de modelo e controller presentes; operações em memória. |
| **Modalidades** | Consultar e filtrar modalidades esportivas | Controller e modelo presentes; operações em memória. |
| **Equipes** | Consultar e filtrar equipes | Controller e modelo presentes; operações em memória. |
| **Campeonatos** | Consultar e filtrar campeonatos | Controller e modelo presentes; operações em memória. |
| **Notícias da atlética** | Consultar e filtrar notícias | Controller e modelo presentes; operações em memória. |
| **Mapa universitário** | Representar campi e pontos de interesse | Há telas, modelos e controllers para campus e pontos de interesse; não foi identificada persistência SQLite para esse módulo. |
| **Missões** | Representar missões e progresso de exploração do campus | Há modelo e controller com operações de conclusão e pontuação; dados mantidos em memória. |
| **Mensagens** | Comunicação entre estudantes | Não há sistema de mensagens entre usuários implementado. |
| **Notificações** | Alertas sobre atividades e interações | Não há sistema de notificações integrado implementado. |

### 5.1. Cadastro, autenticação e perfil

O cadastro utiliza informações como nome, e-mail, senha, universidade e curso. As operações de persistência e autenticação são realizadas por `UsuarioDAO`.

A classe `SegurancaSenha` implementa geração de salt aleatório e derivação de hash com `PBKDF2WithHmacSHA256`. Assim, o sistema não precisa armazenar a senha original em texto puro.

O perfil permite consultar e atualizar informações cadastrais e interesses. A imagem de perfil é referenciada por um caminho de arquivo, o que significa que a disponibilidade da imagem depende também do arquivo existir no ambiente de execução.

### 5.2. Mural acadêmico

O mural permite cadastrar, listar, consultar, editar e excluir publicações. As operações persistentes são concentradas em `PublicacaoDAO` e acionadas pelo respectivo controller.

Cada publicação possui identificador, dados de autoria, título, conteúdo e datas de criação e atualização.

### 5.3. Eventos

O módulo permite cadastrar e consultar eventos, atualizar suas informações, removê-los e gerenciar a participação dos estudantes. A relação entre eventos e participantes é armazenada em uma tabela associativa própria.

### 5.4. Grupos

Os grupos representam comunidades organizadas por interesses, cursos, projetos ou afinidades. É possível cadastrar, consultar, editar e excluir grupos, além de registrar a entrada e a saída de membros.

### 5.5. Recursos acadêmicos e complementares

Monitorias, materiais de estudo, agenda, atividades acadêmicas, atlética e seus submódulos, campus e missões possuem modelos e controladores próprios. Na versão analisada, essas estruturas trabalham com dados em memória, sem DAOs conectados ao banco SQLite.

Isso permite demonstrar parte dos fluxos e das regras de interação, mas os dados dessas áreas não devem ser considerados persistentes entre execuções.

## 6. Tecnologias, bibliotecas e ferramentas

### Linguagem e plataforma

| Tecnologia | Utilização |
|---|---|
| **Java 21** | Linguagem principal, implementação das entidades, controladores e regras do protótipo. |
| **JavaFX 23.0.2** | Construção da interface gráfica desktop. |
| **FXML** | Declaração da estrutura visual das telas. |
| **CSS do JavaFX** | Estilização dos componentes visuais por meio dos recursos de estilo da plataforma. |

### Banco de dados e bibliotecas

| Biblioteca / tecnologia | Versão ou identificação | Utilização |
|---|---|---|
| **SQLite** | Banco local | Persistência relacional dos dados implementados. |
| **JDBC** | API Java | Comunicação entre o código Java e o banco de dados. |
| **Xerial SQLite JDBC** | `3.46.0.0` | Driver JDBC utilizado para conectar a aplicação ao SQLite. |
| **SLF4J API** | `1.7.36` | Dependência de logging utilizada pelo driver SQLite. |
| **Java Cryptography Architecture** | API padrão do Java | Recursos criptográficos utilizados na derivação e verificação de hashes de senha. |

Os arquivos JAR do driver SQLite e do SLF4J estão presentes em `src/+libs/`:

- `sqlite-jdbc-3.46.0.0.jar`
- `slf4j-api-1.7.36.jar`

### IDEs e ferramentas de desenvolvimento

| Ferramenta | Finalidade |
|---|---|
| **BlueJ** | Ambiente de desenvolvimento utilizado no contexto acadêmico. |
| **Scene Builder** | Ferramenta visual de apoio à edição de interfaces FXML. |
| **Visual Studio Code** | Pode ser utilizado como editor de código, desde que configurado com JDK e JavaFX. |
| **Git** | Controle de versão e acompanhamento das alterações. |
| **GitHub** | Hospedagem do repositório e colaboração entre os integrantes. |

A configuração do projeto não utiliza Maven ou Gradle no estado atual do repositório. Por isso, as bibliotecas e o JavaFX precisam ser configurados no ambiente de desenvolvimento.

## 7. Arquitetura e organização do código

O projeto utiliza uma organização **inspirada no padrão MVC (Model-View-Controller)**, complementada por classes DAO para as operações de acesso ao banco.

A separação busca organizar as responsabilidades:

- **Model:** representa entidades e dados manipulados pelo sistema.
- **View:** contém as interfaces gráficas declaradas em FXML.
- **Controller:** recebe interações da interface, coordena operações e atualiza a apresentação.
- **DAO (Data Access Object):** concentra consultas e operações de persistência em classes específicas.

A arquitetura está em evolução. Nem todas as responsabilidades estão completamente isoladas e alguns controllers coordenam diretamente operações e regras de seus módulos.

### 7.1. Model

Contém classes que representam entidades do domínio, por exemplo:

- `Usuario`
- `Publicacao`
- `Evento`
- `Grupo`
- `Monitoria`
- `MaterialEstudo`
- `CompromissoAcademico`
- `AtividadeAcademica`
- `Atletica`
- `Modalidade`
- `Equipe`
- `Campeonato`
- `Campus`
- `PontoInteresse`
- `Missao`

Também estão no pacote `Model` classes de conexão, inicialização do banco, segurança de senhas e DAOs.

### 7.2. View

Contém os arquivos FXML que definem as telas da aplicação, como:

- `TelaLogin.fxml`
- `TelaCadastro.fxml`
- `TelaPrincipal.fxml`
- `TelaPerfil.fxml`
- `TelaMural.fxml`
- `TelaEventos.fxml`
- `TelaGrupos.fxml`
- `TelaAgenda.fxml`
- `TelaMonitorias.fxml`
- `TelaMateriais.fxml`
- `TelaAtletica.fxml`
- `TelaMapa.fxml`

A classe `TelaPrincipalFX.java` inicializa a aplicação JavaFX e carrega a tela de login.

### 7.3. Controller

Contém controllers de telas e de funcionalidades. Alguns exemplos:

- `TelaLoginController`
- `TelaCadastroController`
- `TelaPrincipalController`
- `TelaPerfilController`
- `TelaEventosController`
- `TelaGruposController`
- `TelaMuralController`
- `UsuarioController`
- `EventoController`
- `GrupoController`
- `PublicacaoController`
- `AgendaAcademicaController`
- `MonitoriaController`
- `MaterialEstudoController`
- `CampusController`
- `MissaoController`

Os controllers de tela coordenam a interação com os elementos FXML. Os controllers de domínio concentram operações de cada funcionalidade.

### 7.4. DAO

Os DAOs conectados ao SQLite são:

- `UsuarioDAO`
- `PublicacaoDAO`
- `EventoDAO`
- `GrupoDAO`

Eles utilizam JDBC e comandos SQL parametrizados por `PreparedStatement`. A separação evita concentrar todas as consultas SQL diretamente nas telas.

### 7.5. Fluxo simplificado

```text
Estudante
   |
   v
View (JavaFX / FXML)
   |
   v
Controller
   |
   +------> Model (entidades e dados)
   |
   v
DAO
   |
   v
JDBC
   |
   v
SQLite
```

O fluxo de persistência aplica-se aos módulos que possuem DAO. Os módulos em memória não percorrem a etapa de acesso ao SQLite.

## 8. Banco de dados e persistência

O CampusHub utiliza **SQLite** como banco de dados relacional local. A classe `ConexaoBanco` centraliza a criação de conexões JDBC, enquanto `BancoDados` inicializa as tabelas necessárias com comandos `CREATE TABLE IF NOT EXISTS`.

### 8.1. Tabelas criadas

| Tabela | Finalidade |
|---|---|
| `usuario` | Dados cadastrais, hash e salt da senha e caminho da foto de perfil. |
| `usuario_interesse` | Interesses associados aos usuários. |
| `publicacao` | Publicações do mural acadêmico. |
| `evento` | Dados dos eventos. |
| `evento_participante` | Relação entre eventos e usuários participantes. |
| `grupo` | Dados dos grupos. |
| `grupo_membro` | Relação entre grupos e usuários membros. |

### 8.2. Relacionamentos

As tabelas associativas `evento_participante` e `grupo_membro` representam relações muitos-para-muitos entre usuários e eventos ou grupos. Suas chaves primárias compostas evitam registrar duas vezes a mesma associação.

As chaves estrangeiras definem regras de integridade e ações de exclusão, como `ON DELETE CASCADE` para associações de participantes e membros e `ON DELETE SET NULL` para referências a organizadores e criadores.

A tabela `publicacao` armazena `autor_email` e `autor_nome`, mas o esquema atual não declara uma chave estrangeira de `autor_email` para `usuario`.

### 8.3. Operações CRUD

CRUD é a sigla para as quatro operações fundamentais de manipulação de dados:

| Operação | Significado | SQL comum | Exemplo no CampusHub |
|---|---|---|---|
| **Create** | Criar registro | `INSERT` | Cadastrar usuário, publicação, evento ou grupo. |
| **Read** | Consultar registros | `SELECT` | Listar publicações, buscar eventos ou consultar grupos. |
| **Update** | Atualizar registro | `UPDATE` | Editar perfil, publicação, evento ou grupo. |
| **Delete** | Excluir registro | `DELETE` | Remover publicação, evento ou grupo. |

As operações persistentes são implementadas principalmente em `UsuarioDAO`, `PublicacaoDAO`, `EventoDAO` e `GrupoDAO`. Eventos e grupos também possuem operações específicas de participação, que manipulam suas respectivas tabelas associativas.

Outros controllers possuem operações de cadastro, consulta, edição e exclusão sobre coleções em memória. Nesses casos, a operação não representa persistência no banco.

### 8.4. Localização do banco

A conexão utiliza a URL:

```text
jdbc:sqlite:campushub.db
```

Como o caminho é relativo, o arquivo do banco é criado no diretório de trabalho definido na execução. O local pode variar conforme a configuração da IDE.

## 9. Interface desktop com experiência mobile

A versão atual é uma aplicação desktop JavaFX, mas a interface foi concebida para reproduzir a proporção e alguns padrões de navegação de um smartphone.

A janela principal utiliza dimensões de referência de **390 × 844 pixels** e é configurada como não redimensionável. As telas FXML seguem uma composição visual voltada a essa proporção.

Entre os padrões utilizados estão:

- Navegação inferior entre módulos.
- Cartões organizados verticalmente.
- Botões de acesso rápido.
- Telas específicas para cada área.
- Componentes interativos.
- Carrosséis e áreas de destaque.
- Organização visual inspirada na navegação por toque.

Essa escolha permite demonstrar a experiência pretendida e validar a navegação em um ambiente desktop acessível para o desenvolvimento acadêmico.

**Importante:** a proporção visual de um celular não torna o programa um aplicativo mobile. A execução atual depende do ambiente desktop e da plataforma JavaFX configurada.

## 10. Como executar o projeto

### 10.1. Requisitos

- JDK 21 instalado.
- JavaFX 23.0.2 configurado.
- IDE compatível com Java e JavaFX, como BlueJ ou Visual Studio Code devidamente configurado.
- Scene Builder, caso seja necessário editar visualmente os arquivos FXML.
- Bibliotecas JAR disponíveis em `src/+libs/`.

### 10.2. Preparação

1. Clone o repositório ou baixe o ZIP da branch principal.
2. Extraia os arquivos para uma pasta local.
3. Configure o JDK 21 na IDE.
4. Configure o JavaFX 23.0.2, incluindo os módulos `javafx.controls` e `javafx.fxml`.
5. Adicione ao classpath as bibliotecas `sqlite-jdbc-3.46.0.0.jar` e `slf4j-api-1.7.36.jar`.
6. Configure `src` como raiz dos fontes e dos recursos, para que os arquivos FXML e as imagens sejam encontrados pelos caminhos utilizados no código.
7. Compile os arquivos Java.

### 10.3. Classe de inicialização

A classe de entrada é:

```text
View.TelaPrincipalFX
```

Ela estende `javafx.application.Application`, inicializa o banco por meio de `BancoDados.inicializar()` e carrega `TelaLogin.fxml`.

Ao executar, o sistema cria ou utiliza o arquivo `campushub.db` no diretório de trabalho configurado.

### 10.4. Observação sobre a configuração

O ZIP atual não contém `pom.xml`, `build.gradle` ou `package.bluej`. Portanto, não há um script de build automatizado nem uma configuração de projeto pronta e universal. A configuração do JDK, do JavaFX, do classpath e dos recursos deve ser realizada na IDE utilizada.

A configuração exata do JavaFX pode variar conforme o sistema operacional e a instalação. Em ambientes que exigem configuração manual de módulos, o JavaFX deve estar no module path e os módulos necessários devem ser habilitados.

## 11. Equipe e divisão de responsabilidades

O projeto é desenvolvido por uma equipe de quatro integrantes, com responsabilidades organizadas por área. A divisão abaixo registra os papéis definidos para o trabalho; ela não significa que cada atividade tenha sido executada exclusivamente por uma única pessoa, pois a integração exige colaboração.

| Integrante | Função | Responsabilidades principais |
|---|---|---|
| **Samuel Melo Moreira** | Líder do projeto | Coordenar a equipe, organizar as atividades, acompanhar o desenvolvimento, acompanhar prazos, apoiar a integração das entregas e realizar ajustes e padronizações no código. |
| **Henrique Leandro Viana** | Desenvolvedor Back-end | Desenvolver Models e Controllers, implementar funcionalidades e trabalhar com a lógica e os dados do sistema. |
| **Gustavo Hilbert Polizel** | Desenvolvedor Front-end | Desenvolver as Views, organizar elementos visuais, estruturar interfaces e trabalhar na experiência de utilização. |
| **Pedro Henrique Meireles** | QA / Arquiteto de Software | Apoiar a organização da arquitetura, elaborar diagramas, planejar testes e verificar o funcionamento e a integração das funcionalidades. |

### Colaboração e integração

Embora existam responsabilidades principais, o desenvolvimento depende da comunicação entre as áreas. A interface precisa estar alinhada aos controllers; os controllers precisam utilizar os modelos e operações disponíveis; e as funcionalidades persistentes dependem da estrutura do banco.

O líder acompanha essa integração e a organização geral do trabalho. O desenvolvimento é apoiado pelo Git e pelo GitHub, que permitem registrar alterações, acompanhar o histórico e compartilhar o código.

**Repositório oficial:** [github.com/POO-EC-2026-2/grupo7](https://github.com/POO-EC-2026-2/grupo7)

## 12. Organização do repositório

A estrutura principal observada no ZIP é:

```text
grupo7-main/
|
|-- README.md
|-- .gitignore
|
|-- docs/
|   |-- casos-de-uso.md
|   |-- Diagramas/
|   |   |-- caso1/
|   |   |-- caso2/
|   |   |-- caso3/
|   |   |-- caso4/
|   |   |-- caso5/
|   |   |-- caso6/
|   |   |-- caso7/
|   |   `-- caso8/
|   `-- testes/
|       `-- relatorio1.md
|
`-- src/
    |-- +libs/
    |   |-- slf4j-api-1.7.36.jar
    |   `-- sqlite-jdbc-3.46.0.0.jar
    |
    |-- Controller/
    |   `-- Controllers de telas e funcionalidades
    |
    |-- Model/
    |   `-- Entidades, DAOs, conexão, banco e segurança
    |
    |-- View/
    |   `-- Arquivos FXML e TelaPrincipalFX.java
    |
    `-- imagens/
        |-- CampusHub_Logo.png
        |-- CampusHub_Logo+Nome.png
        `-- Mapa_Campus_Samambaia.png
```

A pasta `docs/Diagramas/` contém arquivos `.uml` e imagens `.png` associados aos casos de uso. Os diagramas não são reproduzidos nesta README para manter o documento mais objetivo; os arquivos originais permanecem disponíveis no repositório.

O documento `docs/casos-de-uso.md` registra os principais casos de uso previstos. A pasta `docs/testes/` contém um relatório de QA que deve ser interpretado considerando a data e a versão de código nele avaliadas.

## 13. Testes e situação da validação

O repositório contém `docs/testes/relatorio1.md`, identificado como relatório de QA de **30/11/2026**. Esse documento registra verificações realizadas em commits anteriores e informa resultados de compilação e testes de operações CRUD para classes específicas.

O relatório é um registro histórico de validação, não uma garantia de que a versão mais recente do repositório tenha sido integralmente compilada ou testada. Em particular, ele menciona ausência de DAOs em uma versão anterior; esses DAOs estão presentes no ZIP atual (`UsuarioDAO`, `GrupoDAO` e `EventoDAO`, além de `PublicacaoDAO`).

Não foi identificado no ZIP um conjunto de testes automatizados configurado por Maven, Gradle ou framework de testes. Assim, a validação documentada deve ser lida como evidência de verificações feitas naquela versão, e não como cobertura automatizada da versão atual.

Uma próxima melhoria recomendada é atualizar o relatório de QA após compilar e executar o estado atual do projeto, registrando ambiente, versão do código, cenários testados, resultados e problemas encontrados.

## 14. Limitações conhecidas e próximos passos

O CampusHub é um protótipo acadêmico em evolução. Entre as limitações observadas estão:

- A aplicação executa em desktop e simula uma experiência mobile.
- A persistência SQLite está implementada para usuários, interesses, publicações, eventos e grupos, incluindo as relações de participação e associação.
- Monitorias, materiais, agenda, atividades acadêmicas, atlética, modalidades, equipes, campeonatos, notícias, campus e missões utilizam estruturas em memória no estado observado.
- A foto de perfil é referenciada por caminho de arquivo local.
- Não há sistema de mensagens entre usuários implementado.
- Não há sistema integrado de notificações implementado.
- Não existe backend ou API para sincronização entre dispositivos.
- Não há configuração de build automatizado por Maven ou Gradle.
- A arquitetura ainda pode evoluir para uma separação mais rigorosa entre apresentação, regras de negócio e persistência.
- O relatório de QA existente precisa ser complementado com testes da versão atual.

### Próximos passos possíveis

- Persistir os módulos que ainda utilizam dados em memória.
- Fortalecer a separação entre controllers, serviços e repositórios.
- Ampliar a validação de entradas e o tratamento de erros.
- Criar testes automatizados para as regras e operações de persistência.
- Adicionar um processo de build reproduzível.
- Implementar mensagens e notificações.
- Integrar a agenda com eventos e atividades acadêmicas.
- Expandir o mapa com dados reais dos campi.
- Implementar uma API e um backend.
- Desenvolver uma aplicação Android/iOS e sincronização entre dispositivos.

Esses itens são possibilidades de evolução, não funcionalidades que devam ser consideradas disponíveis na versão atual.

## 15. Possível evolução para um aplicativo mobile

Uma evolução do CampusHub seria disponibilizar o sistema em smartphones Android e iOS. Essa migração não consistiria apenas em alterar o tamanho da janela: seria necessário reconstruir a camada de interface e adaptar a arquitetura para o ambiente mobile.

### 15.1. Alternativas tecnológicas

| Tecnologia | Possível aplicação |
|---|---|
| **Kotlin + Jetpack Compose** | Desenvolvimento nativo para Android. |
| **Swift + SwiftUI** | Desenvolvimento nativo para iOS. |
| **Flutter** | Desenvolvimento multiplataforma com uma base de interface compartilhada. |
| **React Native** | Desenvolvimento multiplataforma com JavaScript/TypeScript e componentes nativos. |

A escolha dependeria dos objetivos, do prazo, da experiência da equipe e da necessidade de compartilhar código entre Android e iOS.

### 15.2. O que poderia ser reaproveitado

| Elemento do protótipo | Caminho possível na migração |
|---|---|
| Entidades como `Usuario`, `Evento`, `Grupo` e `Publicacao` | Servir de referência para modelos de domínio na nova aplicação. |
| Regras implementadas nos controllers | Ser extraídas e reorganizadas em serviços ou casos de uso independentes da interface. |
| DAOs JDBC | Ser substituídos por repositórios adequados ao backend ou ao armazenamento local mobile. |
| SQLite local | Ser substituído ou complementado por armazenamento local mobile e sincronização com servidor. |
| Telas FXML e JavaFX | Ser reconstruídas com componentes nativos ou multiplataforma. |
| Navegação entre telas | Ser reimplementada com os padrões de navegação da tecnologia escolhida. |

O código JavaFX não seria executado diretamente em Kotlin/Compose, SwiftUI, Flutter ou React Native. Modelos e regras podem orientar a migração, mas exigiriam adaptação e, possivelmente, refatoração.

### 15.3. Arquitetura futura sugerida

Para uma plataforma com vários usuários e sincronização entre dispositivos, uma arquitetura cliente-servidor seria um caminho possível:

```text
+----------------------+       +----------------------+
| Aplicativo Android   |       | Aplicativo iOS       |
+----------+-----------+       +-----------+----------+
           |                               |
           +---------------+---------------+
                           |
                           v
                  +----------------+
                  | Backend / API  |
                  +--------+-------+
                           |
             +-------------+-------------+
             |                           |
             v                           v
    +------------------+        +--------------------+
    | Autenticação e   |        | Serviços e regras  |
    | autorização      |        | de negócio         |
    +------------------+        +---------+----------+
                                          |
                                          v
                                +--------------------+
                                | Repositórios       |
                                +---------+----------+
                                          |
                                          v
                                +--------------------+
                                | Banco central      |
                                +--------------------+
```

Nesse cenário:

1. Os aplicativos mobile seriam responsáveis pela interface e pela interação com o estudante.
2. Uma API receberia as requisições dos aplicativos.
3. O backend validaria permissões e executaria as regras de negócio.
4. Uma camada de repositórios acessaria o banco de dados central.
5. O armazenamento local poderia permitir consultas e algumas operações mesmo com conexão limitada.
6. A sincronização manteria os dados consistentes entre dispositivos.

Essa arquitetura é uma proposta futura. O protótipo atual não possui backend, API ou sincronização entre dispositivos.

## 16. Referências e documentação

As referências abaixo incluem a documentação das tecnologias utilizadas e os materiais de projeto presentes no repositório.

### Documentação técnica

- [Java SE 21 Documentation](https://docs.oracle.com/en/java/javase/21/)
- [JavaFX Documentation](https://openjfx.io/)
- [JavaFX FXML](https://openjfx.io/javadoc/23/javafx.fxml/module-summary.html)
- [SQLite Documentation](https://www.sqlite.org/docs.html)
- [Xerial SQLite JDBC](https://github.com/xerial/sqlite-jdbc)
- [SLF4J Documentation](https://www.slf4j.org/)
- [BlueJ](https://www.bluej.org/)
- [Scene Builder — Gluon](https://gluonhq.com/products/scene-builder/)
- [Git Documentation](https://git-scm.com/doc)
- [GitHub Documentation](https://docs.github.com/)

### Materiais do próprio projeto

- [`docs/casos-de-uso.md`](docs/casos-de-uso.md) — descrição textual dos casos de uso.
- [`docs/Diagramas/`](docs/Diagramas/) — diagramas UML e imagens correspondentes.
- [`docs/testes/relatorio1.md`](docs/testes/relatorio1.md) — relatório histórico de QA e verificações de uma versão anterior.
- [Repositório do Grupo 7 no GitHub](https://github.com/POO-EC-2026-2/grupo7)

---

<div align="center">

**CampusHub — Conectando estudantes, informações, oportunidades e experiências em um único ambiente universitário.**

*Projeto acadêmico — protótipo em desenvolvimento.*

</div>
