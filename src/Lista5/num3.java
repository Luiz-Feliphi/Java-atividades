package Lista5;

public class num3 {
    // 3) Descreva alguns atributos (mínimo de cinco) da classe "Partida" pertencente a
    //    uma aplicação "Campeonato de Futebol".

    // Atributos: dataHora, estadio, timeMandante, timeVisitante, golsMandante,
    // golsVisitante, rodada e arbitro.

    public static void main(String[] args) {

        Partida3 partida = new Partida3("07/12/2026 16:00", "Serra Dourada", "Goias", "Vila Nova", 15, "Wilton Sampaio");
        partida.registrarPlacar(2, 1);
        partida.mostrar();
    }
}

class Partida3 {

    private String dataHora;
    private String estadio;
    private String timeMandante;
    private String timeVisitante;
    private int golsMandante;
    private int golsVisitante;
    private int rodada;
    private String arbitro;

    public Partida3(String dataHora, String estadio, String timeMandante, String timeVisitante,
                    int rodada, String arbitro) {
        this.dataHora = dataHora;
        this.estadio = estadio;
        this.timeMandante = timeMandante;
        this.timeVisitante = timeVisitante;
        this.rodada = rodada;
        this.arbitro = arbitro;
    }

    public void registrarPlacar(int golsMandante, int golsVisitante) {
        this.golsMandante = golsMandante;
        this.golsVisitante = golsVisitante;
    }

    public void mostrar() {
        System.out.println("Rodada " + rodada + " - " + dataHora + " - Estadio " + estadio);
        System.out.println(timeMandante + " " + golsMandante + " x " + golsVisitante + " " + timeVisitante);
        System.out.println("Arbitro: " + arbitro);
    }
}
