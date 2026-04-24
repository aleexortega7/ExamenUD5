public class Almacenamiento extends Productos{
    private double capacidad;
    private String tecnologia;
    private int stock;
    private double precio;

    public Almacenamiento(int id, String nombre, String descripcion, double capacidad, String tecnologia, int stock, double precio) {
        super(id, nombre, descripcion);
        this.capacidad = capacidad;
        this.tecnologia = tecnologia;
        this.stock = stock;
        this.precio = precio;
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
