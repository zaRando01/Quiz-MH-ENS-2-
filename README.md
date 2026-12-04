# Quiz-MH-ENS-2-

Quiz - Monster Hunter

Sistema simples de perguntas e respostas feito em Java, com o tema do jogo Monster Hunter. O jogador responde 15 perguntas de múltipla escolha e, no final, vê quantas acertou, a porcentagem de acertos e uma mensagem de agradecimento.

Autor
Aluno: Emanuel Dias Correa
Faculdade: UNIFAN
Professor: Brenno Pimenta
O que o sistema faz:
ele cria uma lista com 15 perguntas.
Mostra cada pergunta com as alternativas A, B, C e D.
Lê a resposta do jogador e diz se acertou ou errou.
No final ele mostra:
a quantidade de acertos
a porcentagem de acertos, com 2 casas decimais,
a mensagem de acordo com o desempenho e 
uma mensagem de agradecimento pela participação.
# Temas das perguntas:

As perguntas explicam o básico do jogo para quem nunca jogou:

a empresa e o ano de lançamento;
elementos e tipos de monstros;
armas do caçador;
ajudantes (Palico e Palamute);
itens;
bases (vilas) dos jogos.
Estrutura do código

O projeto tem um arquivo, Main e MH

## Organização

O projeto tem só duas classes. A `Questao` guarda cada pergunta, com o enunciado, as quatro alternativas e a resposta certa. A `Main` cria as 15 perguntas, faz o quiz e mostra o resultado no final.

## O que foi usado

- `ArrayList` para guardar as perguntas
- `for` para passar por cada pergunta
- `if/else` para ver se a resposta está certa
- `switch` para escolher a mensagem final
- `printf` para mostrar a porcentagem com 2 casas decimais


"Com o Java instalado, salve o código como `Main.java` 
Também dá para abrir numa IDE e clicar em Run.
É preciso ter o JDK instalado (versão 8 ou mais nova)."


Como jogar
Leia a pergunta.
Digite a letra da alternativa (A, B, C ou D) e aperte Enter.
Letra maiúscula ou minúscula funciona.
No fim, veja o resultado.
Exemplo de saída
text
==========================================
Aluno: Emanuel Dias Correa
Professor: NOME DO PROFESSOR
Faculdade: UNIFAN
==========================================

 QUIZ - MONSTER HUNTER




