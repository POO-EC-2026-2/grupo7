# Relatório de QA — 11/12/2026

## Versão analisada

Branch: `main`.  
Commit: `bc14097`.

Comparação com a versão `1eef26c`, último commit anterior à entrega da etapa 1.

## Novas classes adicionadas

Foram adicionadas quatro classes DAO:

- `CompromissoAcademicoDAO`
- `MaterialEstudoDAO`
- `MissaoDAO`
- `MonitoriaDAO`

Essas classes implementam operações de acesso ao banco para compromissos acadêmicos, materiais de estudo, missões e monitorias.

O projeto passou de 56 para 60 classes Java.

## Alterações nos arquivos existentes

### Persistência

- Atualização de `BancoDados` para incluir as estruturas utilizadas pelos novos DAOs.
- Alterações em `AgendaAcademicaController`, `MaterialEstudoController`, `MissaoController` e `MonitoriaController` para utilizar os respectivos DAOs.
- Ajustes nas entidades relacionadas para permitir a gravação e a recuperação de seus dados.
- Alteração em `EventoDAO`.

### Pacotes e imports

As declarações de pacotes e os imports internos foram padronizados para utilizar:

- `src.Model`
- `src.Controller`
- `src.View`

A mudança adapta a organização dos pacotes para considerar a pasta principal do repositório como raiz do projeto.

### Interfaces e recursos

- Atualização das referências `fx:controller` nos 17 arquivos FXML para utilizar `src.Controller`.
- Ajustes nos caminhos absolutos de carregamento das telas e imagens.
- Atualização de `TelaPrincipalFX` para utilizar os novos caminhos.

## Verificações realizadas

| Verificação | Resultado |
|---|---|
| Compilação conjunta das 60 classes Java com Java 21 e dependências configuradas | Passou |
| Busca por declarações antigas `package Model`, `package Controller` e `package View` | Nenhuma encontrada |
| Busca por imports internos antigos sem `src.` | Nenhum encontrado |
| Verificação da estrutura XML dos 17 FXML | Passou |
| Verificação das referências aos Controllers nos 17 FXML | Todas correspondem a classes existentes |
| Verificação dos caminhos absolutos de recursos identificados no código | Nenhum arquivo ausente encontrado |

A compilação apresentou apenas um aviso de uso de API obsoleta em `TelaAgendaController`, sem impedir sua conclusão.

## Teste manual no BlueJ

Foi extraído o zip da main, aberto em "Abrir projeto não BlueJ" e, compiladas todas as classes, executada "TelaPrincipalFX"

A compilação e execução do projeto pela pasta principal, sem a necessidade de abrir diretamente a pasta "src", foi exitosa.

## Conclusão

Falha de compilação mencionada no feedback da Etapa 1 e na issue de 10/12 resolvida.
