package visao;

import dao.CategoriaDAO;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import modelo.Categoria;

public class FrmCadastroCategoria extends JFrame {

    private JLabel JLNome;
    private JLabel JLTamanho;
    private JLabel JLEmbalagem;

    private JTextField JTFNome;
    private JComboBox<String> JCTamanho;
    private JComboBox<String> JCEmbalagem;

    private JButton JBSalvar;
    private JButton JBLimpar;
    private JButton JBCancelar;

    private CategoriaDAO categoriaDAO = new CategoriaDAO();
    private Categoria categoriaAlterar;
    private FrmGerenciaCategoria telaGerencia;

    public FrmCadastroCategoria() {
        iniciarComponentes();

        categoriaDAO = new CategoriaDAO();
        categoriaAlterar = null;
        telaGerencia = null;
    }

    public FrmCadastroCategoria(FrmGerenciaCategoria telaGerencia, Categoria categoriaAlterar) {
        iniciarComponentes();

        this.categoriaDAO = new CategoriaDAO();
        this.telaGerencia = telaGerencia;
        this.categoriaAlterar = categoriaAlterar;

        carregarDadosCategoria();
    }

    private void iniciarComponentes() {
        setTitle("Cadastro de Categoria");
        setSize(430, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JLNome = new JLabel("Nome:");
        JLNome.setBounds(30, 30, 100, 25);
        add(JLNome);

        JTFNome = new JTextField();
        JTFNome.setBounds(130, 30, 230, 25);
        add(JTFNome);

        JLTamanho = new JLabel("Tamanho:");
        JLTamanho.setBounds(30, 75, 100, 25);
        add(JLTamanho);

        JCTamanho = new JComboBox<>();
        JCTamanho.addItem("Pequeno");
        JCTamanho.addItem("Médio");
        JCTamanho.addItem("Grande");
        JCTamanho.setBounds(130, 75, 230, 25);
        add(JCTamanho);

        JLEmbalagem = new JLabel("Embalagem:");
        JLEmbalagem.setBounds(30, 120, 100, 25);
        add(JLEmbalagem);

        JCEmbalagem = new JComboBox<>();
        JCEmbalagem.addItem("Lata");
        JCEmbalagem.addItem("Vidro");
        JCEmbalagem.addItem("Plástico");
        JCEmbalagem.setBounds(130, 120, 230, 25);
        add(JCEmbalagem);

        JBSalvar = new JButton("Salvar");
        JBSalvar.setBounds(40, 190, 100, 30);
        add(JBSalvar);

        JBLimpar = new JButton("Limpar");
        JBLimpar.setBounds(155, 190, 100, 30);
        add(JBLimpar);

        JBCancelar = new JButton("Cancelar");
        JBCancelar.setBounds(270, 190, 100, 30);
        add(JBCancelar);

        JBSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBSalvarActionPerformed(evt);
            }
        });

        JBLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBLimparActionPerformed(evt);
            }
        });

        JBCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBCancelarActionPerformed(evt);
            }
        });
    }

    private void carregarDadosCategoria() {
        if (categoriaAlterar != null) {
            setTitle("Alterar Categoria");

            JTFNome.setText(categoriaAlterar.getNome());
            JCTamanho.setSelectedItem(categoriaAlterar.getTamanho());
            JCEmbalagem.setSelectedItem(categoriaAlterar.getEmbalagem());
        }
    }

    private void JBSalvarActionPerformed(java.awt.event.ActionEvent evt) {
        String nome = JTFNome.getText().trim();
        String tamanho = JCTamanho.getSelectedItem().toString();
        String embalagem = JCEmbalagem.getSelectedItem().toString();

        if (nome.length() < 2) {
            JOptionPane.showMessageDialog(null, "Informe o nome da categoria com pelo menos 2 caracteres.");
            JTFNome.requestFocus();
            return;
        }

        Categoria categoria = new Categoria();

        categoria.setNome(nome);
        categoria.setTamanho(tamanho);
        categoria.setEmbalagem(embalagem);

        boolean sucesso;

        if (categoriaAlterar == null) {
            sucesso = categoriaDAO.cadastrarCategoria(categoria);

            if (sucesso == true) {
                JOptionPane.showMessageDialog(null, "Categoria cadastrada com sucesso!");
                limparCampos();

                if (telaGerencia != null) {
                    telaGerencia.carregarTabelaCategorias();
                }

                this.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Não foi possível cadastrar a categoria.");
            }

        } else {
            categoria.setIdCategoria(categoriaAlterar.getIdCategoria());

            sucesso = categoriaDAO.alterarCategoria(categoria);

            if (sucesso == true) {
                JOptionPane.showMessageDialog(null, "Categoria alterada com sucesso!");

                if (telaGerencia != null) {
                    telaGerencia.carregarTabelaCategorias();
                }

                this.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Não foi possível alterar a categoria.");
            }
        }
    }

    private void JBLimparActionPerformed(java.awt.event.ActionEvent evt) {
        limparCampos();
    }

    private void JBCancelarActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }

    private void limparCampos() {
        JTFNome.setText("");
        JCTamanho.setSelectedIndex(0);
        JCEmbalagem.setSelectedIndex(0);
        JTFNome.requestFocus();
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
