3) Decisões de modelagem
1. Problema e recorte adotado
Nesta primeira versão, optei por focar nos chamados de TI, com as funções básicas de cadastro,
consulta e acompanhamento. O banco de dados, a interface gráfica e a autenticação ficaram para
depois, já que o foco inicial é desenvolver a estrutura do sistema e suas regras



2. Principais decisões OO

    2.1. Responsabilidades e coesão
Separei a parte do menu das classes que representam e gerenciam os chamados. Assim, a Main fica
responsável pela interação com o usuário, enquanto Solicitacao e SolicitacaoTI guardam os dados e o
GerenciadorSolicitacoes organiza os chamados.

    2.2. Extensibilidade (evolução)
A classe Solicitacao concentra as informações que os chamados têm em comum. Dessa forma, será
possível criar outros tipos de solicitação, como manutenção, sem precisar repetir toda a estrutura.
Também utilizei um enum para manter os status padronizados.

    2.3. Padrões/estratégias
Nesta versão, não foi utilizado um padrão de projeto específico.



3. Pontos de melhoria futuro
Adicionar outros tipos de chamados, cadastrar solicitantes e atendentes, melhorar as regras de
mudança de status e salvar os dados de forma permanente.