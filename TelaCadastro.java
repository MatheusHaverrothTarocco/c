import javax.swing.*;
import java.awt.*;

public class TelaCadastro extends JFrame {

    private JTextField campoNome, campoEmail;
    private JPasswordField campoSenha;
    private JButton btnCadastrar, btnVoltar;

    public TelaCadastro() {
        setTitle("Troca Treco - Cadastro");
        setSize(650, 500);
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
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        JPanel painelForm = new JPanel(new GridLayout(3, 2, 15, 20));
        painelForm.setBackground(Color.WHITE);

        JLabel lblNome = new JLabel("Nome:");
        campoNome = new JTextField();

        JLabel lblEmail = new JLabel("E-mail:");
        campoEmail = new JTextField();

        JLabel lblSenha = new JLabel("Senha:");
        campoSenha = new JPasswordField();

        painelForm.add(lblNome);
        painelForm.add(campoNome);
        painelForm.add(lblEmail);
        painelForm.add(campoEmail);
        painelForm.add(lblSenha);
        painelForm.add(campoSenha);

        card.add(painelForm, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new GridLayout(1, 2, 15, 0));
        painelBotoes.setBackground(Color.WHITE);

        btnCadastrar = criarBotao("Cadastrar", new Color(128, 0, 128));
        btnVoltar = criarBotao("Voltar", new Color(128, 0, 128));

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnVoltar);

        card.add(painelBotoes, BorderLayout.SOUTH);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(new Color(255, 235, 59));
        wrapper.add(card);

        painelPrincipal.add(wrapper, BorderLayout.CENTER);

        add(painelPrincipal);

        // 🔑 Voltar para login
        btnVoltar.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            dispose();
        });

        // Aqui viria ação do botão Cadastrar (chamando UsuarioDAO)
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
}
