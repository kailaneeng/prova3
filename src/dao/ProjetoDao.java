package dao;

import util.Conexao;
import model.Projeto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjetoDao {

    public void salvar(Projeto projeto) {

        String sql = "INSERT INTO projeto(nome, cliente, prazo) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, projeto.getNome());
            stmt.setString(2, projeto.getCliente());
            stmt.setDate(3, new java.sql.Date(projeto.getPrazo().getTime()));

            stmt.executeUpdate();

            System.out.println("Projeto salvo com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Projeto> listar() {

        List<Projeto> lista = new ArrayList<>();

        String sql = "SELECT * FROM projeto";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Projeto projeto = new Projeto();

                projeto.setId(rs.getInt("id"));
                projeto.setNome(rs.getString("nome"));
                projeto.setCliente(rs.getString("cliente"));
                projeto.setPrazo(rs.getDate("prazo"));

                lista.add(projeto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void excluir(int id) {

        String sql = "DELETE FROM projeto WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Projeto excluído!");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // Regra de Negócio
    // Verifica se o projeto possui tarefas
    public boolean possuiTarefas(int projetoId) {

        String sql = "SELECT COUNT(*) FROM tarefa WHERE projeto_id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, projetoId);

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