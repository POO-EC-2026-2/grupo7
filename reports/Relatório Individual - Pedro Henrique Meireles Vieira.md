# Relatório individual — Etapa 1

**Discente:** Pedro Henrique Meireles Vieira  
**Matrícula:** 202600678  
**Grupo:** Grupo 7 — CampusHub  
**Função:** Arquiteto de Software / QA testes

## 1. Introdução ao projeto

O CampusHub é um protótipo de plataforma universitária digital que busca unir a vida acadêmica e social no mesmo ambiente. Usamos JavaFX para desenvolver uma interface que simule visualmente e funcionalmente um aplicativo mobile.

Nosso protótipo apresenta módulos como perfil, mural, eventos, grupos, agenda, monitorias, materiais, atlética e mapa universitário.

O que motivou essa ideia foi principalmente uma ausência de integração social e acadêmica, pois percebe-se o foco apenas em um desses âmbitos na maioria das plataformas. Por exemplo, enquanto a proposta do Instagram é primordialmente social, a do SIGAA já é majoritariamente acadêmica. Nossa ideia é mesclar ambas as propostas em um mesmo ambiente.

## 2. Funções atribuídas

### Contribuições à parte

Vale mencionar que o projeto já estava encaminhado antes da criação do repositório `grupo7`.

Antes da criação, não estávamos seguindo à risca a divisão de cargos estabelecida. Nesse período, todos os integrantes contribuíram tanto no back-end quanto no front-end do projeto.

Minha contribuição individual nesse período, que converge com o meu cargo estabelecido, foi, em suma, ajudar na estruturação do projeto, pensando em quais entidades poderíamos incluir e nos métodos e atributos contidos nessas entidades.

Fora isso, contribuí também auxiliando os meninos na padronização das classes e na comunicação entre front-end e back-end. Foi nesse ponto que houve maior programação conjunta e discussões em chamada a respeito das classes Controller do nosso projeto, responsáveis pela conexão entre View e Model.

### 2.1. Arquitetura

Após a criação do repositório, decidimos dividir nossos commits de acordo com o que faria mais sentido tendo em vista o cargo de cada um.

Nesse período, foquei na listagem dos casos de uso principais para o CampusHub, que ainda não havia documentado, com o intuito de esclarecer os obstáculos da nossa aplicação e com o que precisaríamos lidar.

Tendo criado uma lista de 14 casos de uso, criei diagramas em PlantUML para cada caso, dividindo alguns casos em mais de um diagrama para facilitar o entendimento.

Os diagramas seguem uma estrutura simples que consiste em exemplificar uma sequência de ações do usuário e como a interface do CampusHub responde às suas interações. Eles são divididos em duas raias: Usuário e CampusHub.

#### Exemplo: caso de uso 1 — Cadastrar conta

![Diagrama do caso de uso 1 — Cadastrar conta](https://github.com/POO-EC-2026-2/grupo7/blob/main/docs/Diagramas/caso1/cadastro.png?raw=true)

 Arquivo [cadastro.uml](https://github.com/POO-EC-2026-2/grupo7/blob/main/docs/Diagramas/caso1/cadastro.uml):

```plantuml
@startuml
title Caso de uso 1 — Cadastrar conta

|Usuário|
start
:Abrir tela de cadastro;
:Preencher nome, e-mail, senha, universidade e curso;

repeat
  |Usuário|
  :Clicar em "Criar conta";

  |CampusHub|
  if (Todos os campos obrigatórios\nestão preenchidos?) then (Sim)

    if (O formato do e-mail é válido?) then (Sim)

      if (A senha possui pelo menos\n6 caracteres?) then (Sim)

        :Tentar cadastrar o usuário;

        if (E-mail já cadastrado?) then (Sim)
          :Exibir "Este e-mail já está cadastrado.";
        else (Não)
          :Armazenar dados, hash e salt da senha;
          :Abrir tela de login;
          stop
        endif

      else (Não)
        :Exibir "A senha deve ter\npelo menos 6 caracteres.";
      endif

    else (Não)
      :Exibir "Digite um e-mail válido.";
    endif

  else (Não)
    :Exibir "Preencha todos os campos.";
  endif

  |Usuário|
  :Corrigir os dados e tentar novamente;

repeat while ()

@enduml
```

A documentação está disponível nos seguintes caminhos do repositório:

- [docs/casos-de-uso.md](https://github.com/POO-EC-2026-2/grupo7/blob/main/docs/casos-de-uso.md): diagramas reunidos em um só arquivo.
- [docs/lista-casos-de-uso.md](https://github.com/POO-EC-2026-2/grupo7/blob/main/docs/lista-casos-de-uso.md): lista dos casos de uso.
- [docs/Diagramas](https://github.com/POO-EC-2026-2/grupo7/tree/main/docs/Diagramas): diagramas e seus códigos.

Esse trajeto foi realizado na branch `arquitetura` do nosso repositório.

**Commit mais relevante:** [f860701](https://github.com/POO-EC-2026-2/grupo7/commit/f860701) — união dos diagramas dos casos de uso em um Markdown.

### 2.2. QA / testes

Na parte de testes, foquei na conferência da compilação das classes Java, tanto individualmente quanto em conjunto com as demais, na conferência do CRUD das principais entidades e na persistência dos dados.

Mesclei testes manuais, em que eu mesmo testava a compilação das classes e o CRUD criando objetos no BlueJ e chamando métodos, com testes executados com auxílio de IA.

Com o projeto completo, rodei a TelaPrincipalFX e executei testes manuais na aplicação final.

Os testes foram resumidos em relatórios em Markdown, inicialmente manejados na branch `testes` e incorporados à `main` por merge.

Os relatórios 1 e 2 resumem os testes aplicados aos commits do dia em que foram produzidos. Suas pendências foram mencionadas em issues que criei e atribuí ao nosso líder.

O relatório final provém dos testes do projeto final referente a esta etapa 1.

Os relatórios estão disponíveis em:

- [Relatório 1](https://github.com/POO-EC-2026-2/grupo7/blob/main/docs/testes/relatorio1.md).
- [Relatório 2](https://github.com/POO-EC-2026-2/grupo7/blob/main/docs/testes/relatorio2.md).
- [Relatório final](https://github.com/POO-EC-2026-2/grupo7/blob/main/docs/testes/relatoriofinal.md).

**Commit mais relevante:** [0b1282c](https://github.com/POO-EC-2026-2/grupo7/commit/0b1282c) — adição do relatório final.

## 3. Conclusão

Acredito que, considerando o tempo de trabalho, atingimos um resultado satisfatório. Como protótipo, o CampusHub atual representa bem a nossa ideia primordial de um aplicativo para celular que explora a integração da vida social e acadêmica em um só ambiente.

### 3.1. No que agreguei

Consegui auxiliar os meninos no direcionamento do projeto e na comunicação entre os cargos, dando um norte a ser seguido, muito por conta da análise dos casos de uso, mas também da perspectiva dos testes.

### 3.2. O que aprendi

Durante o projeto, pude me aprofundar na estrutura MVC, entendendo a comunicação entre o front-end e o back-end de um projeto. Analisando os testes manuais, percebi também a importância de um CRUD sólido e como é fundamental compreender o armazenamento em memória e a persistência dos dados em banco.

Já na parte da arquitetura, devido à grande quantidade de diagramas, me limitei a uma estrutura em UML mais simples. Acredito, porém, que os diagramas são satisfatórios para a sua proposta: permitir o entendimento do fluxo de atividades possíveis para um usuário do nosso aplicativo e de como a interface responde às suas interações.

Fora isso, aprendi mais sobre o uso do Git e GitHub e o manejo de branches.