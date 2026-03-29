import java.util.Random;

public class Tweet {

    private String paragrafo;

    public boolean setTweet(String x) {
        if (x != null && x.length() <= 144) {
            this.paragrafo = x.trim();
            return true;
        } else {
            System.out.println("Tweet inválido! Máximo de 144 caracteres.");
            return false;
        }
    }

    public String getTweet() {
        return paragrafo;
    }

    public int qtdCaracteres() {
        return paragrafo.length();
    }

    public int qtdPalavras() {
        if (paragrafo.isEmpty()) return 0;

        String[] palavras = paragrafo.trim().split("\\s+");
        return palavras.length;
    }

    public int qtdFrases() {
        int qtd = 0;

        for (int i = 0; i < paragrafo.length(); i++) {
            char c = paragrafo.charAt(i);

            if (c == '.' || c == '?' || c == '!') {
                qtd++;

                // pula múltiplos sinais seguidos
                while (i + 1 < paragrafo.length() &&
                        (paragrafo.charAt(i + 1) == '.' ||
                                paragrafo.charAt(i + 1) == '?' ||
                                paragrafo.charAt(i + 1) == '!')) {
                    i++;
                }
            }
        }

        return qtd;
    }

    public int pesquisarPalavra(String palavra) {
        if (palavra == null || palavra.isEmpty()) return 0;

        int count = 0;
        String[] palavras = paragrafo.split("\\W+"); // separa por pontuação

        for (String p : palavras) {
            if (p.equalsIgnoreCase(palavra)) {
                count++;
            }
        }

        return count;
    }

    public static String aleatorio() {
        Random random = new Random();
        int tamanho = random.nextInt(1, 145);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < tamanho; i++) {
            char c = (char) random.nextInt(32, 123);
            sb.append(c);
        }

        return sb.toString();
    }
}