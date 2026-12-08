package Lista5;

public class num12 {
    // 12) A respeito do construtor default de uma classe em Java, pode-se afirmar que:
    //     A) toda classe em Java tem um construtor default
    //     B) a classe tem de ter pelo menos um construtor definido para ter um construtor default
    //     C) uma classe tem um construtor default se ela não define nenhum outro construtor
    //     D) toda classe em Java herda um construtor default da classe Object
    //     E) a linguagem Java não tem o conceito de um construtor default

    // RESPOSTA: C
    // Assim que você escreve qualquer construtor, o compilador deixa de criar o padrão
    // (A e B estão erradas). Construtores não são herdados (D está errada) e o conceito
    // existe em Java (E está errada).

    public static void main(String[] args) {

        SemConstrutor12 a = new SemConstrutor12();      // ok: o Java criou o construtor default

        ComConstrutor12 b = new ComConstrutor12("Luiz");
        // ComConstrutor12 c = new ComConstrutor12();   // ERRO: constructor ComConstrutor12 cannot be applied to given types

        System.out.println("Objeto sem construtor criado: " + (a != null));
        System.out.println("Objeto com construtor criado: " + b.nome);
        System.out.println("Resposta: C) so existe default se nao houver outro construtor");
    }
}

class SemConstrutor12 {
    // nenhum construtor escrito -> o Java cria SemConstrutor12() {}
}

class ComConstrutor12 {

    String nome;

    public ComConstrutor12(String nome) { // como existe este, não há mais construtor default
        this.nome = nome;
    }
}
