# Relatório Individual

## Projeto CampusHub (Grupo 7)

**Disciplina:** Programação Orientada a Objetos\
**Integrante:** Henrique Leandro Amorim Ferreira Viana\
**Matrícula:** 202600669\
**Função:** Desenvolvedor back-end\
**Repositório:** [POO-EC-2026-2/grupo7](https://github.com/POO-EC-2026-2/grupo7)

## 1. Introdução

No desenvolvimento do CampusHub, atuei como desenvolvedor back-end do grupo. Minha parte foi a modelagem das entidades do sistema e a implementação dos controllers que concentram a lógica de negócio.

O CampusHub é um protótipo de plataforma universitária que reúne em um só ambiente a parte acadêmica e a parte social da vida na faculdade. A interface foi feita em JavaFX para simular um aplicativo mobile, com módulos de perfil, mural, eventos, grupos, agenda, monitorias, materiais, atlética e mapa universitário.

Vale contextualizar que o projeto já estava em andamento antes de o professor criar o repositório oficial. Nessa fase inicial a divisão de cargos não era seguida à risca e todos mexiam um pouco em tudo. Depois que o GitHub passou a ser o ambiente de versionamento, cada um foi se concentrando mais na sua área, sem que isso impedisse a ajuda entre os integrantes.

No código do projeto, minha contribuição está nas pastas `src/Model` e `src/Controller`, em um total de 31 classes: 16 entidades e 15 controllers de lógica de negócio. Ao todo, essas pastas reúnem 27 classes no Model e 32 no Controller, já que o restante é formado pelos DAOs e pela conexão com o banco (desenvolvidos pelo líder) e pelos controllers de tela.

## 2. Desenvolvimento e contribuições individuais

### 2.1. Organização em `src` e pacotes

O código do projeto fica dentro da pasta `src`, que é a raiz dos fontes e dos recursos. Os arquivos estão organizados em três subpastas, e cada classe declara o pacote correspondente:

| Pasta            | Pacote           | Conteúdo                                                                                  |
| ---------------- | ---------------- | ----------------------------------------------------------------------------------------- |
| `src/Model/`     | `src.Model`      | Entidades, DAOs, conexão com o banco e segurança de senha.                                |
| `src/Controller/`| `src.Controller` | Controllers de lógica de negócio e controllers de tela.                                   |
| `src/View/`      | `src.View`       | Classe de inicialização `TelaPrincipalFX` e as interfaces FXML.                           |

Por isso, as entidades e os controllers descritos neste relatório começam com `package src.Model;` e `package src.Controller;` e importam as demais classes do projeto usando o prefixo `src.`, como em `import src.Model.Usuario;`. Os arquivos FXML apontam para os controllers de tela pelo mesmo caminho (`src.Controller`), e a aplicação é iniciada por `src.View.TelaPrincipalFX`. As bibliotecas do SQLite e do SLF4J ficam em `src/+libs/`.

### 2.2. Entidades do Model (`src/Model`)

As entidades representam os conceitos do domínio universitário que o sistema precisa guardar.

| Classe                       | Descrição                                                                                                                                               |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Usuario.java`               | Conta do estudante: nome, e-mail, senha, universidade, curso, interesses e caminho da foto. A lista de interesses é copiada ao ser recebida e devolvida. |
| `Evento.java`                | Evento com título, data, horário, local, descrição, organizador e participantes. Tem métodos para adicionar e remover participantes e usa `UUID` no ID.  |
| `Grupo.java`                 | Grupo com nome, descrição, criador e participantes. Também adiciona e remove participantes e devolve uma cópia da lista.                                |
| `Publicacao.java`            | Publicação do mural, com autor, título, conteúdo e datas. Tem um segundo construtor que recebe ID e datas, usado para reconstruir o objeto a partir do banco. |
| `MaterialEstudo.java`        | Material compartilhado, com disciplina, link e tipo (enum `Tipo`). O método `atualizarDados` também atualiza a data de modificação.                     |
| `Monitoria.java`             | Oferta de monitoria, com disciplina, modalidade, local ou link e datas. Os setters atualizam a data de modificação.                                     |
| `CompromissoAcademico.java`  | Compromisso pessoal ou evento acadêmico sugerido. Usa os enums `Tipo`, `Status` e `Categoria` e guarda quem aprovou o compromisso.                      |
| `AtividadeAcademica.java`    | Atividade acadêmica com tipo e descrição.                                                                                                               |
| `Atletica.java`              | Atlética com nome e descrição.                                                                                                                          |
| `Campeonato.java`            | Campeonato com modalidade, descrição, período e status.                                                                                                 |
| `Equipe.java`                | Equipe esportiva com modalidade, descrição e um atributo booleano que indica se há seletiva.                                                            |
| `Modalidade.java`            | Modalidade esportiva com nome, categoria e descrição.                                                                                                   |
| `NoticiaAtletica.java`       | Notícia da atlética com título, categoria, conteúdo, data e autor.                                                                                      |
| `Campus.java`                | Campus de uma universidade, com descrição e caminho da imagem.                                                                                          |
| `PontoInteresse.java`        | Ponto do campus, associado a um campus, com categoria, ícone e coordenadas X e Y.                                                                       |
| `Missao.java`                | Missão ligada a um campus e a um ponto de interesse, com título, descrição e recompensa.                                                                |

### 2.3. Controllers de lógica de negócio (`src/Controller`)

Os controllers que escrevi recebem as chamadas das telas, validam os dados e executam as operações do CRUD. Eles se dividem em dois grupos, conforme a forma de armazenamento.

**Controllers ligados ao banco de dados.** Esses oito controllers delegam a leitura e a escrita aos DAOs desenvolvidos pelo líder, que ficam em `src/Model`. As falhas de acesso ao banco não são ignoradas: o controller trata o erro ou lança uma exceção com uma mensagem explicando o que não foi possível fazer.

| Classe                           | Descrição                                                                                                                               |
| -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `UsuarioController.java`         | Cadastro, autenticação, busca, atualização de perfil e exclusão de usuários, com validações básicas dos dados informados.               |
| `EventoController.java`          | Cadastro, listagem, busca, atualização e exclusão de eventos, além de participar e sair de um evento. Evita participação duplicada.     |
| `GrupoController.java`           | Operações de grupos e de participação de membros. Também cadastra alguns grupos iniciais caso ainda não existam.                         |
| `PublicacaoController.java`      | CRUD das publicações do mural. Antes de editar ou excluir, confere se o e-mail do autor é o mesmo do dono da publicação.                |
| `AgendaAcademicaController.java` | Compromissos pessoais, sugestão de eventos acadêmicos e fluxo de aprovação e rejeição, além das consultas por usuário.                   |
| `MaterialEstudoController.java`  | CRUD de materiais, com validação dos campos, conferência de autoria, pesquisa por texto, disciplina e tipo e ordenação por data.         |
| `MonitoriaController.java`       | CRUD de monitorias, com verificação do autor para editar e excluir.                                                                      |
| `MissaoController.java`          | Missões do mapa e progresso de cada usuário. Cadastra as missões iniciais se ainda não existirem, registra conclusões e calcula pontos. |

Os quatro primeiros usam `UsuarioDAO`, `EventoDAO`, `GrupoDAO` e `PublicacaoDAO`. Os quatro últimos passaram a usar `CompromissoAcademicoDAO`, `MaterialEstudoDAO`, `MonitoriaDAO` e `MissaoDAO`, que foram adicionados depois ao projeto. Agenda, materiais, monitorias e missões usam o padrão Singleton, com construtor privado e o método `getInstancia()`, porque as telas precisam trabalhar com a mesma instância do controller.

**Controllers que trabalham em memória.** Nos demais módulos os dados ficam em listas dentro do próprio controller. Eles existem enquanto o programa está aberto e são perdidos quando a aplicação é encerrada. Também usam Singleton para que as telas enxerguem os mesmos dados.

| Classe                               | Descrição                                                                 |
| ------------------------------------ | ------------------------------------------------------------------------- |
| `AtividadeAcademicaController.java`  | CRUD de atividades acadêmicas.                                            |
| `AtleticaController.java`            | CRUD de atléticas.                                                        |
| `CampusController.java`              | CRUD de campi, com um campus de demonstração e filtro por universidade.   |
| `CampeonatoController.java`          | Carrega campeonatos de demonstração e permite listar e filtrar.           |
| `EquipeController.java`              | Carrega equipes de demonstração e permite listar e filtrar.               |
| `ModalidadeController.java`          | Carrega modalidades de demonstração e permite listar e filtrar.           |
| `NoticiaAtleticaController.java`     | Carrega notícias de demonstração e permite listar e filtrar.              |

É importante deixar claro que esses sete controllers não têm DAO e, portanto, não estão persistidos no SQLite. Os dados de campeonatos, equipes, modalidades e notícias são exemplos carregados no construtor.

### 2.4. Recursos de Java utilizados

Ao escrever essas classes, os principais recursos de Java que usei foram:

- Encapsulamento, com atributos privados, getters e setters.
- Cópia defensiva de listas (`new ArrayList<>(lista)`), para que uma classe de fora não altere a lista interna de um objeto.
- Coleções como `ArrayList`, `List`, `Map` e `Set`.
- Enums para opções fixas, como o `Status` de um compromisso ou o `Tipo` de um material.
- `UUID` para gerar identificadores únicos, no lugar de usar o nome como identificador.
- `LocalDateTime` para datas de criação, atualização e ordenação.
- Padrão Singleton nos controllers que compartilham dados entre telas.
- Tratamento de exceções, com `try/catch` nas chamadas ao banco e `IllegalStateException` quando uma operação não pode ser concluída.

### 2.5. Integração com os controllers de tela e com os DAOs

Os controllers de tela (`TelaEventosController`, `TelaGruposController`, `TelaMuralController`, `TelaLoginController`, `TelaMapaController`, entre outros) foram implementados pelo Samuel e conectam as interfaces FXML do Gustavo ao restante do sistema. Eles chamam as entidades e os métodos, que ficaram sob minha responsabilidade.

Alguns exemplos dessa ligação:

- `TelaEventosController` usa o `EventoController` para listar, cadastrar, editar, excluir e registrar a participação em eventos.
- `TelaGruposController` usa o `GrupoController` para listar grupos, criar novos e entrar ou sair deles.
- `TelaMuralController` usa o `PublicacaoController` para as publicações do mural.
- `TelaLoginController` usa o `UsuarioController` para autenticar e cadastrar usuários.
- `TelaMapaController` usa o `MissaoController`, e as telas de agenda, materiais, monitorias e atlética usam, respectivamente, os controllers de agenda, materiais, monitorias, campeonatos, equipes, modalidades e notícias.

O caminho completo de uma operação segue o fluxo Tela, Controller, DAO e SQLite. Ao criar um evento, por exemplo, a tela lê os campos e chama o `EventoController`, que valida os dados e chama o `EventoDAO`. O DAO grava no banco, e a resposta volta pelo mesmo caminho até a tela mostrar sucesso ou erro.

Essa etapa foi bastante colaborativa. O Samuel precisava saber quais métodos e quais retornos cada controller oferecia, e eu precisava saber o que as telas esperavam receber. Isso foi resolvido em conversas, alinhamentos frequentes e programação conjunta, inclusive por chamadas. Os DAOs e a conexão com o banco são de autoria do líder, e meus controllers apenas os consomem.

## 3. Trabalho em equipe e organização do desenvolvimento

No começo, antes da criação do repositório, o trabalho foi mais conjunto e as funções eram flexíveis. Depois do GitHub, as atribuições ficaram mais definidas:

- **Samuel Melo Moreira (Líder):** coordenação, organização, integração, padronização, persistência com SQLite e controllers de tela.
- **Henrique Leandro Viana (Back-end):** entidades do Model, estruturas de dados e controllers de lógica de negócio.
- **Gustavo Hilbert Polizel (Front-end):** interfaces FXML e organização dos componentes visuais.
- **Pedro Henrique Meireles (Arquiteto de Software / QA):** estruturação do projeto, casos de uso, diagramas em UML e testes.

Essa divisão existiu mas não impediu que um ajudasse o outro. Em diversos momentos as partes de back-end e front-end precisaram ser discutidas juntas.

## 4. Aprendizados e possibilidades de melhoria

O projeto me deu experiência prática em várias partes da programação orientada a objetos e da engenharia de computação. Entre os principais aprendizados, destaco:

- Modelagem de entidades com atributos, construtores, encapsulamento e associação entre objetos.
- Separação de responsabilidades entre Model, Controller e View, em uma arquitetura inspirada no MVC.
- Organização de um projeto em pacotes e pastas, e como isso afeta os imports e os caminhos usados pelo JavaFX.
- Implementação de operações CRUD e de regras como verificação de autoria e impedimento de participação duplicada.
- Uso de coleções, enums, `UUID`, datas e do padrão Singleton.
- Diferença entre guardar objetos em uma lista em memória e persistir os dados em um banco.
- Tratamento de exceções no acesso ao banco.
- Uso de Git e GitHub em um projeto colaborativo.

Como melhorias para as próximas etapas, acredito que o ponto principal seja levar para o banco de dados os módulos que ainda funcionam em memória (atividades acadêmicas, atlética, campeonatos, equipes, modalidades, notícias e campus), criando os DAOs correspondentes. Também seria interessante ampliar os testes automatizados e definir os contratos entre controllers e telas desde o início, para reduzir os ajustes durante a integração.

## 5. Conclusão

Minha participação no CampusHub foi a construção da base de entidades e dos controllers de lógica de negócio, que sustentam as operações usadas pelas telas. Em oito módulos (usuários, eventos, grupos, publicações, agenda, materiais, monitorias e missões), esses controllers trabalham junto com a camada de persistência do líder. Nos demais, funcionam em memória, o que atende ao propósito de protótipo, mas é uma limitação a ser resolvida.

Considero que o resultado foi satisfatório para o tempo disponível. Ao longo do projeto aprofundei meus conhecimentos em Java, orientação a objetos, MVC e controle de versão, e percebi na prática como back-end, interface e banco de dados dependem de comunicação constante entre os integrantes para funcionar bem em conjunto.