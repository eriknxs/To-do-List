package ToDoList;
import java.util.Scanner;

public class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private boolean concluida;
    public Tarefa(){ }

    public Tarefa(int id,String titulo, String descricao, boolean concluida) {
        this.id= id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = concluida;
    }

    public void adicionarTarefa(Scanner leitura){
        System.out.println("Titulo:");
        this.titulo=leitura.nextLine();
        System.out.println("Descricao:");
        this.descricao=leitura.nextLine();
        System.out.println("Status da tarefa (true/false)");
        this.concluida=leitura.nextBoolean();
        leitura.nextLine();
    }

    public void atualizarTarefa(Scanner leitura){
        concluida= leitura.nextBoolean();
    }

    @Override
    public String toString() {
        return "\n"+ "Id:"+id+" Titulo: "+titulo+", "+ "descricao: "+descricao+", Status da tarefa: "+concluida;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getId() {
        return id;
    }
}
