package Lista5;

public class num1 {
    // 1) O operador ponto é usado para:
    //    A) atribuir um valor aos atributos do objeto.
    //    B) acrescentar novos comportamentos ao objeto.
    //    C) criar um novo objeto.
    //    D) acessar atributos e métodos públicos de um objeto.

    // RESPOSTA: D
    // O ponto liga o objeto ao que ele tem: objeto.atributo ou objeto.metodo().
    // A é o operador =, C é o new e B não existe (comportamentos são definidos na classe).

    public static void main(String[] args) {

        Lampada1 lampada = new Lampada1(); // new cria o objeto (alternativa C é o new, não o ponto)

        lampada.cor = "Branca";            // ponto acessando um ATRIBUTO público
        lampada.ligar();                   // ponto acessando um MÉTODO público

        System.out.println("Cor: " + lampada.cor);
        System.out.println("Resposta: D) acessar atributos e metodos publicos de um objeto");
    }
}

class Lampada1 {

    public String cor;
    private boolean ligada;

    public void ligar() {
        ligada = true;
        System.out.println("Lampada ligada: " + ligada);
    }
}
