package com.bixofeliz;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class TelaVendas extends JFrame {

    private JLabel lblTitulo;
    private JTable tabelaVendas;
    private JScrollPane scrollTabela;
    private JButton btnAdicionar, btnRemover, btnVoltar;

    public TelaVendas() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Vendas");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 245, 255));
        setLayout(null);

        // Título
        lblTitulo = new JLabel("Controle de Vendas", SwingConstants.CENTER);
        lblTitulo.setBounds(100, 10, 400, 40);
        lblTitulo.setFont(new Font("Segoe Print", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(50, 50, 100));
        add(lblTitulo);

        // Tabela de vendas
        String[] colunas = {"ID", "Produto", "Quantidade", "Preço Unitário", "Total"};
        Object[][] dados = {}; // Inicialmente vazia
        tabelaVendas = new JTable(dados, colunas);
        tabelaVendas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabelaVendas.setRowHeight(25);
        tabelaVendas.setFillsViewportHeight(true);

        scrollTabela = new JScrollPane(tabelaVendas);
        scrollTabela.setBounds(30, 60, 520, 250);
        scrollTabela.setBorder(new LineBorder(new Color(100, 150, 200), 2, true));
        add(scrollTabela);

        // Botões
        btnAdicionar = new JButton("Adicionar");
        btnAdicionar.setBounds(50, 330, 120, 35);
        btnAdicionar.setBackground(new Color(100, 150, 200));
        btnAdicionar.setForeground(Color.WHITE);
        btnAdicionar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAdicionar.setFocusPainted(false);
        btnAdicionar.addActionListener(e -> adicionarVenda());
        add(btnAdicionar);

        btnRemover = new JButton("Remover");
        btnRemover.setBounds(200, 330, 120, 35);
        btnRemover.setBackground(new Color(100, 150, 200));
        btnRemover.setForeground(Color.WHITE);
        btnRemover.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRemover.setFocusPainted(false);
        btnRemover.addActionListener(e -> removerVenda());
        add(btnRemover);

        btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(450, 330, 100, 35);
        btnVoltar.setBackground(new Color(100, 150, 200));
        btnVoltar.setForeground(Color.WHITE);
        btnVoltar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVoltar.setFocusPainted(false);
        btnVoltar.addActionListener(e -> dispose());
        add(btnVoltar);
    }

    // Ações simuladas
    private void adicionarVenda() {
        JOptionPane.showMessageDialog(this, "Adicionar venda (implementar lógica).");
    }

    private void removerVenda() {
        JOptionPane.showMessageDialog(this, "Remover venda (implementar lógica).");
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new TelaVendas().setVisible(true));
    }
}
