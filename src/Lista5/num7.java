package Lista5;

public class num7 {
    // 7) Marque a alternativa correta. A razão deste erro é:
    //    A) duas classes não podem ter as mesmas variáveis.
    //    B) duas classes não podem ter métodos com os mesmos nomes.
    //    C) não podem ser usadas duas classes com a mesma interface.
    //    D) não podem ser usados objetos de diferentes tipos em comandos de atribuição.

    // ATENÇÃO: o código que mostra o erro não veio no PDF (provavelmente era uma imagem),
    // então a resposta é a mais provável pelas alternativas.
    // RESPOSTA: D
    // A, B e C são falsas: classes diferentes podem ter variáveis e métodos com os mesmos
    // nomes (Animal7 e Moto7 abaixo têm "nome" e "andar()") e podem implementar a mesma interface.

    public static void main(String[] args) {

        Animal7 animal = new Animal7();
        Moto7 moto = new Moto7();

        animal.andar();
        moto.andar();

        // animal = moto;   // ERRO: incompatible types: Moto7 cannot be converted to Animal7

        System.out.println("Resposta: D) objetos de tipos diferentes em atribuicao");
    }
}

class Animal7 {
    String nome = "Animal";

    void andar() {
        System.out.println(nome + " andando com as patas");
    }
}

class Moto7 {
    String nome = "Moto";

    void andar() {
        System.out.println(nome + " andando com as rodas");
    }
}
