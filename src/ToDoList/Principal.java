package ToDoList;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Principal {

    static void main()  {
        Scanner leitura= new Scanner(System.in);
        Tarefa tarefa;
        int index;
        System.out.println("Bem vindo!! para fazer proveito desta Lista de afazeres, siga as instruçoes abaixo:");
        int botao;
        boolean executando=true;
        while(executando) {
            System.out.println("""
                    \n *Fazer uma lista digite 1 \n *Mostrar a lista digite 2 \n *Remover um item da lista digite 3 \n *Atualizar status da tarefa digite 4
                     *Sair digite 5""");
            System.out.println("\nDigite aqui:");
            botao= leitura.nextInt();
            leitura.nextLine();
            TarefaDAO dao = new TarefaDAO();
            try {
                dao.criarTabela();
            }catch (SQLException e){
                System.out.println("Erro ao iniciar banco: "+e.getMessage());
                return;
            }


            switch(botao) {
                case 1: //Adicionar tarefas
                    try {
                        tarefa = new Tarefa();
                        tarefa.adicionarTarefa(leitura);
                        dao.inserir(tarefa);
                    }catch (SQLException e){
                        System.out.println("Erro ao adicionar tarefas: "+e.getMessage());
                    }
                    break;

                case 2: //Buscar tarefas
                    try {
                        List<Tarefa> lista= dao.buscarTodos();
                        for(Tarefa t:lista){
                            System.out.println(t);
                        }
                    }catch (SQLException e){
                        System.out.println("Erro ao buscar tarefas: "+e.getMessage());
                    }

                    break;

                case 3: //Deletar tarefas
                    try {
                        System.out.println("Qual o id da tarefa?");
                        index = leitura.nextInt();
                        dao.deletar(index);


                    }catch (SQLException e){
                        System.out.println("Erro ao remover tarefas: "+e.getMessage());
                    }

                    break;
                case 4: //Atualizar Tarefas
                    try {
                        System.out.println("Qual o id da tarefa?");
                        index = leitura.nextInt();
                        leitura.nextLine();

                        if (dao.buscarPorId(index)==null){
                            System.out.println("Id não encontrado");
                            break;
                        }

                        System.out.println("Status da Tarefa (true/false)");
                        String entrada = leitura.nextLine();

                        if (!entrada.equals("true") && !entrada.equals("false")) {
                            System.out.println("Status inválido! Digite apenas true ou false.");
                            break;
                        }

                        boolean status= Boolean.parseBoolean(entrada);
                        dao.concluir(index,status);
                    }catch (SQLException e){
                        System.out.println("Erro ao atualizar tarefa: "+e.getMessage());
                    }

                    break;

                case 5: //Sair
                    executando=false;
                    break;


                default:
                    System.out.println("Opção invalida!");
            }
        }
    }
}
