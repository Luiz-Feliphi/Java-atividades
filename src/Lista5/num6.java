package Lista5;

public class num6 {
    // 6) Um método de uma classe,
    //    A) é sempre público;
    //    B) é sempre privado;
    //    C) é sempre protected;
    //    D) pode ser público ou protected, mas não private
    //    E) pode ser público, protected ou private.
    // (no PDF o número aparece como "6. 7.", erro de digitação da lista)

    // RESPOSTA: E
    // Também pode ficar sem modificador (o "padrão", visível só no pacote).

    public static void main(String[] args) {

        Calculadora6 calc = new Calculadora6();

        System.out.println("public:    " + calc.somar(2, 3));
        System.out.println("protected: " + calc.subtrair(5, 2)); // ok: mesmo pacote
        // calc.validar(1);   // ERRO: validar(int) has private access in Calculadora6

        System.out.println("Resposta: E) pode ser publico, protected ou private");
    }
}

class Calculadora6 {

    public int somar(int a, int b) {
        validar(a);
        return a + b;
    }

    protected int subtrair(int a, int b) {
        return a - b;
    }

    private void validar(int n) { // só a própria classe usa
        if (n < 0) {
            System.out.println("Numero negativo: " + n);
        }
    }
}
