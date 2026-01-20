package model;

public class PedidoComida extends Pedido{

    private String nombreRestaurante;

    public PedidoComida(int idPedido, String direccionEntrega, int distanciaKm, String nombreRestaurante) {
        super(idPedido, direccionEntrega, distanciaKm);
        this.nombreRestaurante = nombreRestaurante;
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() + "\nNombre de restaurante: " + nombreRestaurante;
    }

    @Override
    protected void calcularTiempoEntrega() {
        int entregaComida = 15 + (2 * distanciaKm);
        System.out.println("Tiempo estimado de entrega: " + entregaComida + " minutos.");
    }
}