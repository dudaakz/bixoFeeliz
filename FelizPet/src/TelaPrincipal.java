import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    // Botões do menu
    private JButton btnCadastroPet;
    private JButton btnVendas;
    private JButton btnAjudaVet;
    private JButton btnSair;

    public TelaPrincipal() {
        // Configurações básicas da janela
        setTitle("Sistema Pet Shop");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Painel principal
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setBackground(new Color(204, 229, 255));
        painelPrincipal.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // espaçamento entre botões

        // Título
        JLabel titulo = new JLabel("Pet Shop Management");
        titulo.setFont(new Font("Segoe Print", Font.BOLD, 28));
        titulo.setForeground(new Color(51, 51, 102));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painelPrincipal.add(titulo, gbc);

        // Botões
        btnCadastroPet = new JButton("Cadastro Pet");
        btnCadastroPet.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnCadastroPet.setBackground(new Color(102, 204, 255));
        btnCadastroPet.setForeground(Color.WHITE);
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        painelPrincipal.add(btnCadastroPet, gbc);

        btnVendas = new JButton("Vendas");
        btnVendas.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnVendas.setBackground(new Color(102, 204, 255));
        btnVendas.setForeground(Color.WHITE);
        gbc.gridx = 1;
        painelPrincipal.add(btnVendas, gbc);

        btnAjudaVet = new JButton("Ajuda Vet");
        btnAjudaVet.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnAjudaVet.setBackground(new Color(102, 204, 255));
        btnAjudaVet.setForeground(Color.WHITE);
        gbc.gridy = 2;
        gbc.gridx = 0;
        painelPrincipal.add(btnAjudaVet, gbc);

        btnSair = new JButton("Sair");
        btnSair.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnSair.setBackground(new Color(255, 102, 102));
        btnSair.setForeground(Color.WHITE);
        gbc.gridx = 1;
        painelPrincipal.add(btnSair, gbc);

        add(painelPrincipal);

        // Ações dos botões
        btnCadastroPet.addActionListener(e -> new TelaCadastroPet().setVisible(true));
        btnVendas.addActionListener(e -> new TelaVendas().setVisible(true));
        btnAjudaVet.addActionListener(e -> new TelaAjudaVet().setVisible(true));
        btnSair.addActionListener(e -> System.exit(0));
    }

    // Tela CadastroPet provisória (substitua pela sua real)
    public static class TelaCadastroPet extends JFrame {
        public TelaCadastroPet() {
            setTitle("Cadastro Pet");
            setSize(400, 300);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JLabel lbl = new JLabel("Tela Cadastro Pet", SwingConstants.CENTER);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
            add(lbl);
        }
    }

    // Tela Vendas provisória
    public static class TelaVendas extends JFrame {
        public TelaVendas() {
            setTitle("Vendas");
            setSize(400, 300);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JLabel lbl = new JLabel("Tela Vendas", SwingConstants.CENTER);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
            add(lbl);
        }
    }

    // Tela AjudaVet provisória
    public static class TelaAjudaVet extends JFrame {
        public TelaAjudaVet() {
            setTitle("Ajuda Vet");
            setSize(400, 300);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JLabel lbl = new JLabel("Tela Ajuda Vet", SwingConstants.CENTER);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
            add(lbl);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}
