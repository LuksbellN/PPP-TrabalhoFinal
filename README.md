# Framework de Quiz

Trabalho final da disciplina Princípios e Padrões de Projetos.

**Aluno:** Lucas Belchior  
**Matrícula:** 12311BCC068

O projeto contém um framework simples para quizzes de múltipla escolha e duas aplicações que usam o mesmo código:

- Quiz de Programação com interface Java Swing;
- Quiz de Matemática no console para dois jogadores.

## Estrutura

- `framework`: classes genéricas do quiz;
- `aplicacoes/programacao`: aplicação com Swing;
- `aplicacoes/matematica`: aplicação de console;
- `testes`: testes feitos sem bibliotecas externas;
- `docs`: relatório técnico e roteiro da apresentação;
- `scripts`: comandos para compilar, testar e executar.

O projeto utiliza apenas o JDK 17. Não é necessário instalar Maven, Gradle, JUnit ou outro framework.

## Padrões utilizados

- **Template Method:** `Quiz.executar()` define a ordem de execução do jogo. Cada aplicação fornece suas perguntas em `criarPerguntas()`.
- **Strategy:** `EstrategiaPontuacao` permite trocar a regra de pontuação.
- **Factory:** `FabricaPerguntas` centraliza a criação e a validação das perguntas.
- **Observer:** o quiz notifica os jogadores cadastrados. No quiz de Matemática, os dois jogadores participam da mesma rodada.

O framework depende das interfaces `ExibicaoQuiz` e `EstrategiaPontuacao`. Por isso, ele não possui código de Swing ou console.

## Como testar

É necessário ter o JDK 17 ou superior disponível no `PATH`.

No PowerShell, execute:

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\testar.ps1
```

Esse comando compila o projeto, gera `build/quiz-framework.jar` e executa os testes.

## Como executar

Quiz de Programação:

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\executar-programacao.ps1
```

Quiz de Matemática:

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\executar-matematica.ps1
```

No quiz de Matemática, cada pergunta é respondida pelos dois jogadores antes da próxima rodada. A tela é limpa depois de cada resposta para que um jogador não veja a resposta do outro.

## Como criar outro quiz

Para criar outro tema, basta:

1. criar uma classe que estenda `Quiz`;
2. implementar `criarPerguntas()` com `FabricaPerguntas`;
3. escolher uma `EstrategiaPontuacao`;
4. implementar ou reutilizar uma `ExibicaoQuiz`;
5. cadastrar os jogadores e chamar `executar()`.

Não é necessário modificar o pacote `quiz.framework`.
