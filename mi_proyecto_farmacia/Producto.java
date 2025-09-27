public abstract class Producto {
    // Encapsulamiento: atributos privados
    private String id;
    private String nombre;
    private double precioBase;
    private int stock;

    // Modificadores de acceso: public para el constructor y métodos
    public Producto(String id, String nombre, double precioBase, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    // Abstracción: método que se implementará de forma distinta en las hijas
    public abstract double calcularPrecioFinal();

    // Getters y setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return "Producto{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precioBase=" + precioBase +
                ", stock=" + stock +
                ", precioFinal=" + calcularPrecioFinal() +
                '}';
    }
}
