package Lista5;

public class num11 {
    // 11) Qual é a diferença entre private e protected?
    //     A) membros privados não podem ser acessados pelas subclasses, mas os membros
    //        protected podem.
    //     B) membros private e membros protected na superclasse podem ambos ser acessados
    //        pelas subclasses.
    //     C) membros protected de uma classe podem ser acessados por instâncias de objetos
    //        desta classe.
    //     D) membros protected não podem ser acessados pelas subclasses, mas os membros
    //        privados podem.

    // RESPOSTA: A
    // B está errada porque private NÃO é acessível na subclasse. D é o contrário da verdade.

    public static void main(String[] args) {

        Moto11 moto = new Moto11();
        moto.mostrar();

        System.out.println("Resposta: A) private nao e visto pelas subclasses, protected e");
    }
}

class Veiculo11 {
    private String chassi = "9BW123";   // só Veiculo11 enxerga
    protected String marca = "Honda";   // as subclasses enxergam
}

class Moto11 extends Veiculo11 {

    public void mostrar() {
        System.out.println("Marca (protected): " + marca);
        // System.out.println(chassi);   // ERRO: chassi has private access in Veiculo11
    }
}
