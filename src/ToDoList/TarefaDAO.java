package ToDoList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static ToDoList.ConexaoDB.conectar;

public class TarefaDAO {

    // INSERT
    public void inserir(Tarefa tarefa) throws SQLException {
        Connection conn = conectar();
        String sql = "INSERT INTO tarefas (titulo, descricao, concluida) VALUES (?, ?, ?)";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, tarefa.getTitulo());
        stmt.setString(2, tarefa.getDescricao());
        stmt.setBoolean(3, tarefa.isConcluida());
        stmt.execute();
        conn.close();
    }

    // SELECT
    public List<Tarefa> buscarTodos() throws SQLException {
        Connection conn = conectar();
        String sql = "SELECT * FROM tarefas";
        List<Tarefa> lista = new ArrayList<>();

        ResultSet rs = conn.createStatement().executeQuery(sql);
        while (rs.next()) {
            Tarefa t = new Tarefa(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    rs.getBoolean("concluida")
            );
            lista.add(t);
        }
        conn.close();
        return lista;
    }

    // UPDATE
    public void concluir(int id,boolean status) throws SQLException {
        Connection conn = ConexaoDB.conectar();
        String sql = "UPDATE tarefas SET concluida = ?" +
                " WHERE id = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setBoolean(1,status);
        stmt.setInt(2, id);

        int linhasAfetadas = stmt.executeUpdate();

        if (linhasAfetadas == 0) {
            System.out.println("Id não encontrado!");
        } else {
            System.out.println("Tarefa atualizada!");
        }
        conn.close();
    }

    // DELETE
    public void deletar(int id) throws SQLException {
        Connection conn = conectar();
        String sql = "DELETE FROM tarefas WHERE id = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.execute();

        int linhasAfetadas = stmt.executeUpdate();

        if (linhasAfetadas == 0) {
            System.out.println("Id não encontrado!");
        } else {
            System.out.println("Tarefa atualizada!");
        }

        conn.close();
    }
    public void criarTabela() throws SQLException{
        Connection conn= conectar();

        String sql= "CREATE TABLE IF NOT EXISTS tarefas ("+
                "id INTEGER PRIMARY KEY,"+
                "titulo TEXT,"+
                "descricao TEXT,"+
                "concluida BOOLEAN)";
        conn.createStatement().execute(sql);
        conn.close();
    }
    public Tarefa buscarPorId(int id) throws SQLException {
        Connection conn = ConexaoDB.conectar();
        String sql = "SELECT * FROM tarefas WHERE id = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        Tarefa t = null; // ← começa como null

        if (rs.next()) {
            t = new Tarefa( // ← guarda na variável
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    rs.getBoolean("concluida")
            );
        }

        conn.close();
        return t;
    }

    }
