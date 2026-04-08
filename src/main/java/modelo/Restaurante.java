package modelo;

import java.util.Scanner;

public class Restaurante extends Empresa {
    private String tipoComida;
    private double precoMedio;
    
    public Restaurante(){
        this.tipoComida = "";
        this.precoMedio = 0;
    }

    public Restaurante(String tipoComida, double precoMedio, String nome, String endereco, String cidade, String estado, String cep, String telefone) {
        super(nome, endereco, cidade, estado, cep, telefone);
        this.tipoComida = tipoComida;
        this.precoMedio = precoMedio;
    }

    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    public double getPrecoMedio() {
        return precoMedio;
    }

    public void setPrecoMedio(double precoMedio) {
        this.precoMedio = precoMedio;
    }
    
    @Override
    public void solicitarDados() {
        super.solicitarDados();
        Scanner sc = new Scanner(System.in);
        System.out.print("Tipo de comida: ");
        this.tipoComida = sc.nextLine();
        System.out.print("Preço médio do prato: ");
        this.precoMedio = sc.nextDouble();
    }

    @Override
    public void imprimirDados() {
        super.imprimirDados();
        System.out.println("Tipo de Comida: " + tipoComida);
        System.out.printf("Preço Médio: R$ %.2f%n", precoMedio);
    }
}
