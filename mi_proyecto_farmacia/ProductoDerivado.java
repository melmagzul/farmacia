// Clase hija 1: Medicamento
class Medicamento extends Producto {
    private boolean requiereReceta;
    private String laboratorio;

    public Medicamento(String id, String nombre, double precioBase, int stock, boolean requiereReceta, String laboratorio) {
        super(id, nombre, precioBase, stock);
        this.requiereReceta = requiereReceta;
        this.laboratorio = laboratorio;
    }

    public boolean isRequiereReceta() { return requiereReceta; }
    public void setRequiereReceta(boolean requiereReceta) { this.requiereReceta = requiereReceta; }
    public String getLaboratorio() { return laboratorio; }
    public void setLaboratorio(String laboratorio) { this.laboratorio = laboratorio; }

    // Polimorfismo: sobreescritura para aplicar IVA y, si no requiere receta, un recargo menor
    @Override
    public double calcularPrecioFinal() {
        double iva = 0.12; // 12% IVA
        double base = getPrecioBase() * (1 + iva);
        double recargo = requiereReceta ? 0.0 : 0.03; // recargo por venta libre
        return Math.round(base * (1 + recargo) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Medicamento{" +
                "id='" + getId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", precioBase=" + getPrecioBase() +
                ", stock=" + getStock() +
                ", requiereReceta=" + requiereReceta +
                ", laboratorio='" + laboratorio + '\'' +
                ", precioFinal=" + calcularPrecioFinal() +
                '}';
    }
}

// Clase hija 2: Insumo (no medicinal, ej. cuidado personal)
class Insumo extends Producto {
    private String categoria;

    public Insumo(String id, String nombre, double precioBase, int stock, String categoria) {
        super(id, nombre, precioBase, stock);
        this.categoria = categoria;
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    // Polimorfismo: sobreescritura con IVA + margen
    @Override
    public double calcularPrecioFinal() {
        double iva = 0.12;
        double margen = 0.08;
        return Math.round(getPrecioBase() * (1 + iva + margen) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Insumo{" +
                "id='" + getId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", precioBase=" + getPrecioBase() +
                ", stock=" + getStock() +
                ", categoria='" + categoria + '\'' +
                ", precioFinal=" + calcularPrecioFinal() +
                '}';
    }
}
