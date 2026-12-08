package Lista5;

// Subclasse de ContaBancaria no MESMO pacote (Lista5):
// enxerga public, protected e padrão; só o private fica bloqueado.
public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, String numero) {
        super(titular, numero);
    }

    public void mostrarAcessos() {

        // public: ok
        System.out.println("Numero (public): " + numero);
        System.out.println("Saldo (public, via getter): " + getSaldo());

        // protected: ok (subclasse e mesmo pacote)
        System.out.println("Titular (protected): " + this.titular);
        registrarOperacao("chamado de dentro da subclasse");

        // padrão (package-private): ok, porque a subclasse está no mesmo pacote
        System.out.println("Agencia (padrao): " + agencia);
        System.out.println("Taxa de 100 (padrao): " + calcularTaxa(100));

        // private: NÃO acessível nem para a subclasse
        // saldo = 10;                         // ERRO: saldo has private access
        // boolean v = valorValido(5);         // ERRO: valorValido(double) has private access
    }
}
