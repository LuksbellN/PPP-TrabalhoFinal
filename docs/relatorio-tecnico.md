# Relatório Técnico - Framework de Quiz

**Disciplina:** Princípios e Padrões de Projetos  
**Autor:** Lucas Belchior  
**Matrícula:** 12311BCC068

## Objetivo

O projeto implementa um framework orientado a objetos para aplicações de quiz de múltipla escolha. O núcleo controla a sequência das perguntas, o registro das respostas, a pontuação e a apresentação do resultado, sem depender de uma tecnologia de interface. Duas aplicações demonstram seu reuso: um Quiz de Programação em Java Swing e um Quiz de Matemática no console para dois jogadores.

## Arquitetura e padrões

O código genérico está no pacote `quiz.framework`; os conteúdos e interfaces concretas ficam em `quiz.aplicacao.programacao` e `quiz.aplicacao.matematica`. O mesmo `quiz-framework.jar` é usado pelas duas aplicações.

- **Template Method:** `Quiz.executar()` define o algoritmo completo e final do jogo. As aplicações implementam apenas `criarPerguntas()`, demonstrando inversão de controle.
- **Strategy:** `EstrategiaPontuacao` desacopla o cálculo dos pontos. O quiz Swing usa `PontuacaoPorAcerto` (+10/0), enquanto o console usa `PontuacaoComPenalidade` (+10/-5).
- **Factory:** `FabricaPerguntas` concentra a criação e valida enunciado, alternativas e resposta correta.
- **Observer:** `Quiz` publica os eventos e cada `Jogador` é um observador. No modo multiplayer, os dois jogadores recebem a mesma pergunta por rodada e mantêm resultados independentes.

## Princípios e extensibilidade

As responsabilidades estão separadas entre domínio, fluxo, pontuação, jogador e exibição (SRP). Novos temas, estratégias ou interfaces podem ser adicionados sem alterar o framework (OCP). O núcleo depende das abstrações `ExibicaoQuiz` e `EstrategiaPontuacao`, e não de Swing ou console (DIP). O framework é caixa-cinza: combina herança no Template Method com composição nas estratégias e interfaces.

## Validação

Testes sem dependências externas verificam a Factory, perguntas, Strategies, fluxo, resultados independentes, adição e remoção de observadores, reinício de execução, estados inválidos e tratamento de entradas incorretas no console. A compilação gera uma única biblioteca reutilizável e executa as duas aplicações sem duplicação de código-fonte do framework.
