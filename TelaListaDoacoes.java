import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaListaDoacoes extends JFrame {

    private JTable tabela;
    private JButton btnVoltar, btnExcluir, btnEditar;

    public TelaListaDoacoes() {
        setTitle("Troca Treco - Minhas Doações");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(new Color(255, 235, 59));

        JLabel logo = new JLabel(new ImageIcon("df69ce6a-d373-40a0-a65e-f649eb45f805.png"));
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        painelPrincipal.add(logo, BorderLayout.NORTH);

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Tabela de doações
        String[] colunas = {"ID", "Descrição", "Tipo", "Status"};
        Object[][] dadosExemplo = {
                {1, "Camisa usada", "Roupas", "Disponível"},
                {2, "Notebook antigo", "Eletrônicos", "Em análise"}
        };

        DefaultTableModel modelo = new DefaultTableModel(dadosExemplo, colunas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // impede edição direta na tabela
            }
        };

        tabela = new JTable(modelo);
        tabela.setRowHeight(28);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(tabela);
        card.add(scroll, BorderLayout.CENTER);

        // Painel de botões
        JPanel painelBotoes = new JPanel(new GridLayout(1, 3, 15, 0));
        painelBotoes.setBackground(Color.WHITE);

        btnEditar = criarBotao("Editar", new Color(128, 0, 128));
        btnExcluir = criarBotao("Excluir", new Color(128, 0, 128));
        btnVoltar = criarBotao("Voltar", new Color(128, 0, 128));

        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnVoltar);

        card.add(painelBotoes, BorderLayout.SOUTH);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(new Color(255, 235, 59));
        wrapper.add(card);

        painelPrincipal.add(wrapper, BorderLayout.CENTER);

        add(painelPrincipal);
    }

    private JButton criarBotao(String texto, Color corFundo) {
        JButton botao = new JButton(texto);
        botao.setBackground(corFundo);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return botao;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaListaDoacoes().setVisible(true));
    }
}
