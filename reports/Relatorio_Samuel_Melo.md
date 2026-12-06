# Relatório Individual de Produção

## Projeto CampusHub (Grupo 7)

**Disciplina:** Programação Orientada a Objetos  
**Integrante:** Samuel Melo Moreira Filho  
**Matrícula:** 202604067  
**Função:** Líder do projeto  
**Repositório:** [POO-EC-2026-2/grupo7](https://github.com/POO-EC-2026-2/grupo7)

## 1. Introdução

Durante a primeira etapa do desenvolvimento do CampusHub, atuei como líder do projeto, participando tanto da organização da equipe e do planejamento quanto do desenvolvimento técnico da aplicação. Além de acompanhar o andamento das atividades, procurei contribuir diretamente com a implementação e a integração das diferentes partes do sistema.

O CampusHub é um protótipo de plataforma digital universitária que busca reunir diferentes dimensões da vida acadêmica e social em um único ambiente. Desenvolvemos sua interface em JavaFX com a proposta de simular visual e funcionalmente um aplicativo de celular, contemplando módulos como perfil, mural, eventos, grupos, agenda, monitorias, materiais, atlética e mapa universitário.

Um ponto importante sobre o desenvolvimento é que começamos a trabalhar no projeto antes da criação do repositório oficial pelo professor. Nesse primeiro momento, nossa organização era mais flexível: trabalhávamos de maneira conjunta, discutíamos as soluções e, muitas vezes, programávamos em chamadas, colaborando em diferentes partes do sistema. Com a criação do repositório no GitHub, passei a organizar melhor as atribuições de cada integrante, sem deixar de lado essa colaboração.

Minha atuação ficou mais concentrada na estruturação da persistência de dados, na inicialização da aplicação, no desenvolvimento dos controllers de tela, na documentação e na integração entre as interfaces e a lógica do sistema.

## 2. Desenvolvimento e contribuições individuais

### 2.1. Persistência e banco de dados

Uma das principais partes que desenvolvi foi a estrutura de comunicação entre a aplicação e o banco de dados SQLite. Essa etapa exigiu que eu estudasse melhor o funcionamento do banco, a integração com Java por meio de JDBC e a organização das operações de persistência.

| Classe | Descrição |
|---|---|
| `ConexaoBanco.java` | Centraliza a criação de conexões com o banco SQLite utilizando JDBC. |
| `BancoDados.java` | Responsável pela inicialização do banco e criação das tabelas necessárias ao sistema. |
| `UsuarioDAO.java` | Realiza operações de cadastro, consulta, autenticação e atualização de usuários. |
| `EventoDAO.java` | Gerencia a persistência dos eventos e das relações entre eventos e participantes. |
| `GrupoDAO.java` | Gerencia a persistência dos grupos e de seus respectivos membros. |
| `PublicacaoDAO.java` | Realiza operações de criação, consulta, edição e exclusão das publicações. |
| `SegurancaSenha.java` | Implementa mecanismos de geração de salt, hash e verificação de senhas utilizando PBKDF2. |

Para desenvolver essa parte, utilizei SQLite, JDBC, `PreparedStatement` e o padrão DAO (*Data Access Object*), que permite separar as operações de acesso aos dados das demais responsabilidades da aplicação. Também trabalhei com operações CRUD, transações e relacionamentos entre tabelas, buscando manter a integridade das informações armazenadas.

Foi uma das etapas em que mais precisei pesquisar e aprender por conta própria. Estudei melhor as funções do SQLite, o funcionamento de salt e hash e alguns conceitos de segurança da informação e cibersegurança. Isso ampliou bastante meu entendimento sobre os cuidados necessários ao lidar com dados de usuários, especialmente senhas.

### 2.2. Controllers e gerenciamento das interfaces

Outra parte importante da minha contribuição foi o desenvolvimento dos controllers de tela. Eles são responsáveis por conectar as interfaces construídas em FXML às classes de modelo e às operações do sistema.

| Classe | Descrição |
|---|---|
| `TelaPrincipalController.java` | Controla a tela inicial, a saudação do usuário, os resumos de informações e a navegação entre módulos. |
| `TelaAgendaController.java` | Gerencia a interface da agenda e as operações relacionadas aos compromissos. |
| `TelaEventosController.java` | Controla a exibição, criação, edição e exclusão de eventos, além da participação dos usuários. |
| `TelaGruposController.java` | Gerencia a listagem, pesquisa, criação, edição e participação nos grupos. |
| `TelaLoginController.java` | Controla a autenticação e o acesso dos usuários. |
| `TelaCadastroController.java` | Gerencia os processos de cadastro de novos usuários. |
| `TelaPerfilController.java` | Controla a exibição e atualização das informações do perfil e da foto do usuário. |
| `TelaMapaController.java` | Organiza a interface do mapa, seus marcadores e pontos de interesse. |
| `TelaMateriaisController.java` | Controla a interface de materiais acadêmicos. |
| `TelaMonitoriasController.java` | Gerencia a interface e as informações relacionadas às monitorias. |
| `TelaMuralController.java` | Controla a exibição e o gerenciamento das publicações acadêmicas. |
| `TelaAtleticaController.java` | Organiza a navegação e o conteúdo da área da atlética. |
| `TelaCampeonatosController.java` | Organiza a exibição dos campeonatos esportivos. |
| `TelaEquipesController.java` | Gerencia a exibição das equipes esportivas. |
| `TelaModalidadesController.java` | Organiza a apresentação das modalidades esportivas. |
| `TelaNoticiasAtleticaController.java` | Controla a exibição das notícias relacionadas à atlética. |
| `TelaAcademicaController.java` | Gerencia a navegação e a organização da área acadêmica. |

O desenvolvimento desses controllers exigiu bastante comunicação com os outros integrantes. O Gustavo, responsável pelo front-end, desenvolvia as estruturas das interfaces e seus componentes FXML, enquanto o Henrique contribuía com as entidades, os métodos e as estruturas da lógica de negócio.

Minha parte foi estruturar e implementar a maior parte desses controllers, conectando as interfaces aos recursos desenvolvidos pelos demais integrantes. Nem sempre esse processo acontecia de maneira isolada: em vários momentos, discutíamos soluções, revisávamos o código e programávamos juntos, inclusive por chamadas.

Essa integração foi importante principalmente porque os controllers precisavam conversar corretamente com as interfaces e com a lógica do sistema. Também vale destacar que alguns deles correspondem a módulos ainda em desenvolvimento, portanto, a existência de um controller não significa necessariamente que todas as funcionalidades daquele módulo estejam concluídas.

### 2.3. Documentação do projeto

Também fiquei responsável pela elaboração do `README.md` do repositório. Nele, organizei informações sobre a proposta do CampusHub, seus objetivos, as tecnologias utilizadas, a estrutura do projeto e as instruções relevantes para sua compreensão.

Procurei fazer com que o README funcionasse como uma apresentação inicial do projeto, permitindo que alguém que acessasse o repositório pela primeira vez conseguisse entender melhor o que estávamos desenvolvendo e como o sistema estava organizado. Considero essa documentação importante tanto para a comunicação entre os integrantes quanto para a apresentação do trabalho.

### 2.4. Organização e padronização

Além de implementar funcionalidades, também dediquei parte do meu trabalho à organização e à padronização dos arquivos Java, especialmente dos models e controllers.

Procurei uniformizar a organização dos imports, comentários, atributos e métodos, além de manter uma divisão coerente das responsabilidades entre as classes. Essa preocupação surgiu da necessidade de manter o projeto organizado conforme ele crescia e recebia contribuições de diferentes integrantes.

Meu objetivo foi facilitar a leitura, a manutenção e a integração do código, mantendo uma estrutura inspirada no padrão MVC.

## 3. Trabalho em equipe e organização do desenvolvimento

A construção do CampusHub foi um processo gradual. Antes da criação do repositório oficial, começamos a desenvolver o projeto de maneira mais livre e colaborativa. O Henrique iniciou a construção das entidades do Model, o Gustavo começou a desenvolver as interfaces FXML e o Pedro contribuiu com o planejamento, a arquitetura e algumas partes do código. Nesse período, as responsabilidades ainda não eram tão delimitadas, e era comum trabalharmos juntos para resolver problemas e desenvolver funcionalidades.

Com o avanço do projeto e a utilização do GitHub, procurei organizar melhor as atribuições de cada integrante:

- **Samuel Melo Moreira (Líder):** coordenação, organização, integração, padronização e desenvolvimento de controllers, persistência e documentação.
- **Henrique Leandro Viana (Back-end):** desenvolvimento das entidades do Model, estruturas de dados e lógica de negócio.
- **Gustavo Hilbert Polizel (Front-end):** desenvolvimento das interfaces FXML e organização dos componentes visuais.
- **Pedro Henrique Meireles (Arquiteto de Software / QA):** apoio ao planejamento, documentação, diagramas, casos de uso, organização dos fluxos e colaboração na implementação de partes do código.

O Pedro teve uma participação importante na organização das ideias e na definição da estrutura do projeto, ajudando a transformar as propostas iniciais em funcionalidades e fluxos mais bem definidos. Além disso, sua contribuição não ficou restrita ao planejamento, pois também participou de discussões e atividades de programação conjunta.

Mesmo depois de definir melhor as funções, procurei manter um ambiente de colaboração. A divisão de responsabilidades serviu para organizar o trabalho, mas não impediu que um integrante ajudasse o outro. Isso ficou especialmente evidente no desenvolvimento dos controllers, que dependia diretamente da integração entre as interfaces do Gustavo e as estruturas de back-end do Henrique.

## 4. Aprendizados e possibilidades de melhoria

O desenvolvimento do CampusHub foi uma experiência importante para colocar em prática os conteúdos da disciplina e aprender coisas que vão além do que vimos em sala de aula.

Durante o projeto, pude aprofundar meus conhecimentos em programação orientada a objetos, JavaFX, FXML, SQLite, JDBC, arquitetura MVC e padrão DAO. Também tive contato mais direto com controle de versão, organização de código e desenvolvimento colaborativo utilizando Git e GitHub.

Um dos meus maiores aprendizados foi justamente na parte de persistência e segurança. Precisei pesquisar e compreender conceitos que ainda não dominava, como o armazenamento seguro de senhas por meio de salt e hash. Além disso, desenvolver os controllers me ajudou a entender melhor como diferentes partes de uma aplicação precisam se comunicar para formar um sistema integrado.

A experiência como líder também foi bastante relevante. Percebi que coordenar um projeto não significa apenas distribuir tarefas, mas acompanhar o desenvolvimento, ajudar a resolver dificuldades, manter a comunicação e garantir que as diferentes partes consigam funcionar em conjunto.

Como possibilidades de melhoria, acredito que poderíamos ter estabelecido padrões mais claros de organização, documentação e divisão de responsabilidades desde o início. Também considero importante ampliar os testes automatizados, realizar integrações mais frequentes e continuar aprimorando a separação de responsabilidades dos controllers.

De maneira geral, o projeto me mostrou que desenvolver um sistema desse porte exige tanto conhecimento técnico quanto planejamento, comunicação e capacidade de adaptação.