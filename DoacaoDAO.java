import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DoacaoDAO {

    public boolean cadastrarDoacao(String descricao, String tipo, String status, byte[] foto, int idUsuario) {
        String sql = "INSERT INTO doacoes (descricao, tipo, status, foto, id_usuario) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, descricao);
            stmt.setString(2, tipo);
            stmt.setString(3, status);
            stmt.setBytes(4, foto);
            stmt.setInt(5, idUsuario);

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar doação: " + e.getMessage());
            return false;
        }
    }

    public List<Doacao> listarDoacoesPorUsuario(int idUsuario) {
        List<Doacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM doacoes WHERE id_usuario = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Doacao d = new Doacao();
                d.setId(rs.getInt("id"));
                d.setDescricao(rs.getString("descricao"));
                d.setTipo(rs.getString("tipo"));
                d.setStatus(rs.getString("status"));
                d.setFoto(rs.getBytes("foto"));
                d.setIdUsuario(rs.getInt("id_usuario"));

                lista.add(d);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar doações: " + e.getMessage());
        }

        return lista;
    }
}
