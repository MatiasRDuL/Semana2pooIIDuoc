package model;

public class PedidoExpress extends Pedido {

    private String nombreRepartidorEx;

    public PedidoExpress(int idPedido, String direccionEntrega, int distanciaKm, String nombreRepartidorEx) {
        super(idPedido, direccionEntrega, distanciaKm);
        this.nombreRepartidorEx = nombreRepartidorEx;
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() + "\nNombre Repartidor : " + nombreRepartidorEx;
    }

    @Override
    protected void calcularTiempoEntrega() {
        int entregaExpress;
        if (distanciaKm > 5){
            entregaExpress = 10 + 5;
        } else entregaExpress = 10;

        System.out.println("Tiempo estimado de entrega: " + entregaExpress + " minutos.");
    }
}
