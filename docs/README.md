SA1 – Controle de solicitações internas

SENAI · Curso Técnico em Desenvolvimento de Sistemas · UC de Programação de Aplicativos
Tema de foco: Programação Orientada a Objetos (POO)
Integrantes — Nicole Eduarda Lima Almeida
Turma e unidade — TDS EAD DR Celso Chaururi · Turno — Noturno
Data de entrega — 08/12/2026



1\. Objetivo

Na fábrica descrita na atividade, os pedidos de manutenção, TI e outros serviços chegam por mensagem, telefone ou planilha. Quando alguém quer saber como ficou um chamado, precisa procurar a informação em vários lugares. A ideia do projeto é reunir esses pedidos para que a equipe consiga ver quem pediu o serviço, quem assumiu o atendimento e como o problema foi resolvido.

Nesta primeira versão, o sistema está voltado para chamados de TI e funciona pelo terminal. A ideia é que ele possa ser ampliado futuramente para atender outros tipos de solicitação.


2\. Tecnologias e requisitos

- Linguagem: Java.
- Ambiente de desenvolvimento: Visual Studio Code.
- JDK utilizado no desenvolvimento: Java 25.
- Extensão Extension Pack for Java instalada no VS Code.



3\. Como executar

  1. Abra a pasta SA1_Solicitacoes no VS Code.
  2. Abra o arquivo src/main/java/br/senai/solicitacoes/app/Main.java.
  3. Clique em Run, acima do método main.
  4. O menu do sistema será exibido no terminal. Escolha uma das opções disponíveis:
     - 1 – Abrir chamado.
     - 2 – Atualizar status.
     - 3 – Listar chamados.
     - 4 – Ver histórico.
     - 0 – Sair.



4\. Estrutura do projeto

- src/main/java/br/senai/solicitacoes/app/: contém as classes Main, Solicitacao, SolicitacaoTI e GerenciadorSolicitacoes.
- src/main/java/br/senai/solicitacoes/model/: contém o enum Status.
- src/main/java/br/senai/solicitacoes/service/: pasta reservada para futuras implementações.
- docs/: contém o README e a documentação do projeto.
- docs/Evidencias/: contém os prints de execução do sistema.



5\. Modelagem

5.1. Classes e responsabilidades
- Main: apresenta o menu e recebe as informações digitadas pelo usuário.
- Solicitacao: classe abstrata que reúne os dados comuns aos chamados, como ID, título, solicitante, status e histórico.
- SolicitacaoTI: representa os chamados de TI, acrescentando o equipamento e definindo um prazo de atendimento de 8 horas.
- GerenciadorSolicitacoes: realiza o cadastro, a busca, a listagem e a atualização dos chamados.
- Status: enum que define os possíveis estados de uma solicitação.

5.2. Regras do domínio
- O título, o nome do solicitante e o equipamento são obrigatórios.
- Cada chamado recebe um ID gerado automaticamente.
- Toda solicitação começa com o status Aberta.
- Os status disponíveis são Aberta, Em atendimento, Pausada, Concluída e Cancelada.
- As alterações de status são registradas no histórico, com a observação informada, caso exista.
- Chamados concluídos ou cancelados não podem ter o status alterado novamente.
- Os chamados são armazenados em memória durante a execução do programa.



6\. Demonstração do funcionamento
O usuário pode abrir um chamado informando o título, o nome do solicitante e o equipamento. Depois do cadastro, é possível acompanhar o chamado pela listagem, atualizar seu status e consultar o histórico pelo ID.

O sistema também apresenta mensagens de erro quando os campos obrigatórios não são preenchidos ou quando há uma tentativa de alterar o status de um chamado finalizado.



7\. Evidências
Os cinco prints disponíveis na pasta docs/Evidencias/ demonstram:
- A abertura de um chamado com os dados obrigatórios preenchidos.
- A tentativa de cadastro com campos vazios.
- A listagem de um chamado em atendimento.
- A consulta do histórico de alterações e observações.
- O bloqueio de uma tentativa de reabertura de um chamado concluído.



8\. Melhorias futuras
- Adicionar outros tipos de solicitação, como manutenção.
- Implementar o cadastro de solicitantes e atendentes.
- Aprimorar as regras de transição entre os status.
- Adicionar armazenamento permanente dos chamados.



9\. Referências
- Material da UC de Programação de Aplicativos – UC 05 Momento Descritivo Prático – SA01, disponibilizado pelo SENAI.