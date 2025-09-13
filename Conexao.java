import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/clinica_pet?useSSL=false&serverTimezone=UTC";
    private static final String USER = "clinica";
    private static final String PASSWORD = "123456";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar com o banco de dados!");
            System.out.println("Detalhes do erro: " + e.getMessage());
            return null;
        }
    }
}