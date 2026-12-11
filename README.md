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

A versão atual contém DAOs para usuários, publicações, eventos, grupos, monitorias, materiais de estudo, compromissos acadêmicos e missões. Portanto, além dos módulos que já possuíam persistência, os recursos acadêmicos e de gamificação passaram a contar com classes de acesso ao SQLite.

| Módulo | Funcionalidade | Implementação observada nesta versão |
|---|---|---|
| **Cadastro e login** | Criar conta e autenticar estudantes | Persistência SQLite por `UsuarioDAO`; hash e salt de senha por `SegurancaSenha`. |
| **Perfil** | Consultar e atualizar informações do estudante | Consulta e atualização persistidas por `UsuarioDAO`; foto referenciada por caminho de arquivo. |
| **Mural acadêmico** | Criar, consultar, editar e excluir publicações | CRUD SQLite por `PublicacaoDAO`. |
| **Eventos** | Criar, consultar, editar, excluir e gerenciar participantes | Persistência por `EventoDAO`, incluindo inscrições e cancelamentos. |
| **Grupos** | Criar comunidades e gerenciar membros | Persistência por `GrupoDAO`, incluindo entrada e saída de membros. |
| **Monitorias** | Divulgar, consultar e gerenciar oportunidades | DAO próprio (`MonitoriaDAO`) para operações SQLite. |
| **Materiais de estudo** | Compartilhar e consultar materiais | DAO próprio (`MaterialEstudoDAO`) para operações SQLite. |
| **Agenda acadêmica** | Organizar compromissos pessoais e acadêmicos | `CompromissoAcademicoDAO` para persistência de compromissos. |
| **Atividades acadêmicas** | Cadastrar e gerenciar atividades | Model e controller presentes; não há DAO específico identificado nesta versão. |
| **Atlética** | Apresentar informações da atlética | Model e controller presentes; não há DAO específico identificado. |
| **Modalidades, equipes e campeonatos** | Consultar e filtrar modalidades esportivas, equipes e campeonatos | Models e controllers presentes; não há DAOs específicos identificados. |
| **Notícias da atlética** | Consultar e filtrar notícias | Model e controller presentes; não há DAO específico identificado. |
| **Mapa universitário** | Representar campi e pontos de interesse | Models e controllers presentes; não há DAO específico identificado. |
| **Missões** | Registrar missões concluídas e progresso | `MissaoDAO` para persistência de missões e conclusões por usuário. |
| **Mensagens** | Comunicação entre estudantes | Não há sistema de mensagens entre usuários identificado. |
| **Notificações** | Alertas sobre atividades e interações | Não há sistema integrado de notificações identificado. |

A existência de um DAO indica uma camada de acesso a dados implementada, mas não significa que todos os fluxos de interface tenham sido validados em uso real. A seção de testes registra o alcance da validação documentada e suas limitações.

### 5.1. Cadastro, autenticação e perfil

O cadastro utiliza informações como nome, e-mail, senha, universidade e curso. `UsuarioDAO` realiza operações persistentes e registra os interesses associados ao usuário. `SegurancaSenha` utiliza salt aleatório e `PBKDF2WithHmacSHA256` para derivar e verificar o hash da senha.

O perfil permite consultar e atualizar informações cadastrais e interesses. A imagem de perfil é referenciada por um caminho de arquivo, portanto sua disponibilidade depende da existência do arquivo no ambiente de execução.

### 5.2. Mural acadêmico

O mural permite cadastrar, listar, consultar, editar e excluir publicações. `PublicacaoDAO` concentra as operações SQL. As regras de autoria e as operações acionadas pela interface são coordenadas pelo controller correspondente.

### 5.3. Eventos e grupos

`EventoDAO` gerencia os registros de eventos e a relação de participantes. `GrupoDAO` gerencia os grupos e a relação de membros. As tabelas associativas permitem registrar participação e associação de usuários sem duplicar o mesmo vínculo.

### 5.4. Recursos acadêmicos e missões

Monitorias, materiais de estudo, compromissos acadêmicos e missões possuem DAOs próprios nesta versão: `MonitoriaDAO`, `MaterialEstudoDAO`, `CompromissoAcademicoDAO` e `MissaoDAO`. Esses componentes ampliam a persistência para além dos módulos iniciais de usuário, mural, eventos e grupos.

Atividades acadêmicas, atlética, modalidades, equipes, campeonatos, notícias, campus e pontos de interesse possuem Models e Controllers, mas não foi identificado um DAO específico para essas áreas no código atual.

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

O projeto utiliza uma organização inspirada no padrão **MVC (Model-View-Controller)**, complementada por classes DAO para acesso ao banco de dados.

- **Model:** entidades do domínio, classes de conexão, inicialização do banco, segurança e DAOs.
- **View:** interfaces gráficas declaradas em FXML e a classe de inicialização JavaFX.
- **Controller:** coordena interações da interface e operações dos módulos.
- **DAO (Data Access Object):** concentra consultas e operações de persistência SQLite.

Os pacotes declarados no código seguem a convenção `src.Model`, `src.Controller` e `src.View`. Os diretórios físicos correspondentes estão em `src/Model`, `src/Controller` e `src/View`.

### 7.1. Model

O diretório `src/Model/` contém 27 classes:

**Entidades e infraestrutura**
- `AtividadeAcademica`
- `Atletica`
- `BancoDados`
- `Campeonato`
- `Campus`
- `CompromissoAcademico`
- `ConexaoBanco`
- `Equipe`
- `Evento`
- `Grupo`
- `MaterialEstudo`
- `Missao`
- `Modalidade`
- `Monitoria`
- `NoticiaAtletica`
- `PontoInteresse`
- `Publicacao`
- `SegurancaSenha`
- `Usuario`

**Classes DAO**
- `CompromissoAcademicoDAO`
- `EventoDAO`
- `GrupoDAO`
- `MaterialEstudoDAO`
- `MissaoDAO`
- `MonitoriaDAO`
- `PublicacaoDAO`
- `UsuarioDAO`

### 7.2. View

O diretório `src/View/` contém `TelaPrincipalFX.java`, responsável por inicializar a aplicação JavaFX. As 17 interfaces FXML ficam na estrutura de recursos em `src/View/`:

`TelaAcademica.fxml`, `TelaAgenda.fxml`, `TelaAtletica.fxml`, `TelaCadastro.fxml`, `TelaCampeonatos.fxml`, `TelaEquipes.fxml`, `TelaEventos.fxml`, `TelaGrupos.fxml`, `TelaLogin.fxml`, `TelaMapa.fxml`, `TelaMateriais.fxml`, `TelaModalidades.fxml`, `TelaMonitorias.fxml`, `TelaMural.fxml`, `TelaNoticiasAtletica.fxml`, `TelaPerfil.fxml` e `TelaPrincipal.fxml`.

### 7.3. Controller

O diretório `src/Controller/` contém 32 classes:

- `AgendaAcademicaController`
- `AtividadeAcademicaController`
- `AtleticaController`
- `CampeonatoController`
- `CampusController`
- `EquipeController`
- `EventoController`
- `GrupoController`
- `MaterialEstudoController`
- `MissaoController`
- `ModalidadeController`
- `MonitoriaController`
- `NoticiaAtleticaController`
- `PublicacaoController`
- `TelaAcademicaController`
- `TelaAgendaController`
- `TelaAtleticaController`
- `TelaCadastroController`
- `TelaCampeonatosController`
- `TelaEquipesController`
- `TelaEventosController`
- `TelaGruposController`
- `TelaLoginController`
- `TelaMapaController`
- `TelaMateriaisController`
- `TelaModalidadesController`
- `TelaMonitoriasController`
- `TelaMuralController`
- `TelaNoticiasAtleticaController`
- `TelaPerfilController`
- `TelaPrincipalController`
- `UsuarioController`

Os controllers de tela conectam os elementos FXML às ações disponíveis. Os controllers de domínio coordenam as operações específicas dos módulos.

### 7.4. DAO

A versão atual contém oito DAOs:

| DAO | Responsabilidade principal |
|---|---|
| `UsuarioDAO` | Cadastro, autenticação, consulta e atualização de usuários e interesses. |
| `PublicacaoDAO` | Operações de persistência das publicações do mural. |
| `EventoDAO` | Operações de eventos e participantes. |
| `GrupoDAO` | Operações de grupos e membros. |
| `MonitoriaDAO` | Persistência das monitorias acadêmicas. |
| `MaterialEstudoDAO` | Persistência dos materiais de estudo. |
| `CompromissoAcademicoDAO` | Persistência dos compromissos acadêmicos. |
| `MissaoDAO` | Persistência das missões e de suas conclusões por usuário. |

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
   +------> Model (entidades e regras)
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

Esse fluxo representa os módulos com persistência implementada. A existência de Models e Controllers sem DAO específico não implica persistência SQLite.

## 8. Banco de dados e persistência

O CampusHub utiliza **SQLite** como banco de dados relacional local. `ConexaoBanco` centraliza a abertura das conexões JDBC, enquanto `BancoDados` cria as tabelas necessárias com `CREATE TABLE IF NOT EXISTS`.

### 8.1. Tabelas criadas

A inicialização do banco define 12 tabelas:

| Tabela | Finalidade |
|---|---|
| `usuario` | Dados cadastrais, hash e salt da senha e referência da foto de perfil. |
| `usuario_interesse` | Interesses associados aos usuários. |
| `publicacao` | Publicações do mural acadêmico. |
| `evento` | Dados dos eventos. |
| `evento_participante` | Relação entre eventos e usuários participantes. |
| `grupo` | Dados dos grupos. |
| `grupo_membro` | Relação entre grupos e usuários membros. |
| `compromisso_academico` | Compromissos acadêmicos e pessoais. |
| `missao` | Dados das missões disponíveis. |
| `missao_concluida` | Registro das missões concluídas pelos usuários. |
| `monitoria` | Oportunidades de monitoria. |
| `material_estudo` | Materiais de estudo compartilhados. |

### 8.2. Relacionamentos

As tabelas `evento_participante` e `grupo_membro` representam relações entre usuários e eventos ou grupos. `usuario_interesse` associa interesses aos usuários. `missao_concluida` registra a conclusão de missões por usuário.

As tabelas de compromissos, monitorias, materiais e missões são manipuladas pelos DAOs correspondentes. As regras de integridade e as ações de exclusão devem ser observadas conforme as definições SQL em `BancoDados`.

### 8.3. Operações CRUD

CRUD corresponde às operações fundamentais de manipulação de dados:

| Operação | Significado | SQL comum | Exemplos |
|---|---|---|---|
| **Create** | Criar registro | `INSERT` | Cadastrar usuários, publicações, eventos, grupos, monitorias, materiais e compromissos. |
| **Read** | Consultar registros | `SELECT` | Listar e pesquisar dados dos módulos persistidos. |
| **Update** | Atualizar registro | `UPDATE` | Atualizar perfil, publicações, eventos, grupos e registros editáveis dos demais módulos persistidos. |
| **Delete** | Excluir registro | `DELETE` | Remover registros conforme as operações disponibilizadas pelos DAOs. |

As operações são distribuídas entre `UsuarioDAO`, `PublicacaoDAO`, `EventoDAO`, `GrupoDAO`, `MonitoriaDAO`, `MaterialEstudoDAO`, `CompromissoAcademicoDAO` e `MissaoDAO`. Eventos, grupos e missões também possuem operações específicas para gerenciar relações e conclusões.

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

A classe de entrada é `src.View.TelaPrincipalFX` (declaração `package src.View;`).

```text
src.View.TelaPrincipalFX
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

A estrutura principal da versão atual é:

```text
grupo7-main/
|
|-- README.md
|-- .gitignore
|
|-- docs/
|   |-- casos-de-uso.md
|   |-- lista-casos-de-uso.md
|   |-- Diagramas/
|   |   |-- caso1/ ... caso14/
|   |   `-- arquivos UML (.uml) e imagens (.png)
|   `-- testes/
|       |-- relatorio1.md
|       |-- relatorio2.md
|       `-- relatoriofinal.md
|
`-- src/
    |-- +libs/
    |   |-- slf4j-api-1.7.36.jar
    |   `-- sqlite-jdbc-3.46.0.0.jar
    |
    |-- Controller/
    |   `-- 32 classes Controller
    |
    |-- Model/
    |   `-- 19 classes de domínio/infraestrutura e 8 DAOs
    |
    |-- View/
    |   |-- TelaPrincipalFX.java
    |   `-- 17 arquivos FXML
    |
    `-- imagens/
        |-- CampusHub_Logo.png
        |-- CampusHub_Logo+Nome.png
        `-- Mapa_Campus_Samambaia.png
```

A pasta `docs/Diagramas/` reúne 14 diretórios de casos de uso, com diagramas UML e imagens correspondentes. O repositório também contém dois documentos de casos de uso (`casos-de-uso.md` e `lista-casos-de-uso.md`) e três relatórios de QA.

A pasta `src/+libs/` contém as bibliotecas JAR utilizadas pelo projeto. `src/imagens/` reúne os arquivos gráficos utilizados pela interface. Os diretórios `src/Model`, `src/Controller` e `src/View` correspondem aos pacotes Java `src.Model`, `src.Controller` e `src.View`.

## 13. Testes e situação da validação

O repositório contém três relatórios de QA em `docs/testes/`:

- `relatorio1.md` — relatório de 30/11/2026.
- `relatorio2.md` — relatório de 02/12/2026.
- `relatoriofinal.md` — relatório de 05/12/2026.

O relatório final registra compilação conjunta de 56 classes, carregamento das 17 telas FXML e testes de CRUD. Também registra testes de persistência em SQLite para usuários, eventos, grupos e publicações. Para monitorias, materiais de estudo e compromissos pessoais, aquele relatório registrou armazenamento em memória.

**Atenção à diferença de versão:** o ZIP atual contém 60 arquivos Java e oito DAOs. Em relação ao escopo descrito no relatório final de 05/12/2026, a versão atual inclui `CompromissoAcademicoDAO`, `MaterialEstudoDAO`, `MissaoDAO` e `MonitoriaDAO`, além das classes e controllers correspondentes. Portanto, os resultados do relatório são evidências históricas da versão testada, não uma validação integral dos quatro DAOs adicionados posteriormente.

No estado atual do ZIP, o inventário estático identifica:
- 27 classes no diretório `Model` (19 classes de domínio/infraestrutura e 8 DAOs);
- 32 classes no diretório `Controller`;
- 1 classe Java de inicialização no diretório `View`;
- 17 arquivos FXML, cada um associado a um controller declarado.

Não foi identificado um conjunto de testes automatizados configurado por Maven, Gradle ou framework de testes. Recomenda-se atualizar o relatório de QA e executar novamente os testes de compilação, inicialização, persistência e fluxos funcionais para cobrir a versão atual, especialmente os quatro DAOs acrescentados.

## 14. Limitações conhecidas e próximos passos

O CampusHub é um protótipo acadêmico em evolução. Entre as limitações observadas nesta versão estão:

- A aplicação executa em desktop e simula uma experiência mobile.
- A persistência SQLite possui oito DAOs: usuários, publicações, eventos, grupos, monitorias, materiais de estudo, compromissos acadêmicos e missões.
- Atividades acadêmicas, atlética, modalidades, equipes, campeonatos, notícias, campus e pontos de interesse possuem Models e Controllers, mas não possuem DAOs específicos identificados nesta versão.
- A foto de perfil é referenciada por caminho de arquivo local.
- Não foi identificado sistema de mensagens entre usuários.
- Não foi identificado sistema integrado de notificações.
- Não há backend ou API para sincronização entre dispositivos.
- Não há configuração de build automatizado por Maven ou Gradle.
- A arquitetura pode evoluir para uma separação mais rigorosa entre apresentação, regras de negócio e persistência.
- O relatório final de QA disponível é anterior à inclusão dos quatro DAOs mais recentes e precisa ser atualizado para validar a versão atual.

### Próximos passos possíveis

- Criar DAOs e persistência para os módulos que ainda não possuem acesso próprio ao banco.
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
