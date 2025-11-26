package com.bixofeliz;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class TelaAjudaVet extends JFrame {

    private JLabel lblTitulo;
    private JTextArea txtInfo;
    private JScrollPane scroll;
    private JButton btnVoltar;

    public TelaAjudaVet() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Ajuda Veterinário");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        getContentPane().setBackground(new Color(230, 245, 255)); // cor de fundo suave
        setLayout(null);

        // Título
        lblTitulo = new JLabel("Ajuda Veterinário", SwingConstants.CENTER);
        lblTitulo.setBounds(50, 10, 420, 40);
        lblTitulo.setFont(new Font("Segoe Print", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(50, 50, 100));
        add(lblTitulo);

        // Área de texto com borda e scroll
        txtInfo = new JTextArea();
        txtInfo.setText(
            "Informações sobre atendimento veterinário:\n\n" +
            "📞 Contato: (00) 1234-5678\n" +
            "⏰ Horário: 08:00 - 18:00\n" +
            "🏥 Local: Rua dos Pets, 123\n\n" +
            "Dicas:\n" +
            "- Mantenha vacinação em dia\n" +
            "- Higiene e alimentação correta\n" +
            "- Leve seu pet para check-up regular"
        );
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);
        txtInfo.setBackground(new Color(245, 250, 255));
        txtInfo.setBorder(new LineBorder(new Color(100, 150, 200), 2, true));

        scroll = new JScrollPane(txtInfo);
        scroll.setBounds(40, 60, 440, 260);
        scroll.setBorder(null); // remove a borda do scroll
        add(scroll);

        // Botão Voltar com cor e fonte
        btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(210, 340, 100, 35);
        btnVoltar.setBackground(new Color(100, 150, 200));
        btnVoltar.setForeground(Color.WHITE);
        btnVoltar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnVoltar.setFocusPainted(false);
        btnVoltar.addActionListener(e -> dispose());
        add(btnVoltar);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new TelaAjudaVet().setVisible(true));
    }
}
