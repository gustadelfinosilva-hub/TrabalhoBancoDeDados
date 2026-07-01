package ReceitaDao;

import conexao.Conexao;
import receita.Receita;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ReceitaDAO {

    // insere uma receita nova, aqui o id é digitado pq a tabela nao tem auto_increment
    public void inserir(Receita r) {
        String sql = "INSERT INTO receita (id_tabela, nome, tempo_preparo, dificuldade, categoria) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, r.getIdTabela());
            stmt.setString(2, r.getNome());
            stmt.setInt(3, r.getTempoPreparo());
            stmt.setString(4, r.getDificuldade());
            stmt.setString(5, r.getCategoria());

            stmt.executeUpdate();
            System.out.println(">> Receita inserida com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

    // traz todas as receitas cadastradas, ja em ordem de id
    public List<Receita> listarTodas() {
        List<Receita> lista = new ArrayList<>();
        String sql = "SELECT * FROM receita ORDER BY id_tabela";

        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Receita(
                        rs.getInt("id_tabela"),
                        rs.getString("nome"),
                        rs.getInt("tempo_preparo"),
                        rs.getString("dificuldade"),
                        rs.getString("categoria")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }

        return lista;
    }

    // busca uma receita especifica pelo id
    public Receita buscarPorId(int id) {
        String sql = "SELECT * FROM receita WHERE id_tabela = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Receita(
                        rs.getInt("id_tabela"),
                        rs.getString("nome"),
                        rs.getInt("tempo_preparo"),
                        rs.getString("dificuldade"),
                        rs.getString("categoria")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }

        return null;
    }

    // atualiza os dados de uma receita ja existente (o id nao muda)
    public void atualizar(Receita r) {
        String sql = "UPDATE receita SET nome = ?, tempo_preparo = ?, dificuldade = ?, categoria = ? WHERE id_tabela = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, r.getNome());
            stmt.setInt(2, r.getTempoPreparo());
            stmt.setString(3, r.getDificuldade());
            stmt.setString(4, r.getCategoria());
            stmt.setInt(5, r.getIdTabela());

            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println(">> Receita atualizada com sucesso!");
            } else {
                System.out.println(">> Nenhuma receita encontrada com esse ID.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    // remove a receita do banco pelo id
    public void deletar(int id) {
        String sql = "DELETE FROM receita WHERE id_tabela = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println(">> Receita deletada com sucesso!");
            } else {
                System.out.println(">> Nenhuma receita encontrada com esse ID.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao deletar: " + e.getMessage());
        }
    }
}
