## Projeto CampusHub (Grupo 7)

**Disciplina:** Programação Orientada a Objetos\
**Integrante:** Gustavo H. Polizel\
**Matrícula:** 202600668\
**Função:** Desenvolvedor Front-End Geral\
**Repositório:**
[POO-EC-2026-2/grupo7](https://github.com/POO-EC-2026-2/grupo7)

------------------------------------------------------------------------

### Contexto do Projeto e da Equipe

O **CampusHub** é uma aplicação desktop em **JavaFX** voltada à
comunidade universitária para centralizar informações acadêmicas,
agenda, eventos, grupos, mapa interativo do campus e atividades da
Atlética.

Antes de o projeto migrar para o repositório oficial criado pelo
professor, o grupo já mantinha um repositório particular onde o
desenvolvimento acontecia de forma colaborativa, com todos os
integrantes atuando um pouco em cada parte em conjunto. Com o andamento
da disciplina e a divisão de responsabilidades proposta pelo professor,
reorganizamos a equipe e defini minha atuação na camada de interface
como **Desenvolvedor Front-End Geral**.

Na construção visual, adotamos a proporção compacta de `390 x 844`
pixels (simulando uma experiência *mobile*), identidade visual com fundo
`#F4F6FA`, azul-marinho institucional `#243B64`, azul médio `#426A9E` e
cinza `#667085`, além do ponto de entrada gráfico em
`TelaPrincipalFX.java`. Estruturei todas as telas em **FXML** com o
**Scene Builder** e trabalhei em parceria direta com o líder da equipe
no desenvolvimento e alinhamento dos **controladores de tela**.

------------------------------------------------------------------------

### 1. Atribuição de Cargo e Tarefas

-   **Atribuição a priori:** Fui designado como responsável geral pela
    camada de visualização (*Front-End* / *View*) do **CampusHub**,
    cuidando da experiência do usuário (UI/UX), da estruturação
    declarativa das telas em **JavaFX (FXML)** utilizando o **Scene
    Builder** e da integração limpa entre os componentes visuais e os
    **controladores de tela**.
-   **Responsabilidades definidas:**
    -   Conceber e manter a identidade visual do sistema e o formato
        padrão de `390 x 844` pixels.
    -   Estruturar o ponto de entrada gráfico `TelaPrincipalFX.java`
        (`BancoDados.inicializar()`, carregamento de `TelaLogin.fxml`,
        ícone `CampusHub_Logo.png` e trava de redimensionamento).
    -   Criar, editar visualmente no **Scene Builder** e padronizar os
        arquivos `.fxml` dos módulos de autenticação, navegação
        principal, vida acadêmica, comunidade, mapa interativo, hubs,
        agenda e Atlética.
-   **O que foi exercido na prática:** Além da montagem visual no
    **Scene Builder**, do mapeamento de `fx:id` e manipuladores de
    eventos (`onAction`, `onMouseClicked`, `onKeyReleased`) e do ajuste
    de propriedades como `wrapText`, `visible`, `managed`, `fitToWidth`
    e `pickOnBounds`, atuei junto ao líder na construção e alinhamento
    dos **controladores de tela**.
-   **Controladores de tela feitos com o líder:** Os **controladores de
    tela** (vinculados via `fx:controller`) conectam cada arquivo
    `.fxml` aos componentes visuais e às ações da interface, atualizando
    listas dinâmicas, filtros, contadores, estados de edição e
    navegação. Desenvolvê-los em conjunto com o líder garantiu sintonia
    entre os identificadores `fx:id`, os métodos de evento, o
    comportamento dos formulários e as rotas entre telas.

------------------------------------------------------------------------

### 2. Contribuição de Acordo com a Atribuição

-   **O que foi cumprido:** Estruturação completa das 17 telas `.fxml`
    com apoio do **Scene Builder**, configuração da classe inicial
    `TelaPrincipalFX.java`, implementação dos fluxos principais com
    barra de navegação inferior fixa, criação de subtelas internas com
    cabeçalho institucional e integração visual de todos os módulos do
    sistema.
-   **Três entregas e marcos mais relevantes:**
    1.  **Hub Principal e Carrossel (`TelaPrincipal.fxml` e
        `TelaPrincipalFX.java`):** Inicialização do banco de dados e da
        janela principal, saudação dinâmica, carrossel de notificações
        (`1 / 4`), atalhos de acesso rápido, próximos eventos e barra de
        navegação inferior.
    2.  **Mapa Interativo do Campus (`TelaMapa.fxml`):** `ScrollPane`
        panorâmico (`pannable="true"`) com `StackPane`, `ImageView` da
        planta do campus e camada dedicada de marcadores
        (`camadaMarcadores`) com `pickOnBounds="false"`, progresso de
        missões e pontuação.
    3.  **Telas de Busca, Filtro e Edição (`TelaMateriais.fxml`,
        `TelaMonitorias.fxml`, `TelaMural.fxml`, `TelaEquipes.fxml`,
        `TelaModalidades.fxml`, `TelaCampeonatos.fxml` e
        `TelaNoticiasAtletica.fxml`):** Campos de pesquisa, filtros em
        tempo real, contadores, formulários de criação/edição e
        contêineres dinâmicos alinhados aos controladores de tela.
-   **Dificuldades encontradas e resolução:** Durante o desenvolvimento,
    surgiram erros de compilação e problemas de integração entre os
    arquivos FXML, os controladores e a inicialização da aplicação.
    Também foi necessário ajustar o comportamento do `ScrollPane` e dos
    marcadores em `TelaMapa.fxml`, além de corrigir cortes horizontais e
    espaços em branco residuais nos layouts. Esses problemas foram
    revisados e corrigidos ao longo do desenvolvimento. **Os erros de
    compilação foram resolvidos e, após os ajustes, o programa passou a
    executar normalmente, com as telas e funcionalidades integradas
    funcionando como esperado.**
-   **Melhorias ainda planejadas:** Por limitação de prazo, ficaram para
    etapas futuras a extração dos estilos inline para uma folha **CSS
    externa**, a adição de animações de transição entre telas e a
    adaptação do layout para diferentes tamanhos de janela.

------------------------------------------------------------------------

### 3. Contribuição Além do Atribuído

-   **Como ajudei a equipe:** Desenvolvi e alinhei os **controladores de
    tela** em parceria próxima com o líder da equipe, definindo
    nomenclaturas consistentes de `fx:id`, métodos de navegação, filtros
    e estados de edição para reduzir erros de injeção `@FXML` e falhas
    de fluxo.
-   **Entregas e ajustes extras:** Padronizei o cabeçalho institucional
    com seta de retorno (`←`) em todas as subtelas da Atlética e da área
    acadêmica e refinei layouts para manter coesão visual entre módulos
    feitos por diferentes colegas.
-   **Como ajudei outros a resolverem seus problemas:** Apoiei membros
    da equipe na correção de caminhos relativos de imagens
    (`@../imagens/...`), ajustes de redimensionamento de `ImageView`,
    prevenção de falhas de vínculo entre FXML e controladores de tela e
    depuração de carregamento via `FXMLLoader` no ambiente **BlueJ**.

------------------------------------------------------------------------

### 4. Considerações Gerais

-   **Aprendizados:** Aprofundei o domínio prático do **Scene Builder**
    e do **FXML**, o uso de contêineres de layout (`BorderPane`,
    `StackPane`, `ScrollPane`, `VBox`, `HBox`), o gerenciamento de
    `visible` vs. `managed`, o tratamento de eventos em camadas
    sobrepostas e a colaboração direta com o líder na construção dos
    **controladores de tela**.
-   **Trabalhos futuros:** Migrar os estilos inline para arquivos **CSS
    externos**, incluir animações de transição entre telas e no
    carrossel da tela inicial e tornar o layout adaptável além do
    tamanho fixo de `390 x 844` pixels.
-   **Conclusões:** A evolução de um repositório colaborativo inicial
    para funções bem divididas, aliada ao uso do **Scene Builder** e ao
    desenvolvimento conjunto dos **controladores de tela** com o líder,
    resultou em um front-end organizado, funcional e consistente para o
    **CampusHub**. Após a correção dos erros de compilação e dos ajustes
    de integração, a aplicação está funcionando normalmente, permitindo
    sua execução e utilização conforme o esperado.

------------------------------------------------------------------------

### Função Detalhada de Cada Arquivo

-   `TelaAcademica.fxml` --- Define a tela de hub do módulo acadêmico,
    reunindo o acesso visual às funcionalidades de estudos e rotina
    universitária.
-   `TelaAgenda.fxml` --- Define a interface visual para visualização e
    acompanhamento de compromissos, horários e lembretes do usuário.
-   `TelaAtletica.fxml` --- Define a tela de hub do módulo da Atlética,
    servindo como ponto de navegação para os recursos esportivos e
    institucionais.
-   `TelaCadastro.fxml` --- Define a tela de criação de conta acadêmica
    com campos de nome completo, e-mail, senha, universidade e curso,
    mensagem de erro, botão de criar conta e retorno ao login.
-   `TelaCampeonatos.fxml` --- Define a tela de consulta de competições
    esportivas, com cabeçalho de retorno à Atlética, campo de busca,
    filtro de situação em `ComboBox`, contador e lista de campeonatos.
-   `TelaEquipes.fxml` --- Define a tela de equipes e seletivas da
    Atlética, com botão de retorno, busca por equipe ou modalidade,
    filtro de seletivas, contador e lista dinâmica de equipes.
-   `TelaEventos.fxml` --- Define a tela de eventos universitários com
    cabeçalho institucional, lista dinâmica em `ScrollPane`, botão para
    abrir o formulário de criação de evento e barra de navegação
    inferior.
-   `TelaGrupos.fxml` --- Define a tela de comunidades e grupos
    acadêmicos, com campo de busca, botão para criar grupo, contêiner de
    cards, aviso de sem resultados e barra inferior.
-   `TelaLogin.fxml` --- Define a tela inicial de autenticação com logo,
    campos de e-mail e senha, mensagem de erro, botão de entrar e acesso
    rápido ao cadastro.
-   `TelaMapa.fxml` --- Define a tela interativa do campus, com
    cabeçalho de retorno, missões concluídas, pontuação, status da
    missão e `ScrollPane` panorâmico com `StackPane` sobrepondo
    `ImageView` e `camadaMarcadores`.
-   `TelaMateriais.fxml` --- Define a tela de materiais de estudo, com
    busca e filtros por título, disciplina e tipo, formulário de
    criação/edição (com cancelar edição oculto por padrão) e lista de
    materiais.
-   `TelaModalidades.fxml` --- Define a tela de modalidades esportivas
    da Atlética, com campo de busca, filtro por categoria, contador de
    modalidades disponíveis e lista dinâmica das opções.
-   `TelaMonitorias.fxml` --- Define a tela de monitorias e estudos,
    reunindo formulário de criação/edição (disciplina, título,
    descrição, modalidade e local ou link, com cancelar edição) e lista
    de monitorias.
-   `TelaMural.fxml` --- Define a tela do mural acadêmico para avisos e
    comunicados, com formulário de criação/edição (título e conteúdo,
    com cancelar edição) e feed de publicações recentes.
-   `TelaNoticiasAtletica.fxml` --- Define a tela de notícias e
    comunicados da Atlética, com campo de busca, filtro por categoria,
    contador de notícias encontradas e lista dinâmica das notícias.
-   `TelaPerfil.fxml` --- Define a tela de perfil do usuário, com foto e
    botão de alterar foto, campos editáveis de nome, e-mail,
    universidade, curso e interesses, feedback, salvar, sair e barra
    inferior.
-   `TelaPrincipal.fxml` --- Define a tela inicial principal após o
    acesso, com saudação, carrossel de notificações com setas e
    indicadores, atalhos rápidos, próximos eventos e barra de navegação
    inferior.
-   `TelaPrincipalFX.java` --- Define a classe principal JavaFX que
    inicializa o banco de dados, carrega `TelaLogin.fxml` e configura a
    janela principal da aplicação.
