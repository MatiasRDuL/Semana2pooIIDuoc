package model;

public class PedidoEncomienda extends Pedido {

    private String nombreRemitente;


    public PedidoEncomienda(int idPedido, String direccionEntrega, int distanciaKm, String nombreRemitente) {
        super(idPedido, direccionEntrega, distanciaKm);
        this.nombreRemitente = nombreRemitente;
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() + "\nNombre de remitente: " + nombreRemitente;
    }

    @Override
    protected void calcularTiempoEntrega() {
        int entregaPaquete = (int) Math.ceil(20 + (1.5 * distanciaKm));
        System.out.println("Tiempo estimado de entrega: " + entregaPaquete + " minutos.");
    }
}
