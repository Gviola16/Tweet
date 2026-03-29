import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Tweet tt = new Tweet();

        System.out.println("=== Analisador de Tweets ===");

        System.out.print("\nDigite o seu tweet: ");
        String texto = teclado.nextLine();

        if (!tt.setTweet(texto)) {
            return;
        }

        System.out.print("\nDigite a palavra que deseja buscar: ");
        String palavra = teclado.nextLine();

        System.out.println("\n=== Resultado ===");
        System.out.println("Tweet: " + tt.getTweet());
        System.out.println("Caracteres: " + tt.qtdCaracteres());
        System.out.println("Palavras: " + tt.qtdPalavras());
        System.out.println("Frases: " + tt.qtdFrases());
        System.out.println("Ocorrências da palavra: " + tt.pesquisarPalavra(palavra));

        System.out.println("\nTweet aleatório:");
        System.out.println(Tweet.aleatorio());

        teclado.close();
    }
}