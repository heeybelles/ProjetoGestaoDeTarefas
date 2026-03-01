package br.edu.fatecpg.projetotarefas.view;

import br.edu.fatecpg.projetotarefas.bd.BD;
import br.edu.fatecpg.projetotarefas.model.Tarefas;

import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n==== SISTEMA DE TAREFAS ====");
            System.out.println("1 - Criar Tarefa");
            System.out.println("2 - Editar Tarefa");
            System.out.println("3 - Listar Tarefas");
            System.out.println("4 - Excluir Tarefa");
            System.out.println("5 - Marcar como Concluída");
            System.out.println("6 - Filtrar por Categoria");
            System.out.println("7 - Filtrar por Status");
            System.out.println("8 - Sair");
            System.out.print("Escolha uma opção: ");

            while (!sc.hasNextInt()) {
                System.out.println("Digite apenas números! Digite o ID:");
                sc.next();
            }

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    System.out.print("Status (A_FAZER, FAZENDO, FINALIZADO): ");
                    String status = sc.nextLine().toUpperCase();

                    if (!status.equals("A_FAZER") &&
                            !status.equals("FAZENDO") &&
                            !status.equals("FINALIZADO")) {

                        System.out.println("Status inválido!");
                        break;
                    }

                    try (var conn = BD.connection()) {

                        String sql = "INSERT INTO tb_tarefas(nm_tarefa, ds_tarefa, categoria_tarefa, status_tarefa) VALUES (?, ?, ?, ?)";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setString(1, nome);
                        stmt.setString(2, descricao);
                        stmt.setString(3, categoria);
                        stmt.setString(4, status);
                        stmt.executeUpdate();

                        System.out.println("Tarefa criada com sucesso!");

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 2:
                    try (var conn = BD.connection()) {

                        System.out.print("Digite o ID: ");
                        while (!sc.hasNextInt()) {
                            System.out.println("Digite apenas números!");
                            sc.next();
                        }

                        int id = sc.nextInt();
                        sc.nextLine();

                        String sqlBuscar = "SELECT * FROM tb_tarefas WHERE id = ?";
                        PreparedStatement stmtBuscar = conn.prepareStatement(sqlBuscar);
                        stmtBuscar.setInt(1, id);
                        ResultSet rs = stmtBuscar.executeQuery();

                        if (rs.next()) {

                            Tarefas tarefa = new Tarefas(
                                    rs.getInt("id"),
                                    rs.getString("nm_tarefa"),
                                    rs.getString("ds_tarefa"),
                                    rs.getString("status_tarefa"),
                                    rs.getString("categoria_tarefa")
                            );

                            System.out.println(tarefa);

                            System.out.println("Alterar nome?");
                            if (lerSimOuNao(sc)) {
                                System.out.print("Novo nome: ");
                                tarefa.setNome_tarefa(sc.nextLine());
                            }

                            System.out.println("Alterar descrição?");
                            if (lerSimOuNao(sc)) {
                                System.out.print("Nova descrição: ");
                                tarefa.setDescricao(sc.nextLine());
                            }

                            System.out.println("Alterar categoria?");
                            if (lerSimOuNao(sc)) {
                                System.out.print("Nova categoria: ");
                                tarefa.setCategoria(sc.nextLine());
                            }

                            System.out.println("Alterar status?");
                            if (lerSimOuNao(sc)) {
                                System.out.print("Novo status: ");
                                tarefa.setStatus(sc.nextLine().toUpperCase());
                            }

                            String sqlUpdate = """
                                    UPDATE tb_tarefas
                                    SET nm_tarefa = ?, 
                                        ds_tarefa = ?, 
                                        categoria_tarefa = ?, 
                                        status_tarefa = ?
                                    WHERE id = ?
                                    """;

                            PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate);
                            stmtUpdate.setString(1, tarefa.getNome_tarefa());
                            stmtUpdate.setString(2, tarefa.getDescricao());
                            stmtUpdate.setString(3, tarefa.getCategoria());
                            stmtUpdate.setString(4, tarefa.getStatus());
                            stmtUpdate.setInt(5, tarefa.getId());
                            stmtUpdate.executeUpdate();

                            System.out.println("Tarefa atualizada!");

                        } else {
                            System.out.println("Tarefa não encontrada.");
                        }

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 3:
                    try (var conn = BD.connection()) {

                        String sql = "SELECT * FROM tb_tarefas";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        ResultSet rs = stmt.executeQuery();

                        while (rs.next()) {
                            Tarefas tarefa = new Tarefas(
                                    rs.getInt("id"),
                                    rs.getString("nm_tarefa"),
                                    rs.getString("ds_tarefa"),
                                    rs.getString("status_tarefa"),
                                    rs.getString("categoria_tarefa")
                            );
                            System.out.println(tarefa);
                        }

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 4:
                    try (var conn = BD.connection()) {

                        System.out.print("Digite o ID: ");
                        while (!sc.hasNextInt()) {
                            System.out.println("Digite apenas números!");
                            sc.next();
                        }

                        int idExcluir = sc.nextInt();
                        sc.nextLine();

                        String sqlBuscar = "SELECT * FROM tb_tarefas WHERE id = ?";
                        PreparedStatement stmtBuscar = conn.prepareStatement(sqlBuscar);
                        stmtBuscar.setInt(1, idExcluir);
                        ResultSet rs = stmtBuscar.executeQuery();

                        if (rs.next()) {

                            Tarefas tarefa = new Tarefas(
                                    rs.getInt("id"),
                                    rs.getString("nm_tarefa"),
                                    rs.getString("ds_tarefa"),
                                    rs.getString("status_tarefa"),
                                    rs.getString("categoria_tarefa")
                            );

                            System.out.println(tarefa);
                            System.out.println("Deseja excluir?");
                            if (lerSimOuNao(sc)) {

                                String sqlDelete = "DELETE FROM tb_tarefas WHERE id = ?";
                                PreparedStatement stmtDelete = conn.prepareStatement(sqlDelete);
                                stmtDelete.setInt(1, idExcluir);
                                stmtDelete.executeUpdate();

                                System.out.println("Tarefa excluída!");
                            }
                        } else {
                            System.out.println("Tarefa não encontrada.");
                        }

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 5:
                    try (var conn = BD.connection()) {

                        System.out.print("Digite o ID: ");
                        while (!sc.hasNextInt()) {
                            System.out.println("Digite apenas números!");
                            sc.next();
                        }

                        int idConcluir = sc.nextInt();
                        sc.nextLine();

                        String sqlBuscar = "SELECT * FROM tb_tarefas WHERE id = ?";
                        PreparedStatement stmtBuscar = conn.prepareStatement(sqlBuscar);
                        stmtBuscar.setInt(1, idConcluir);
                        ResultSet rs = stmtBuscar.executeQuery();

                        if (rs.next()) {

                            Tarefas tarefa = new Tarefas(
                                    rs.getInt("id"),
                                    rs.getString("nm_tarefa"),
                                    rs.getString("ds_tarefa"),
                                    rs.getString("status_tarefa"),
                                    rs.getString("categoria_tarefa")
                            );

                            System.out.println(tarefa);
                            System.out.println("Deseja marcar como FINALIZADO?");
                            if (lerSimOuNao(sc)) {

                                String sqlUpdate = "UPDATE tb_tarefas SET status_tarefa = 'FINALIZADO' WHERE id = ?";
                                PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate);
                                stmtUpdate.setInt(1, idConcluir);
                                stmtUpdate.executeUpdate();

                                System.out.println("Tarefa finalizada!");
                            }
                        } else {
                            System.out.println("Tarefa não encontrada.");
                        }

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 6:
                    try (var conn = BD.connection()) {

                        System.out.print("Digite a categoria: ");
                        String cat = sc.nextLine();

                        String sql = "SELECT * FROM tb_tarefas WHERE categoria_tarefa = ?";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setString(1, cat);
                        ResultSet rs = stmt.executeQuery();

                        boolean encontrou = false;

                        while (rs.next()) {
                            encontrou = true;
                            Tarefas tarefa = new Tarefas(
                                    rs.getInt("id"),
                                    rs.getString("nm_tarefa"),
                                    rs.getString("ds_tarefa"),
                                    rs.getString("status_tarefa"),
                                    rs.getString("categoria_tarefa")
                            );
                            System.out.println(tarefa);
                        }

                        if (!encontrou) {
                            System.out.println("Nenhuma tarefa encontrada.");
                        }

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 7:
                    try (var conn = BD.connection()) {

                        System.out.print("Digite o status (A_FAZER, FAZENDO, FINALIZADO): ");
                        String st = sc.nextLine().toUpperCase();

                        String sql = "SELECT * FROM tb_tarefas WHERE status_tarefa = ?";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setString(1, st);
                        ResultSet rs = stmt.executeQuery();

                        boolean encontrou = false;

                        while (rs.next()) {
                            encontrou = true;
                            Tarefas tarefa = new Tarefas(
                                    rs.getInt("id"),
                                    rs.getString("nm_tarefa"),
                                    rs.getString("ds_tarefa"),
                                    rs.getString("status_tarefa"),
                                    rs.getString("categoria_tarefa")
                            );
                            System.out.println(tarefa);
                        }

                        if (!encontrou) {
                            System.out.println("Nenhuma tarefa encontrada.");
                        }

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 8:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 8);

        sc.close();
    }

    private static boolean lerSimOuNao(Scanner sc) {
        String op;
        do {
            System.out.print("(s/n): ");
            op = sc.nextLine().trim().toLowerCase();
        } while (!op.equals("s") && !op.equals("n"));
        return op.equals("s");
    }
}