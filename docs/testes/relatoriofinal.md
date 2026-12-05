# Relatório de QA — 05/12/2026

## Análise final do projeto

## Compilação das classes

As 56 classes Java foram compiladas em conjunto, sem erros.

### Model

| Classe | Compilação |
|---|---|
| Atletica | Passou |
| AtividadeAcademica | Passou |
| BancoDados | Passou |
| Campeonato | Passou |
| Campus | Passou |
| CompromissoAcademico | Passou |
| ConexaoBanco | Passou |
| Equipe | Passou |
| Evento | Passou |
| EventoDAO | Passou |
| Grupo | Passou |
| GrupoDAO | Passou |
| MaterialEstudo | Passou |
| Missao | Passou |
| Modalidade | Passou |
| Monitoria | Passou |
| NoticiaAtletica | Passou |
| PontoInteresse | Passou |
| Publicacao | Passou |
| PublicacaoDAO | Passou |
| SegurancaSenha | Passou |
| Usuario | Passou |
| UsuarioDAO | Passou |

### Controller

| Classe | Compilação |
|---|---|
| AgendaAcademicaController | Passou |
| AtleticaController | Passou |
| AtividadeAcademicaController | Passou |
| CampeonatoController | Passou |
| CampusController | Passou |
| EquipeController | Passou |
| EventoController | Passou |
| GrupoController | Passou |
| MaterialEstudoController | Passou |
| MissaoController | Passou |
| ModalidadeController | Passou |
| MonitoriaController | Passou |
| NoticiaAtleticaController | Passou |
| PublicacaoController | Passou |
| UsuarioController | Passou |
| TelaAcademicaController | Passou |
| TelaAgendaController | Passou |
| TelaAtleticaController | Passou |
| TelaCadastroController | Passou |
| TelaCampeonatosController | Passou |
| TelaEquipesController | Passou |
| TelaEventosController | Passou |
| TelaGruposController | Passou |
| TelaLoginController | Passou |
| TelaMapaController | Passou |
| TelaMateriaisController | Passou |
| TelaModalidadesController | Passou |
| TelaMonitoriasController | Passou |
| TelaMuralController | Passou |
| TelaNoticiasAtleticaController | Passou |
| TelaPerfilController | Passou |
| TelaPrincipalController | Passou |

### View

| Classe | Compilação |
|---|---|
| TelaPrincipalFX | Passou |

## Verificação funcional de CRUD

| Funcionalidade | Cadastrar | Consultar | Atualizar | Excluir | Armazenamento utilizado |
|---|---|---|---|---|---|
| Usuários | Passou | Passou | Passou | Passou | SQLite |
| Eventos | Passou | Passou | Passou | Passou | SQLite |
| Grupos | Passou | Passou | Passou | Passou | SQLite |
| Publicações | Passou | Passou | Passou | Passou | SQLite |
| Monitorias | Passou | Passou | Passou | Passou | Memória |
| Materiais de estudo | Passou | Passou | Passou | Passou | Memória |
| Compromissos pessoais | Passou | Passou | Passou | Passou | Memória |
| Atléticas | Passou | Passou | Passou | Passou | Memória |
| Atividades acadêmicas | Passou | Passou | Passou | Passou | Memória |

## Banco de dados e persistência

| Verificação | Resultado |
|---|---|
| Inicializar o banco de dados | Passou |
| Inicializar novamente o banco existente | Passou |
| Conferir a existência das sete tabelas esperadas | Passou |
| Recuperar usuário e autenticar em outro processo Java | Passou |
| Recuperar evento em outro processo Java | Passou |
| Recuperar grupo em outro processo Java | Passou |
| Recuperar publicação em outro processo Java | Passou |
| Consultar participação em evento após registro e cancelamento | Passou |
| Consultar participação em grupo após registro e saída | Passou |
| Recuperar alterações de perfil, interesses e referência da foto | Passou |

## Inicialização da aplicação e das telas

A aplicação inicializou o banco e abriu a janela de login.

Os 17 arquivos FXML foram carregados com seus respectivos Controllers. As telas dependentes de autenticação foram carregadas com uma sessão de usuário preparada para teste.

| Tela | Carregamento |
|---|---|
| TelaLogin.fxml | Passou |
| TelaCadastro.fxml | Passou |
| TelaPrincipal.fxml | Passou |
| TelaPerfil.fxml | Passou |
| TelaEventos.fxml | Passou |
| TelaGrupos.fxml | Passou |
| TelaMural.fxml | Passou |
| TelaMonitorias.fxml | Passou |
| TelaMateriais.fxml | Passou |
| TelaAgenda.fxml | Passou |
| TelaAcademica.fxml | Passou |
| TelaAtletica.fxml | Passou |
| TelaModalidades.fxml | Passou |
| TelaEquipes.fxml | Passou |
| TelaCampeonatos.fxml | Passou |
| TelaNoticiasAtletica.fxml | Passou |
| TelaMapa.fxml | Passou |

## Validações

| Verificação | Resultado |
|---|---|
| Rejeitar cadastro com e-mail duplicado | Passou |
| Autenticar com senha correta | Passou |
| Rejeitar autenticação com senha incorreta | Passou |
| Conferir hash e salt da senha armazenados no banco | Passou |
| Evitar participação duplicada em evento | Passou |
| Evitar participação duplicada em grupo | Passou |
| Evitar duplicação dos grupos iniciais ao recriar o Controller | Passou |
| Bloquear edição e exclusão de publicação por outro autor | Passou |
| Bloquear edição e exclusão de monitoria por outro autor | Passou |
| Bloquear edição e exclusão de material por outro autor | Passou |
| Rejeitar material com título vazio | Passou |
| Pesquisar materiais com e sem correspondência | Passou |
| Restringir consulta e alteração de compromisso pessoal ao proprietário | Passou |
| Rejeitar compromisso com término anterior ao início | Passou |
| Verificar sugestão pendente, aprovação, retorno a pendente após edição, rejeição e exclusão | Passou |
| Concluir missão e calcular pontuação | Passou |
| Impedir pontuação repetida pela mesma missão | Passou |
| Separar progresso de missões por usuário | Passou |
| Rejeitar conclusão de missão inexistente | Passou |
| Consultar e filtrar modalidades, equipes, campeonatos e notícias | Passou |
| Buscar, atualizar e excluir registros inexistentes de atlética e atividade acadêmica | Passou |

## Conclusão

As 56 classes compilam, a aplicação inicia e os 17 FXML carregam corretamente.

Os cenários de CRUD executados passaram. A persistência entre processos foi confirmada para usuários, eventos, grupos e publicações.
