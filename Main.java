public class Main {
  
    static class Hotel {
        String nome;
        double avaliacao;

        Hotel(String nome, double avaliacao) {
            this.nome = nome;
            this.avaliacao = avaliacao;
        }
    }

    public static void main(String[] args) {
      
        Hotel[] hoteis = new Hotel[5];
        hoteis[0] = new Hotel("Hotel A", 4.8);
        hoteis[1] = new Hotel("Hotel B", 3.2);
        hoteis[2] = new Hotel("Hotel C", 5.0);
        hoteis[3] = new Hotel("Hotel D", 3.6);
        hoteis[4] = new Hotel("Hotel E", 4.6);

        double somaAvaliacoes = 0;

        System.out.println("Hotéis com avaliação maior que 4.5:");
        for (int i = 0; i < hoteis.length; i++) {
            somaAvaliacoes += hoteis[i].avaliacao;

            if (hoteis[i].avaliacao > 4.5) {
                System.out.println(hoteis[i].nome + " - Avaliação: " + hoteis[i].avaliacao);
            }
        }

        double media = somaAvaliacoes / hoteis.length;
        System.out.println("\nMédia das avaliações: " + media);
    }
}
