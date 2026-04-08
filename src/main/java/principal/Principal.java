package principal;

import modelo.Restaurante; // <- troca o import

public class Principal {

    public static void main(String[] args) {
        Restaurante xyz = new Restaurante(); // <- troca a classe
        xyz.leitura();
        xyz.imprimir();
    }
}
