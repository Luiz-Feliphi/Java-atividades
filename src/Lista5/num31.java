package Lista5;

import java.util.ArrayList;

public class num31 {
    // 31) Crie uma classe Projeto que agregue objetos como Funcionario, Tarefa, Cliente.

    // AGREGAÇÃO: Funcionario, Tarefa e Cliente são criados fora e ligados ao Projeto.
    // A Tarefa guarda uma referência ao Funcionario responsável.

    public static void main(String[] args) {

        Cliente31 cliente = new Cliente31("Padaria Boa Massa", "contato@boamassa.com");
        Funcionario31 dev = new Funcionario31("Luiz", "Desenvolvedor");
        Funcionario31 analista = new Funcionario31("Maria", "Analista");

        Tarefa t1 = new Tarefa("Levantar requisitos", analista);
        Tarefa t2 = new Tarefa("Programar tela de login", dev);

        Projeto projeto = new Projeto("Sistema da Padaria", cliente);
        projeto.adicionarFuncionario(dev);
        projeto.adicionarFuncionario(analista);
        projeto.adicionarTarefa(t1);
        projeto.adicionarTarefa(t2);

        t1.concluir();

        projeto.mostrar();

        projeto = null; // o projeto acaba, mas cliente e funcionarios continuam
        System.out.println("\nProjeto encerrado. " + dev.getNome() + " e " + cliente.getNome()
                + " continuam existindo.");
    }
}

class Cliente31 {

    private String nome;
    private String email;

    public Cliente31(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}

class Funcionario31 {

    private String nome;
    private String cargo;

    public Funcionario31(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }
}

class Tarefa {

    private String descricao;
    private Funcionario31 responsavel;
    private boolean concluida;

    public Tarefa(String descricao, Funcionario31 responsavel) {
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.concluida = false;
    }

    public void concluir() {
        this.concluida = true;
    }

    public String resumo() {
        return (concluida ? "[x] " : "[ ] ") + descricao + " - " + responsavel.getNome();
    }
}

class Projeto {

    private String nome;
    private Cliente31 cliente;
    private ArrayList<Funcionario31> funcionarios = new ArrayList<>();
    private ArrayList<Tarefa> tarefas = new ArrayList<>();

    public Projeto(String nome, Cliente31 cliente) {
        this.nome = nome;
        this.cliente = cliente;
    }

    public void adicionarFuncionario(Funcionario31 funcionario) {
        funcionarios.add(funcionario);
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public void mostrar() {

        System.out.println("Projeto: " + nome);
        System.out.println("Cliente: " + cliente.getNome() + " <" + cliente.getEmail() + ">");

        System.out.println("Equipe:");
        for (Funcionario31 f : funcionarios) {
            System.out.println("  - " + f.getNome() + " (" + f.getCargo() + ")");
        }

        System.out.println("Tarefas:");
        for (Tarefa t : tarefas) {
            System.out.println("  " + t.resumo());
        }
    }
}
