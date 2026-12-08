package Lista5;

public class num8 {
    // 8) Na programação orientada a objetos, dados e funções comuns a todos os objetos de
    //    um mesmo tipo são definidos em:
    //    A) um método.   B) uma classe.   C) uma função.   D) uma variável.

    // RESPOSTA: B
    // A classe é o molde: define os atributos (dados) e os métodos (funções) que
    // todos os objetos daquele tipo terão.

    public static void main(String[] args) {

        // os dois objetos seguem o mesmo molde (a classe Aluno8)
        Aluno8 a1 = new Aluno8("Luiz", 8.5);
        Aluno8 a2 = new Aluno8("Maria", 5.0);

        a1.mostrarSituacao();
        a2.mostrarSituacao();

        System.out.println("Resposta: B) uma classe");
    }
}

class Aluno8 {

    private String nome;  // dado comum a todo Aluno8
    private double nota;

    public Aluno8(String nome, double nota) {
        this.nome = nome;
        this.nota = nota;
    }

    public void mostrarSituacao() { // função comum a todo Aluno8
        System.out.println(nome + ": " + (nota >= 6 ? "Aprovado" : "Reprovado"));
    }
}
