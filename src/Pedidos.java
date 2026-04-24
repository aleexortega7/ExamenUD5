public class Pedidos {
    private String fecha;
    private Estado estado;
    private double importe;

    public Pedidos(String fecha, Estado estado, double importe) {
        this.fecha = fecha;
        this.estado = estado;
        this.importe = importe;
    }
}
