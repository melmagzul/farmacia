import java.util.*;
import java.util.stream.Collectors;

public class Controlador {
    private final ArchivoUtil archivo;
    private final List<Producto> productos = new ArrayList<>();
    private final List<Cliente> clientes = new ArrayList<>();

    public Controlador(String rutaArchivo) {
        this.archivo = new ArchivoUtil(rutaArchivo);
    }

    public void cargarDesdeArchivo() {
        productos.clear();
        clientes.clear();
        List<String> lineas = archivo.leerLineas();
        for (String ln : lineas) {
            if (ln.isBlank()) continue;
            String[] t = ln.split(";", -1);
            String tipo = t[0];
            try {
                switch (tipo) {
                    case "PRODUCTO_MED" -> {
                        // PRODUCTO_MED;id;nombre;precioBase;stock;requiereReceta;laboratorio
                        Producto p = new Medicamento(t[1], t[2], Double.parseDouble(t[3]), Integer.parseInt(t[4]),
                                Boolean.parseBoolean(t[5]), t[6]);
                        productos.add(p);
                    }
                    case "PRODUCTO_INS" -> {
                        // PRODUCTO_INS;id;nombre;precioBase;stock;categoria
                        Producto p = new Insumo(t[1], t[2], Double.parseDouble(t[3]), Integer.parseInt(t[4]), t[5]);
                        productos.add(p);
                    }
                    case "CLIENTE" -> {
                        // CLIENTE;id;nombre;telefono
                        Cliente c = new Cliente(t[1], t[2], t[3]);
                        clientes.add(c);
                    }
                }
            } catch (Exception ex) {
                System.out.println("Línea inválida: " + ln + " -> " + ex.getMessage());
            }
        }
    }

    public void guardarEnArchivo() {
        List<String> out = new ArrayList<>();
        for (Producto p : productos) {
            if (p instanceof Medicamento m) {
                out.add(String.join(";", Arrays.asList("PRODUCTO_MED", m.getId(), m.getNombre(),
                        String.valueOf(m.getPrecioBase()), String.valueOf(m.getStock()),
                        String.valueOf(m.isRequiereReceta()), m.getLaboratorio())));
            } else if (p instanceof Insumo i) {
                out.add(String.join(";", Arrays.asList("PRODUCTO_INS", i.getId(), i.getNombre(),
                        String.valueOf(i.getPrecioBase()), String.valueOf(i.getStock()), i.getCategoria())));
            }
        }
        for (Cliente c : clientes) {
            out.add(String.join(";", Arrays.asList("CLIENTE", c.getId(), c.getNombre(), c.getTelefono())));
        }
        archivo.escribirLineas(out);
        System.out.println("Datos guardados en archivo.");
    }

    // ------- CRUD Productos -------
    public void crearProducto(Producto p) {
        if (buscarProducto(p.getId()) != null) {
            System.out.println("Ya existe un producto con ID " + p.getId());
            return;
        }
        productos.add(p);
        System.out.println("Producto creado: " + p);
    }

    public Producto buscarProducto(String id) {
        return productos.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
    }

    public void modificarProducto(Producto actualizado) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getId().equals(actualizado.getId())) {
                productos.set(i, actualizado);
                System.out.println("Producto modificado.");
                return;
            }
        }
        System.out.println("No se encontró el producto.");
    }

    public void eliminarProducto(String id) {
        boolean removed = productos.removeIf(p -> p.getId().equals(id));
        System.out.println(removed ? "Producto eliminado." : "No se encontró el producto.");
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }
        System.out.println("\n--- Lista de Productos (" + productos.size() + ") ---");
        productos.forEach(System.out::println);
        double promedio = productos.stream().collect(Collectors.averagingDouble(Producto::calcularPrecioFinal));
        System.out.println("Precio final promedio: " + Math.round(promedio * 100.0) / 100.0);
    }

    // ------- CRUD Clientes -------
    public void crearCliente(Cliente c) {
        if (buscarCliente(c.getId()) != null) {
            System.out.println("Ya existe un cliente con ID " + c.getId());
            return;
        }
        clientes.add(c);
        System.out.println("Cliente creado: " + c);
    }

    public Cliente buscarCliente(String id) {
        return clientes.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
    }

    public void modificarCliente(Cliente actualizado) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId().equals(actualizado.getId())) {
                clientes.set(i, actualizado);
                System.out.println("Cliente modificado.");
                return;
            }
        }
        System.out.println("No se encontró el cliente.");
    }

    public void eliminarCliente(String id) {
        boolean removed = clientes.removeIf(x -> x.getId().equals(id));
        System.out.println(removed ? "Cliente eliminado." : "No se encontró el cliente.");
    }

    public void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes.");
            return;
        }
        System.out.println("\n--- Lista de Clientes (" + clientes.size() + ") ---");
        clientes.forEach(System.out::println);
    }
}
