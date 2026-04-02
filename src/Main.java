import java.sql.*;

public class Main {
    // Configurações de conexão
    // Lembre-se de usar a senha que você validou no instalador!
    private static final String URL = "jdbc:mysql://localhost:3306/Empresa";
    private static final String USER = "root";
    private static final String PASSWORD = "Admin#123";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Conexão estabelecida com sucesso!");

            // 1. Inserir usuário
            inserirUsuario(conn, "Luiz Maranhão", "luiz@exemplo.com");

            // 2. Atualizar email pelo nome
            atualizarEmail(conn, "Luiz Maranhão", "contato_novo@exemplo.com");

            // 3. Consultar todos
            listarUsuarios(conn);

            // 4. Excluir por nome
            excluirUsuario(conn, "Luiz Maranhão");

        } catch (SQLException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    private static void inserirUsuario(Connection conn, String nome, String email) throws SQLException {
        String sql = "INSERT INTO usuarios (nome, email) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
            System.out.println("Usuário inserido: " + nome);
        }
    }

    private static void atualizarEmail(Connection conn, String nome, String novoEmail) throws SQLException {
        String sql = "UPDATE usuarios SET email = ? WHERE nome = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, novoEmail);
            pstmt.setString(2, nome);
            pstmt.executeUpdate();
            System.out.println("Email atualizado para: " + nome);
        }
    }

    private static void listarUsuarios(Connection conn) throws SQLException {
        String sql = "SELECT id, nome, email FROM usuarios";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- Registros no Banco ---");
            while (rs.next()) {
                System.out.printf("ID: %d - Nome: %s - Email: %s%n",
                        rs.getInt("id"), rs.getString("nome"), rs.getString("email"));
            }
        }
    }

    private static void excluirUsuario(Connection conn, String nome) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE nome = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.executeUpdate();
            System.out.println("Usuário removido: " + nome);
        }
    }
}
