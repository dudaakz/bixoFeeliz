import javax.swing.*;

public class TelaBrinquedoss extends JFrame {

    private JTextField txtNome;
    private JTextField txtTipo;
    private JTextField txtIdade;
    private JButton btnSalvar;
    private JButton btnLimpar;
    private JButton btnVoltar;

    public TelaBrinquedoss() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Cadastro de Brinquedos");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 20, 80, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(100, 20, 200, 25);
        add(txtNome);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(20, 60, 80, 25);
        add(lblTipo);

        txtTipo = new JTextField();
        txtTipo.setBounds(100, 60, 200, 25);
        add(txtTipo);

        JLabel lblIdade = new JLabel("Idade:");
        lblIdade.setBounds(20, 100, 80, 25);
        add(lblIdade);

        txtIdade = new JTextField();
        txtIdade.setBounds(100, 100, 80, 25);
        add(txtIdade);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(20, 150, 100, 30);
        add(btnSalvar);

        btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(140, 150, 100, 30);
        add(btnLimpar);

        btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(260, 150, 100, 30);
        add(btnVoltar);

        // Actions
        btnSalvar.addActionListener(e -> {
            if (txtNome.getText().isEmpty() || txtTipo.getText().isEmpty() || txtIdade.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                return;
            }
            JOptionPane.showMessageDialog(this, "Brinquedo cadastrado com sucesso!");
            limparCampos();
        });

        btnLimpar.addActionListener(e -> limparCampos());

        btnVoltar.addActionListener(e -> this.dispose()); // fecha a tela
    }

    private void limparCampos() {
        txtNome.setText("");
        txtTipo.setText("");
        txtIdade.setText("");
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new TelaBrinquedoss().setVisible(true));
    }
}

