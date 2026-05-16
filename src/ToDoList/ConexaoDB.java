package ToDoList;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    private static final String URL="jdbc:sqlite:listaDeTarefas.db";

    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection("jdbc:sqlite:listaDeTarefas.db");
    }


}
