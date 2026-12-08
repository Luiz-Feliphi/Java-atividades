package Lista5;

public class num20 {
    // 20) Utilize modificadores de visibilidade na hierarquia de classes de formas
    //     geométricas para controlar o acesso a métodos e atributos.

    // Forma, Circulo e Retangulo estão no mesmo pacote (Lista5) que esta classe.
    // Por isso ela enxerga public e protected; o private continua bloqueado.

    public static void main(String[] args) {

        Forma c = new Circulo(3);
        Forma r = new Retangulo(2, 5);

        Forma[] formas = {c, r};

        for (Forma f : formas) {
            System.out.println(f); // toString() é public
            System.out.printf("  Area: %.2f | Perimetro: %.2f | id: %d%n",
                    f.calcularArea(), f.calcularPerimetro(), f.getId());
        }

        // protected: liberado aqui porque esta classe está no mesmo pacote (Lista5)
        System.out.println("Nome (protected): " + c.nome + " | " + c.cabecalho());

        // Tudo abaixo está bloqueado pelos modificadores:
        // c.id = 50;                          // ERRO: id has private access in Forma
        // Forma x = new Circulo(1); x.raio = 9; // ERRO: cannot find symbol (o tipo Forma nao tem raio)
        // Circulo cc = (Circulo) c; cc.raio = 2; // ERRO: raio has private access in Circulo
        // Forma y = new Forma("x");            // ERRO: Forma é abstract (e o construtor é protected)
    }
}
