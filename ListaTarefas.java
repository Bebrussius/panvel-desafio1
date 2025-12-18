import java.util.ArrayList;
import java.util.List;

class Tarefa {
    private String descricao;
    private boolean concluida;

    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.concluida = false;
    }

    public String getDescricao() {
        return descricao;
    }

    public void concluir() {
        this.concluida = true;
    }

    @Override
    public String toString() {
        return descricao + (concluida ? " (finalizada)" : "");
    }
}

public class ListaTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionar(String descricao) {
        tarefas.add(new Tarefa(descricao));
    }

    public void remover(String descricao) {
        tarefas.removeIf(t -> t.getDescricao().equalsIgnoreCase(descricao));
    }

    public List<String> listar() {
        List<String> listaFormatada = new ArrayList<>();
        for (Tarefa t : tarefas) {
            listaFormatada.add(t.toString());
        }
        return listaFormatada;
    }

    public void marcar_concluida(String descricao) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equalsIgnoreCase(descricao)) {
                t.concluir();
                break;
            }
        }
    }

    public int total() {
        return tarefas.size();
    }

    // teste
    public static void teste() {
        ListaTarefas lista = new ListaTarefas();
        lista.adicionar("Estudar Java");
        lista.adicionar("Fazer café");
        lista.marcar_concluida("Estudar Java");
        
        System.out.println("Tarefas: " + lista.listar());
        System.out.println("Total: " + lista.total());
    }

    public static void main(String[] args) {
        teste();
    }
}