package ui;

import model.Pedido;
import model.PedidoComida;
import model.PedidoEncomienda;
import model.PedidoExpress;

public class Main {
    public static void main(String[] args) {

        Pedido p1 = new PedidoComida(123, "Calle comida 1234", 15, "Restaurante Rico muy Rico");
        Pedido p2 = new PedidoEncomienda(124, "Calle encomienda 1234", 20, "Tio Lucho");
        Pedido p3 = new PedidoExpress(125,"Calle express 1234", 7, "Javier Ramirez");

        System.out.println(p1.mostrarResumen());
        p1.ejecutarCalculoTiempo();
        System.out.println();
        System.out.println(p2.mostrarResumen());
        p2.ejecutarCalculoTiempo();
        System.out.println();
        System.out.println(p3.mostrarResumen());
        p3.ejecutarCalculoTiempo();
        System.out.println();

    }
}