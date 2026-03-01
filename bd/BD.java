package br.edu.fatecpg.projetotarefas.bd;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BD{
    public static Connection connection(){
        try{
            var jdbcUrl = "jdbc:postgresql://localhost:5432/bd_gestao_tarefas";
            var user = "postgres";
            var password = "admin";
            return DriverManager.getConnection(jdbcUrl, user, password);
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }
        return null;
    }

}
