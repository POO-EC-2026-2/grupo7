# Relatório de QA — 02/12/2026

Continuação do relatório de 30/11/2026.

Análise a partir do commit 244a962,
até a versão 50fda3b da branch main.

## Adições

### Banco de dados — commit 56946db

Foram adicionadas as classes:

- BancoDados
- ConexaoBanco
- SegurancaSenha
- UsuarioDAO
- GrupoDAO
- EventoDAO

Essas classes disponibilizam a criação das tabelas, a conexão com
SQLite, o tratamento de senhas e a persistência de usuários,
grupos e eventos.

### Novos Models — commit a96c8ce

Foram adicionadas as classes:

- Campeonato
- Campus
- CompromissoAcademico
- Equipe
- MaterialEstudo
- Missao
- Modalidade
- Monitoria
- NoticiaAtletica
- PontoInteresse
- Publicacao

### Persistência de publicações — commit 8226ed2

Foi adicionada a classe PublicacaoDAO.

### Novos Controllers — commit dadb22c

Foram adicionadas as classes:

- AgendaAcademicaController
- CampeonatoController
- CampusController
- EquipeController
- MaterialEstudoController
- MissaoController
- ModalidadeController
- MonitoriaController
- NoticiaAtleticaController
- PublicacaoController

### Interfaces e inicialização — commit 2348043

Foram adicionados:

- TelaPrincipalFX.java
- TelaCadastro.fxml
- TelaEventos.fxml
- TelaGrupos.fxml
- TelaLogin.fxml
- TelaPerfil.fxml

## Compilação

| Verificação | Resultado |
|---|---|
| Compilação conjunta dos 39 arquivos Java disponíveis | Falhou: uma referência não resolvida |
| Compilação dos 38 arquivos Java, excluindo CampusController | Passou |

### Bloqueio encontrado

CampusController utiliza:

TelaLoginController.getUsuarioController().listarUniversidades()

A classe TelaLoginController ainda não está no repositório, por isso, a compilação completa apresenta erro de símbolo não encontrado.

## Testes de banco de dados e CRUD

| Bloco | Verificação realizada | Resultado |
|---|---|---|
| BancoDados | Inicializar duas vezes e conferir a existência das sete tabelas | Passou |
| Usuário | Cadastrar, consultar, atualizar perfil e interesses, excluir e confirmar ausência | Passou |
| Usuário | Rejeitar cadastro com e-mail já utilizado | Passou |
| Autenticação | Aceitar senha correta e rejeitar senha incorreta | Passou |
| Senha | Conferir hash e salt armazenados e verificar a senha | Passou |
| Evento | Cadastrar, consultar, atualizar, excluir e confirmar ausência | Passou |
| Participação em evento | Inscrever, impedir repetição e cancelar participação | Passou |
| Grupo | Cadastrar, consultar, atualizar, excluir e confirmar ausência | Passou |
| Participação em grupo | Participar, conferir ausência de duplicação e sair | Passou |
| Grupos iniciais | Criar outro Controller sem duplicar os grupos iniciais | Passou |
| Publicação | Cadastrar, consultar, atualizar, excluir e confirmar ausência | Passou |
| Autoria de publicação | Impedir edição e exclusão por outro autor | Passou |

## Persistência entre execuções

Foram cadastrados um usuário, um evento, um grupo e uma publicação.
Em seguida, o primeiro processo Java foi encerrado e outro foi iniciado,
utilizando o mesmo banco de teste.

| Verificação no segundo processo | Resultado |
|---|---|
| Autenticar o usuário anteriormente cadastrado | Passou |
| Consultar o evento anteriormente cadastrado | Passou |
| Consultar o grupo anteriormente cadastrado | Passou |
| Consultar a publicação anteriormente cadastrada | Passou |

Os registros permaneceram disponíveis após o encerramento do primeiro
processo, confirmando a persistência dos dados testados.

## Testes dos novos blocos em memória

| Bloco | Verificação realizada | Resultado |
|---|---|---|
| Monitoria | CRUD e bloqueio de edição/exclusão por outro autor | Passou |
| Material de estudo | CRUD, pesquisa e rejeição de título obrigatório vazio | Passou |
| Material de estudo | Bloquear edição e exclusão por outro autor | Passou |
| Agenda pessoal | CRUD e isolamento dos compromissos entre usuários | Passou |
| Agenda pessoal | Rejeitar término anterior ao início | Passou |
| Sugestões acadêmicas | Criar como PENDENTE, aprovar e disponibilizar na agenda coletiva | Passou |
| Sugestões acadêmicas | Editar, retornar a PENDENTE, retirar da agenda coletiva, rejeitar e excluir | Passou |
| Missões | Concluir uma única vez, conferir pontos e separar progresso por usuário | Passou |
| Missões | Rejeitar conclusão de missão inexistente | Passou |
| Modalidades | Consultar, filtrar e retornar lista vazia para pesquisa sem resultado | Passou |
| Equipes | Consultar, filtrar e retornar lista vazia para pesquisa sem resultado | Passou |
| Campeonatos | Consultar, filtrar e retornar lista vazia para pesquisa sem resultado | Passou |
| Notícias | Consultar, filtrar e retornar lista vazia para pesquisa sem resultado | Passou |

## Verificação das interfaces

Os cinco arquivos FXML foram analisados e possuem estrutura XML válida.

Entretanto, eles referenciam Controllers ainda ausentes:

| Interface | Classe ausente |
|---|---|
| TelaCadastro.fxml | TelaCadastroController |
| TelaEventos.fxml | TelaEventosController |
| TelaGrupos.fxml | TelaGruposController |
| TelaLogin.fxml | TelaLoginController |
| TelaPerfil.fxml | TelaPerfilController |

A execução das telas e sua integração com os Controllers não foram
validadas e permanecem bloqueadas por essas dependências.

## Conclusão

Os cenários funcionais executados passaram, incluindo CRUD e persistência
de usuários, eventos, grupos e publicações.
O bloqueio do relatório anterior relacionado aos DAOs foi resolvido.
A aplicação completa ainda não está aprovada para execução integrada,
pois faltam os Controllers das telas, incluindo TelaLoginController,
também necessário para compilar CampusController.