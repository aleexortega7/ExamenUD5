public class Perifericos extends Productos{
    private String conexion;
    private String dimensiones;
    private double tamanio;
    private int stock;
    private double precio;

    public Perifericos(int id, String nombre, String descripcion, String conexion, String dimensiones, double tamanio, int stock, double precio) {
        super(id, nombre, descripcion);
        this.conexion = conexion;
        this.dimensiones = dimensiones;
        this.tamanio = tamanio;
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
