package modelo;

import javax.swing.JOptionPane;

public class Empresa extends Object{
    private String nome;
    private String endereco;
    private String cidade;
    private String estado;
    private String cep;
    private String telefone;
    
    public Empresa(){
        this("","","","","","");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Empresa(String nome, String endereco, String cidade, String estado, String cep, String telefone) {
        this.nome = nome;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.telefone = telefone;
    }
    
    public void leitura(){
        setNome(JOptionPane.showInputDialog("Digite o Nome:"));
        setEndereco(JOptionPane.showInputDialog("Digite o Endereco:"));
        setCidade(JOptionPane.showInputDialog("Digite a Cidade:"));
        setEstado(JOptionPane.showInputDialog("Digite o Estado:"));
        setCep(JOptionPane.showInputDialog("Digite o CEP:"));
        setTelefone(JOptionPane.showInputDialog("Digite o Telefone:"));
    }
    
    public void imprimir(){
        System.out.println("Nome:" + getNome());
        System.out.println("Endereco:" + getEndereco());
        System.out.println("Cidade:" + getCidade());
        System.out.println("Estado:" + getEstado());
        System.out.println("CEP:" + getCep());
        System.out.println("Telefone:" + getTelefone());
    }

    void solicitarDados() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void imprimirDados() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
