package Lista5;

public class num9 {
    // 9) O modificador de visibilidade ______ (public, protected, private), quando usado,
    //    faz com que atributos e métodos possam ser vistos somente dentro da classe onde
    //    eles foram definidos.

    // RESPOSTA: private

    public static void main(String[] args) {

        Senha9 s = new Senha9("1234");

        // System.out.println(s.valor);   // ERRO: valor has private access in Senha9
        System.out.println("Senha 0000 confere? " + s.confere("0000"));
        System.out.println("Senha 1234 confere? " + s.confere("1234"));

        System.out.println("Resposta: private");
    }
}

class Senha9 {

    private String valor; // só a classe Senha9 enxerga

    public Senha9(String valor) {
        this.valor = valor;
    }

    public boolean confere(String tentativa) {
        return valor.equals(tentativa); // aqui dentro pode usar o private
    }
}
