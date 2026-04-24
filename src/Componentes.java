public class Componentes extends Productos {
    private int stock;
    private double precio;
    private double capacidad;
    private String velocidad;

    public Componentes(int id, String nombre, String descripcion, int stock, double precio, double capacidad, String velocidad) {
        super(id, nombre, descripcion);
        this.stock = stock;
        this.precio = precio;
        this.capacidad = capacidad;
        this.velocidad = velocidad;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }
    public int ActualizarCantidad(int stock){
        stock=this.stock;
        return stock-1;
    }

}
