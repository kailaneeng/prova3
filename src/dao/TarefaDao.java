package dao;

import util.Conexao;
import model.Projeto;
import model.Tarefa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarefaDao {


    public void salvar(Tarefa tarefa) {

        String sql = "INSERT INTO tarefa(titulo, responsavel, prioridade, projeto_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getResponsavel());
            stmt.setString(3, tarefa.getPrioridade());
            stmt.setInt(4, tarefa.getProjeto().getId());

            stmt.executeUpdate();

            System.out.println("Tarefa salva!");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public List<Tarefa> listar() {

        List<Tarefa> lista = new ArrayList<>();

        String sql = """
                SELECT t.*, p.nome
                FROM tarefa t
                INNER JOIN projeto p
                ON t.projeto_id = p.id
                """;

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Projeto projeto = new Projeto();
                projeto.setId(rs.getInt("projeto_id"));
                projeto.setNome(rs.getString("nome"));

                Tarefa tarefa = new Tarefa();

                tarefa.setId(rs.getInt("id"));
                tarefa.setTitulo(rs.getString("titulo"));
                tarefa.setResponsavel(rs.getString("responsavel"));
                tarefa.setPrioridade(rs.getString("prioridade"));
                tarefa.setProjeto(projeto);

                lista.add(tarefa);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }


    public void excluir(int id) {

        String sql = "DELETE FROM tarefa WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Tarefa excluída!");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }


    public boolean tituloExiste(String titulo, int projetoId) {

        String sql = "SELECT COUNT(*) FROM tarefa WHERE titulo = ? AND projeto_id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setInt(2, projetoId);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

}