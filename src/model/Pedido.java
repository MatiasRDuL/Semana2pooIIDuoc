package model;

public abstract class Pedido {

    protected int idPedido;
    protected String direccionEntrega;
    protected int distanciaKm;

    public Pedido(int idPedido, String direccionEntrega, int distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
    }

    public String mostrarResumen() {
        return "=== Resumen de pedido ===\nID de pedido: " + idPedido + "\nDireccion de entrega: " +  direccionEntrega + "\nDistancia: " + distanciaKm + " km";
    }

    protected abstract void calcularTiempoEntrega();

    public void ejecutarCalculoTiempo(){
        calcularTiempoEntrega();
    }
}
