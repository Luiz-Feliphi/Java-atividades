package Lista5;

public class num5 {
    // 5) Qual das seguintes afirmações é verdadeira em Java?
    //    A) Se não for especificado um construtor para a classe, um construtor padrão é utilizado.
    //    B) Um objeto pode ser uma classe.
    //    C) Uma classe deve ter pelo menos um método.
    //    D) Uma classe pode ser um objeto.

    // RESPOSTA: A
    // O compilador cria sozinho um construtor sem parâmetros.
    // B e D estão erradas: objeto é uma instância de uma classe, não é uma classe.
    // C está errada: uma classe pode ter só atributos, sem nenhum método (como a Caneta5).

    public static void main(String[] args) {

        Caneta5 caneta = new Caneta5(); // funciona sem termos escrito construtor nenhum
        caneta.cor = "Azul";

        System.out.println("Caneta criada pelo construtor padrao, cor: " + caneta.cor);
        System.out.println("Resposta: A) construtor padrao");
    }
}

class Caneta5 {
    // nenhum construtor e nenhum método: o Java cria "Caneta5() {}" automaticamente
    String cor;
}
