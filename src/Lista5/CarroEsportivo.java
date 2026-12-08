package Lista5;

// Subclasse de Carro2 (questão 19) no MESMO pacote (Lista5):
// enxerga public, protected e padrão; só o private fica bloqueado.
public class CarroEsportivo extends Carro2 {

    public CarroEsportivo(String marca, String modelo, int ano, String chassi) {
        super(marca, modelo, ano, chassi);
    }

    public void acelerar() {
        ligarMotor(); // protected: a subclasse pode usar
        System.out.println(modelo + " acelerando!"); // protected
    }

    public void mostrarAcessos() {

        System.out.println("Marca (public): " + marca);
        System.out.println("Modelo (protected, herdado): " + this.modelo);

        // padrão (sem modificador): ok, porque está no mesmo pacote
        System.out.println("Ano (padrao): " + ano);
        System.out.println("Descricao (padrao): " + descricaoInterna());

        // private: NÃO acessível nem para a subclasse
        // System.out.println(chassi);           // ERRO: chassi has private access
        // codigoSecreto();                      // ERRO: codigoSecreto() has private access
        System.out.println("Chassi (pelo getter public): " + getChassi());
    }
}
