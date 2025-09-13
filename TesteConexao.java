import java.sql.Connection;
import javax.swing.JOptionPane;

public class TesteConexao {
    public static void main(String[] args) {
        Connection con = Conexao.getConnection();
        if (con != null) {
            JOptionPane.showMessageDialog(null, "Conexão funcionando!");
        }
    }
}