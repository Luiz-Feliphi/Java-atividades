package Lista5;

public class num10 {
    // 10) Prover acesso a um objeto somente através dos seus métodos mantendo privados os
    //     detalhes de implementação é chamado de:
    //     A) encapsulamento.   B) herança   C) modularidade   D) polimorfismo.

    // RESPOSTA: A
    // herança = reaproveitar uma classe, polimorfismo = mesmo método com comportamentos
    // diferentes, modularidade = dividir o sistema em partes.

    public static void main(String[] args) {

        Termometro10 t = new Termometro10();

        t.setCelsius(25);
        System.out.println("Fahrenheit: " + t.getFahrenheit());

        t.setCelsius(-500); // o método protege o atributo contra valor impossível
        System.out.println("Celsius continua: " + t.getCelsius());

        System.out.println("Resposta: A) encapsulamento");
    }
}

class Termometro10 {

    private double celsius; // detalhe de implementação escondido

    public void setCelsius(double celsius) {
        if (celsius < -273.15) {
            System.out.println("Temperatura impossivel: " + celsius);
            return;
        }
        this.celsius = celsius;
    }

    public double getCelsius() {
        return celsius;
    }

    public double getFahrenheit() {
        return celsius * 9 / 5 + 32;
    }
}
