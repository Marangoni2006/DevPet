import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import javax.swing.text.MaskFormatter;
import java.util.ArrayList;

public class TelaPrincipal extends JFrame {

    private ArrayList<Pet> pets = new ArrayList<>();

    public TelaPrincipal() {
        setTitle("Clínica Pet - Cadastro");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel principal (campos e botões Salvar/Limpar)
        JPanel painelCampos = new JPanel();
        painelCampos.setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblNome = new JLabel("Nome do Pet:");
        JTextField txtNome = new JTextField();

        JLabel lblTipo = new JLabel("Tipo:");
        JTextField txtTipo = new JTextField();

        JLabel lblRaca = new JLabel("Raça:");
        JTextField txtRaca = new JTextField();

        JLabel lblDataNascimento = new JLabel("Data de Nascimento (DD/MM/AAAA):");
        JFormattedTextField txtDataNascimento = null;
        try {
            MaskFormatter mask = new MaskFormatter("##/##/####");
            mask.setPlaceholderCharacter('_');
            txtDataNascimento = new JFormattedTextField(mask);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        JLabel lblTutor = new JLabel("Nome do Tutor:");
        JTextField txtTutor = new JTextField();

        painelCampos.add(lblNome);
        painelCampos.add(txtNome);
        painelCampos.add(lblTipo);
        painelCampos.add(txtTipo);
        painelCampos.add(lblRaca);
        painelCampos.add(txtRaca);
        painelCampos.add(lblDataNascimento);
        painelCampos.add(txtDataNascimento);
        painelCampos.add(lblTutor);
        painelCampos.add(txtTutor);

        add(painelCampos, BorderLayout.CENTER);

        // Painel de botões (Salvar, Limpar, Listar Pets, Sair)
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new FlowLayout());

        JButton btnSalvar = new JButton("Salvar");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnListar = new JButton("Listar Pets");
        JButton btnSair = new JButton("Sair");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnListar);
        painelBotoes.add(btnSair);

        add(painelBotoes, BorderLayout.SOUTH);

        // ===== Eventos =====
        JFormattedTextField finalTxtDataNascimento = txtDataNascimento;
        btnSalvar.addActionListener(e -> {
            try {
                String nome = txtNome.getText();
                String tipo = txtTipo.getText();
                String raca = txtRaca.getText();
                String tutor = txtTutor.getText();
                String dataStr = finalTxtDataNascimento.getText();

                // Converter string DD/MM/AAAA para LocalDate
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate dataNascimento = null;
                try {
                    dataNascimento = LocalDate.parse(dataStr, formatter);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Data inválida! Use DD/MM/AAAA");
                    return;

                }

                Connection con = Conexao.getConnection();
                if (con != null) {
                    String sql = "INSERT INTO pets (nome, tipo, raca, data_nascimento, tutor) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement stmt = con.prepareStatement(sql);
                    stmt.setString(1, nome);
                    stmt.setString(2, tipo);
                    stmt.setString(3, raca);
                    stmt.setDate(4, java.sql.Date.valueOf(dataNascimento)); // Aqui salva como DATE
                    stmt.setString(5, tutor);
                    stmt.executeUpdate();

                    stmt.close();
                    con.close();

                    JOptionPane.showMessageDialog(null, "Pet cadastrado no banco com sucesso!");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao salvar no banco.");
            }
        });

        btnLimpar.addActionListener(e -> {
            txtNome.setText("");
            txtTipo.setText("");
            txtRaca.setText("");
            finalTxtDataNascimento.setText("");
            txtTutor.setText("");
        });

        btnListar.addActionListener(e -> {
            try {
                Connection con = Conexao.getConnection();

                if (con != null) {
                    java.sql.Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM pets");

                    java.util.List<String> lista = new java.util.ArrayList<>();
                    while (rs.next()) {
                        String dados = "Pet: " + rs.getString("nome") +
                                ", Tipo: " + rs.getString("tipo") +
                                ", Raça: " + rs.getString("raca") +
                                ", Data Nascimento: " + rs.getDate("data_nascimento") +
                                ", Tutor: " + rs.getString("tutor");
                        lista.add(dados);
                    }

                    rs.close();
                    stmt.close();
                    con.close();

                    if (lista.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nenhum pet cadastrado.");
                    } else {
                        new ListaCadastros(lista.toArray(new String[0])).setVisible(true);
                    }
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao listar pets do banco.");
            }
        });

        btnSair.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}