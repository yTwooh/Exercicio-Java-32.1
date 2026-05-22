package visao;

import dao.CategoriaDAO;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.Categoria;

public final class FrmGerenciaCategoria extends JFrame {

    private JLabel JLTitulo;
    private JLabel JLPesquisar;

    private JTextField JTFPesquisar;

    private JButton JBPesquisar;
    private JButton JBNovo;
    private JButton JBEditar;
    private JButton JBExcluir;
    private JButton JBAtualizar;
    private JButton JBFechar;

    private JTable JTCategorias;
    private JScrollPane JSPCategorias;
    private DefaultTableModel modeloTabela;

    private final CategoriaDAO categoriaDAO;

    public FrmGerenciaCategoria() {
        iniciarComponentes();

        categoriaDAO = new CategoriaDAO();

        carregarTabelaCategorias();
    }

    private void iniciarComponentes() {
        setTitle("Gerenciar Categorias");
        setSize(750, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JLTitulo = new JLabel("Gerenciamento de Categorias");
        JLTitulo.setBounds(250, 20, 250, 25);
        add(JLTitulo);

        JLPesquisar = new JLabel("Pesquisar:");
        JLPesquisar.setBounds(30, 65, 80, 25);
        add(JLPesquisar);

        JTFPesquisar = new JTextField();
        JTFPesquisar.setBounds(110, 65, 420, 25);
        add(JTFPesquisar);

        JBPesquisar = new JButton("Buscar");
        JBPesquisar.setBounds(550, 65, 120, 25);
        add(JBPesquisar);

        modeloTabela = new DefaultTableModel();
        modeloTabela.addColumn("Código");
        modeloTabela.addColumn("Nome");
        modeloTabela.addColumn("Tamanho");
        modeloTabela.addColumn("Embalagem");

        JTCategorias = new JTable(modeloTabela);
        JSPCategorias = new JScrollPane(JTCategorias);
        JSPCategorias.setBounds(30, 110, 675, 250);
        add(JSPCategorias);

        JBNovo = new JButton("Novo");
        JBNovo.setBounds(30, 390, 100, 30);
        add(JBNovo);

        JBEditar = new JButton("Editar");
        JBEditar.setBounds(145, 390, 100, 30);
        add(JBEditar);

        JBExcluir = new JButton("Excluir");
        JBExcluir.setBounds(260, 390, 100, 30);
        add(JBExcluir);

        JBAtualizar = new JButton("Atualizar");
        JBAtualizar.setBounds(375, 390, 110, 30);
        add(JBAtualizar);

        JBFechar = new JButton("Fechar");
        JBFechar.setBounds(500, 390, 100, 30);
        add(JBFechar);

        JBPesquisar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBPesquisarActionPerformed(evt);
            }
        });

        JBNovo.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBNovoActionPerformed(evt);
            }
        });

        JBEditar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBEditarActionPerformed(evt);
            }
        });

        JBExcluir.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBExcluirActionPerformed(evt);
            }
        });

        JBAtualizar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBAtualizarActionPerformed(evt);
            }
        });

        JBFechar.addActionListener(this::JBFecharActionPerformed);
    }

    public void carregarTabelaCategorias() {
        modeloTabela.setNumRows(0);

        ArrayList<Categoria> lista = categoriaDAO.listarCategorias();

        for (int i = 0; i < lista.size(); i++) {
            Categoria categoria = lista.get(i);

            modeloTabela.addRow(new Object[]{
                categoria.getIdCategoria(),
                categoria.getNome(),
                categoria.getTamanho(),
                categoria.getEmbalagem()
            });
        }
    }

    private void pesquisarCategorias() {
        modeloTabela.setNumRows(0);

        String nome = JTFPesquisar.getText().trim();

        ArrayList<Categoria> lista;

        if (nome.length() == 0) {
            lista = categoriaDAO.listarCategorias();
        } else {
            lista = categoriaDAO.pesquisarCategoria(nome);
        }

        for (int i = 0; i < lista.size(); i++) {
            Categoria categoria = lista.get(i);

            modeloTabela.addRow(new Object[]{
                categoria.getIdCategoria(),
                categoria.getNome(),
                categoria.getTamanho(),
                categoria.getEmbalagem()
            });
        }
    }

    private Categoria pegarCategoriaSelecionada() {
        int linha = JTCategorias.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(null, "Selecione uma categoria na tabela.");
            return null;
        }

        int idCategoria = Integer.parseInt(JTCategorias.getValueAt(linha, 0).toString());

        Categoria categoria = categoriaDAO.buscarCategoria(idCategoria);

        return categoria;
    }

    private void JBPesquisarActionPerformed(java.awt.event.ActionEvent evt) {
        pesquisarCategorias();
    }

    private void JBNovoActionPerformed(java.awt.event.ActionEvent evt) {
        FrmCadastroCategoria tela = new FrmCadastroCategoria(this, null);
        tela.setVisible(true);
    }

    private void JBEditarActionPerformed(java.awt.event.ActionEvent evt) {
        Categoria categoria = pegarCategoriaSelecionada();

        if (categoria != null) {
            FrmCadastroCategoria tela = new FrmCadastroCategoria(this, categoria);
            tela.setVisible(true);
        }
    }

    private void JBExcluirActionPerformed(java.awt.event.ActionEvent evt) {
        Categoria categoria = pegarCategoriaSelecionada();

        if (categoria != null) {
            int resposta = JOptionPane.showConfirmDialog(
                    null,
                    "Deseja realmente excluir a categoria " + categoria.getNome() + "?",
                    "Confirmar exclusão",
                    JOptionPane.YES_NO_OPTION
            );

            if (resposta == JOptionPane.YES_OPTION) {
                boolean sucesso = categoriaDAO.excluirCategoria(categoria.getIdCategoria());

                if (sucesso == true) {
                    JOptionPane.showMessageDialog(null, "Categoria excluída com sucesso!");
                    carregarTabelaCategorias();
                } else {
                    JOptionPane.showMessageDialog(null, "Não foi possível excluir a categoria.");
                }
            }
        }
    }

    private void JBAtualizarActionPerformed(java.awt.event.ActionEvent evt) {
        JTFPesquisar.setText("");
        carregarTabelaCategorias(); 
    }

    private void JBFecharActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }

    public static void main(String[] args) {
        FrmGerenciaCategoria tela = new FrmGerenciaCategoria();
        tela.setVisible(true);
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
