package Lista5;

public class num4 {
    // 4) O que são ATRIBUTOS de uma classe? E o que são MÉTODOS?

    // ATRIBUTOS: são as variáveis declaradas dentro da classe. Representam as
    // características e o estado do objeto (dados). Ex.: nome, idade, saldo.
    // Cada objeto criado tem a sua própria cópia dos valores dos atributos.
    //
    // MÉTODOS: são os blocos de código declarados dentro da classe. Representam o
    // comportamento do objeto (o que ele faz) e normalmente usam ou alteram os
    // atributos. Ex.: depositar(), sacar(), getNome().

    public static void main(String[] args) {

        Cachorro4 rex = new Cachorro4("Rex", 3);
        Cachorro4 bob = new Cachorro4("Bob", 5);

        // cada objeto tem os seus próprios valores de atributos
        rex.latir();
        bob.latir();

        rex.fazerAniversario(); // o método altera o atributo idade
        rex.latir();
    }
}

class Cachorro4 {

    // ATRIBUTOS (dados / estado)
    private String nome;
    private int idade;

    public Cachorro4(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // MÉTODOS (comportamentos)
    public void latir() {
        System.out.println(nome + " (" + idade + " anos): Au au!");
    }

    public void fazerAniversario() {
        idade++;
    }
}
