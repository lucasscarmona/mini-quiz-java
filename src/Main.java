// ================================================================================================================
// Aluno: Lucas Carmona Fernandes | Turma: 4º ADS Noturno | Disciplina: POO
// Programa: Mini-Quiz
// Descrição: Realiza um quiz de 3 perguntas, calcula a porcentagem de acertos e exibe uma mensagem personalizada.
// ================================================================================================================
import java.util.Scanner;

public class Main {

    // Este método avalia a pontuação e retorna a mensagem final correspondente.
    public static String obterMensagemFinal(int acertos) {
        if (acertos <= 1) {
            return "Poxa, você precisa estudar um pouco mais sobre conhecimentos gerais!";
        } else if (acertos == 2) {
            return "Muito bom! Quase alcançou a perfeição.";
        } else {
            return "Excelente! Você gabaritou o quiz, parabéns!";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int acertos = 0;
        int totalPerguntas = 3;

        // Arrays contendo as perguntas, alternativas e o gabarito
        String[] perguntas = {
                "1. Qual é o maior planeta do nosso sistema solar?",
                "2. Quem pintou a Mona Lisa?",
                "3. Qual é a fórmula química da água?"
        };

        String[][] alternativas = {
                {"A) Terra", "B) Marte", "C) Júpiter", "D) Saturno"},
                {"A) Vincent van Gogh", "B) Leonardo da Vinci", "C) Pablo Picasso", "D) Michelangelo"},
                {"A) H2O", "B) CO2", "C) NaCl", "D) O2"}
        };

        String[] gabarito = {"C", "B", "A"};

        System.out.println("=== BEM-VINDO AO MINI-QUIZ ===");
        System.out.println("Responda com A, B, C ou D.");

        // O laço percorre as 3 perguntas do quiz.
        for (int i = 0; i < totalPerguntas; i++) {
            System.out.println("\n" + perguntas[i]);

            // Exibe as alternativas da pergunta atual
            for (int j = 0; j < 4; j++) {
                System.out.println(alternativas[i][j]);
            }

            System.out.print("Sua resposta: ");
            String respostaUsuario = scanner.nextLine().toUpperCase().trim();

            // Uso do tipo boolean para validar a resposta
            boolean respostaCorreta = respostaUsuario.equals(gabarito[i]);

            // Condicional para verificar se o usuário acertou a questão
            if (respostaCorreta) {
                System.out.println("-> Resposta Correta!");
                acertos++;
            } else {
                System.out.println("-> Resposta Incorreta! O certo era a alternativa " + gabarito[i]);
            }
        }

        // CÁLCULO E EXIBIÇÃO DOS RESULTADOS

        double porcentagem = ((double) acertos / totalPerguntas) * 100;

        System.out.println("\n==============================");
        System.out.println("         RESULTADO FINAL      ");
        System.out.println("==============================");

        // Exibe total de acertos e a porcentagem formatada
        System.out.println("Total de acertos: " + acertos + " de " + totalPerguntas);
        System.out.printf("Porcentagem: %.1f%%\n", porcentagem);

        // Chama o método estático para pegar a mensagem baseada na pontuação
        String mensagem = obterMensagemFinal(acertos);
        System.out.println("Mensagem: " + mensagem);

        scanner.close();
    }
}
