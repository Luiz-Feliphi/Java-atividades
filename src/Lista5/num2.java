package Lista5;

public class num2 {
    // 2) Enumere as classes conceituais nos seguintes cenários:
    //    a) "Em uma biblioteca os exemplares de livros são emprestados aos usuários.
    //        É possível ainda fazer uma reserva, se um livro não estiver disponível".
    //    b) Em um posto de gasolina os carros são abastecidos de gasolina, álcool ou diesel
    //       nas bombas apropriadas. Enumere alguns atributos (mínimo de três) da classe
    //       Abastecimento.

    // Classes conceituais são os substantivos importantes do cenário.
    //
    // a) Biblioteca, Livro (a obra), Exemplar (cada cópia física), Usuario,
    //    Emprestimo e Reserva.
    //
    // b) Classes: Posto, Carro, Bomba, Combustivel, Abastecimento.
    //    Atributos de Abastecimento: dataHora, combustivel, quantidadeLitros,
    //    precoPorLitro, valorTotal (litros x preço), bomba e carro.

    public static void main(String[] args) {

        System.out.println("a) Classes conceituais da biblioteca:");
        String[] classesBiblioteca = {"Biblioteca", "Livro", "Exemplar", "Usuario", "Emprestimo", "Reserva"};
        for (String c : classesBiblioteca) {
            System.out.println("   - " + c);
        }

        System.out.println("b) Classes conceituais do posto: Posto, Carro, Bomba, Combustivel, Abastecimento");

        Abastecimento2 a = new Abastecimento2("07/12/2026 10:30", "Gasolina", 40, 6.29, 3);
        a.mostrar();
    }
}

class Abastecimento2 {

    private String dataHora;
    private String combustivel;      // gasolina, alcool ou diesel
    private double quantidadeLitros;
    private double precoPorLitro;
    private int numeroBomba;

    public Abastecimento2(String dataHora, String combustivel, double quantidadeLitros,
                          double precoPorLitro, int numeroBomba) {
        this.dataHora = dataHora;
        this.combustivel = combustivel;
        this.quantidadeLitros = quantidadeLitros;
        this.precoPorLitro = precoPorLitro;
        this.numeroBomba = numeroBomba;
    }

    public double getValorTotal() {
        return quantidadeLitros * precoPorLitro;
    }

    public void mostrar() {
        System.out.println("   Abastecimento em " + dataHora + " na bomba " + numeroBomba);
        System.out.printf("   %.1f litros de %s a R$ %.2f = R$ %.2f%n",
                quantidadeLitros, combustivel, precoPorLitro, getValorTotal());
    }
}
