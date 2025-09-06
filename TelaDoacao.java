import javax.swing.*;
import java.awt.*;

public class TelaDoacao extends JFrame {

    private JTextField campoDescricao, campoTipo, campoStatus;
    private JButton btnCadastrar, btnVoltar, btnUploadFoto;
    private JLabel lblFoto;

    public TelaDoacao() {
        setTitle("Troca Treco - Nova Doação");
        setSize(700, 550);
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

        // Formulário
        JPanel painelForm = new JPanel(new GridLayout(4, 2, 15, 20));
        painelForm.setBackground(Color.WHITE);

        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setFont(new Font("Arial", Font.BOLD, 14));
        campoDescricao = new JTextField();

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setFont(new Font("Arial", Font.BOLD, 14));
        campoTipo = new JTextField();

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setFont(new Font("Arial", Font.BOLD, 14));
        campoStatus = new JTextField();

        JLabel lblFotoTitulo = new JLabel("Foto:");
        lblFotoTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        btnUploadFoto = criarBotao("Selecionar Foto", new Color(128, 0, 128));
        lblFoto = new JLabel("Nenhuma foto selecionada");

        painelForm.add(lblDescricao);
        painelForm.add(campoDescricao);
        painelForm.add(lblTipo);
        painelForm.add(campoTipo);
        painelForm.add(lblStatus);
        painelForm.add(campoStatus);
        painelForm.add(lblFotoTitulo);

        JPanel painelFoto = new JPanel(new BorderLayout());
        painelFoto.setBackground(Color.WHITE);
        painelFoto.add(btnUploadFoto, BorderLayout.NORTH);
        painelFoto.add(lblFoto, BorderLayout.CENTER);

        painelForm.add(painelFoto);

        card.add(painelForm, BorderLayout.CENTER);

        // Botões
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
        SwingUtilities.invokeLater(() -> new TelaDoacao().setVisible(true));
    }
}
