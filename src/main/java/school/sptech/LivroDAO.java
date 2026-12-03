package school.sptech;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    public void inserir(Livro l) throws SQLException {
        String sql = "INSERT INTO livros (tipo, titulo, autor, ano_publicacao, subgenero, nivel_tensao, universo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = Conexao.abrir();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, l.getTipo());
            ps.setString(2, l.getTitulo());
            ps.setString(3, l.getAutor());
            ps.setInt(4, l.getAnoPublicacao());
            ps.setNull(5, Types.VARCHAR);
            ps.setNull(6, Types.INTEGER);
            ps.setNull(7, Types.VARCHAR);

            if (l instanceof Romance r)       ps.setString(5, r.getSubgenero());
            else if (l instanceof Suspense s) ps.setInt(6, s.getNivelTensao());
            else if (l instanceof Fantasia f) ps.setString(7, f.getUniverso());

            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) l.setId(keys.getInt(1));
            }
        }
    }

    public List<Livro> listar() throws SQLException {
        return consultar("SELECT * FROM livros ORDER BY titulo", null);
    }

    public List<Livro> buscar(String termo) throws SQLException {
        return consultar("SELECT * FROM livros WHERE titulo LIKE ? OR autor LIKE ? ORDER BY titulo", termo);
    }

    private List<Livro> consultar(String sql, String termo) throws SQLException {
        List<Livro> lista = new ArrayList<>();
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (termo != null) {
                ps.setString(1, "%" + termo + "%");
                ps.setString(2, "%" + termo + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        }
        return lista;
    }

    private Livro mapear(ResultSet rs) throws SQLException {
        String titulo = rs.getString("titulo");
        String autor = rs.getString("autor");
        int ano = rs.getInt("ano_publicacao");
        Livro l = switch (rs.getString("tipo")) {
            case "ROMANCE"  -> new Romance(titulo, autor, ano, rs.getString("subgenero"));
            case "SUSPENSE" -> new Suspense(titulo, autor, ano, rs.getInt("nivel_tensao"));
            case "FANTASIA" -> new Fantasia(titulo, autor, ano, rs.getString("universo"));
            default -> throw new SQLException("Tipo desconhecido");
        };
        l.setId(rs.getInt("id"));
        return l;
    }
}
