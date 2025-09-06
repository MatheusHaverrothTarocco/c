import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private JButton btnDoacoes, btnNovaDoacao, btnSair;

    public TelaPrincipal() {
        setTitle("Troca Treco - Principal");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(new Color(255, 235, 59));

        JLabel logo = new JLabel(new ImageIcon("df69ce6a-d373-40a0-a65e-f649eb45f805.png"));
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        painelPrincipal.add(logo, BorderLayout.NORTH);

        JPanel card = new JPanel(new GridLayout(3, 1, 20, 20));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        btnDoacoes = criarBotao("📋 Minhas Doações", new Color(128, 0, 128));
        btnNovaDoacao = criarBotao("➕ Nova Doação", new Color(128, 0, 128));
        btnSair = criarBotao("🚪 Sair", new Color(128, 0, 128));

        card.add(btnDoacoes);
        card.add(btnNovaDoacao);
        card.add(btnSair);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(new Color(255, 235, 59));
        wrapper.add(card);

        painelPrincipal.add(wrapper, BorderLayout.CENTER);

        add(painelPrincipal);

        btnDoacoes.addActionListener(e -> {
            new TelaListaDoacoes().setVisible(true);
            dispose();
        });
        btnNovaDoacao.addActionListener(e -> {
            new TelaDoacao().setVisible(true);
            dispose();
        });
        btnSair.addActionListener(e -> {
            Sessao.encerrar();
            new TelaLogin().setVisible(true);
            dispose();
        });
    }

    private JButton criarBotao(String texto, Color corFundo) {
        JButton botao = new JButton(texto);
        botao.setBackground(corFundo);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setFont(new Font("Arial", Font.BOLD, 16));
        botao.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        return botao;
    }
}
