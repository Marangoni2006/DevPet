import javax.swing.*;
import java.awt.*;

public class ListaCadastros extends JFrame {
    public ListaCadastros(String[] dados) {
        setTitle("Lista de Pets");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Painel principal
        JPanel painel = new JPanel(new BorderLayout());

        // Área de texto com os pets
        JTextArea area = new JTextArea();
        area.setEditable(false);
        for (String item : dados) {
            area.append(item + "\n");
        }
        painel.add(new JScrollPane(area), BorderLayout.CENTER);

        // Painel de botões
        JPanel botoes = new JPanel();

        JButton btnVoltar = new JButton("Voltar");
        botoes.add(btnVoltar);

        painel.add(botoes, BorderLayout.SOUTH);

        // Ação do botão voltar
        btnVoltar.addActionListener(e -> {
            dispose(); // fecha a tela de listagem
            new TelaPrincipal().setVisible(true); // reabre a tela inicial
        });

        add(painel);
        setVisible(true);
    }
}