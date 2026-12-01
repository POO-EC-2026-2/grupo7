\# Relatório de QA — 30/11/2026



\## O que foi adicionado



No commit a9c704a, foram adicionadas as classes Model:

\- Usuario

\- Grupo

\- Evento

\- Atletica

\- AtividadeAcademica



No commit 4cdfed8, foram adicionadas as classes Controller:

\- UsuarioController

\- GrupoController

\- EventoController

\- AtleticaController

\- AtividadeAcademicaController



Os demais commits (até 244a962) alteraram formatação e comentários.



\## Compilação



Na versão adb4a8f, foram realizadas:

\- Revisão das alterações do código.

\- Compilação dos cinco Models.

\- Compilação dos Models junto de AtleticaController e

&#x20; AtividadeAcademicaController.

\- Tentativa de compilação conjunta de todas as classes disponíveis.



\## Resultados



| Verificação | Resultado |

|---|---|

| Compilação dos cinco Models | Passou |

| Models + Controllers de atlética e atividade acadêmica | Passou |

| Compilação completa | Falhou: nove erros |



\## Problema encontrado



As classes UsuarioController, GrupoController e EventoController

dependem de classes DAOs que estão pendentes:



\- UsuarioDAO

\- GrupoDAO

\- EventoDAO



Cada DAO ausente gerou três erros: na importação, na declaração

do atributo e na instanciação, resultando nos 9 erros mencionados.



\## Verificação funcional de CRUD



Foram avaliadas as classes AtleticaController e AtividadeAcademicaController,

junto aos respectivos Models.



| Verificação | Atlética | Atividade acadêmica |

|---|---|---|

| Cadastrar e conferir inclusão na lista | Passou | Passou |

| Consultar e conferir os dados | Passou | Passou |

| Atualizar e consultar os novos dados | Passou | Passou |

| Excluir e confirmar ausência | Passou | Passou |

| Buscar, atualizar e excluir registro inexistente | Passou | Passou |



