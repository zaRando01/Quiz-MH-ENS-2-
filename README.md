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

Classe	Função
Questao	Guarda o enunciado, as quatro alternativas e a resposta correta.
Main	Cria as perguntas no método criarQuestoes(), mostra o cabeçalho, faz o quiz e calcula o resultado.
Conceitos usados
Collections: List com ArrayList para guardar as questões.
Repetição: for para percorrer as perguntas.
Condicional: if / else para conferir a resposta.
Switch: escolhe a mensagem final conforme o número de acertos.
Formatação: printf("%.2f") para mostrar a porcentagem com 2 casas decimais.
Como executar

É preciso ter o JDK instalado (versão 8 ou mais nova).

Salve o código no arquivo Main.java.
Abra o terminal na pasta do arquivo.
Compile:
bash
javac Main.java
Execute:
bash
java Main

Também dá para abrir o arquivo em uma IDE (IntelliJ, VS Code ou Eclipse) e clicar em Run no método main.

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

1) Monster Hunter é um jogo de videogame em que você é um caçador que enfrenta monstros gigantes. Qual empresa criou esse jogo?
A) Konami
B) Square Enix
C) Capcom
D) Bandai Namco
Resposta: c
Acertou!

...

Acertos: 13 de 15
Porcentagem: 86,67%
Muito bom!
Obrigado por participar do Quiz!



