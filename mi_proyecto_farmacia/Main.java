import java.util.Scanner;

public class Main {
    private static final String RUTA_ARCHIVO = "datos.txt";

    public static void main(String[] args) {
        Controlador ctrl = new Controlador(RUTA_ARCHIVO);
        ctrl.cargarDesdeArchivo(); // intenta leer datos previos

        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE FARMACIA (POO + CRUD + Archivos) ===");
            System.out.println("1) Listar productos");
            System.out.println("2) Crear producto");
            System.out.println("3) Modificar producto");
            System.out.println("4) Eliminar producto");
            System.out.println("5) Listar clientes");
            System.out.println("6) Crear cliente");
            System.out.println("7) Modificar cliente");
            System.out.println("8) Eliminar cliente");
            System.out.println("9) Guardar todo");
            System.out.println("0) Salir");
            System.out.print("Seleccione: ");
            while (!sc.hasNextInt()) { System.out.print("Ingrese un número: "); sc.next(); }
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> ctrl.listarProductos();
                case 2 -> crearProducto(sc, ctrl);
                case 3 -> modificarProducto(sc, ctrl);
                case 4 -> eliminarProducto(sc, ctrl);
                case 5 -> ctrl.listarClientes();
                case 6 -> crearCliente(sc, ctrl);
                case 7 -> modificarCliente(sc, ctrl);
                case 8 -> eliminarCliente(sc, ctrl);
                case 9 -> ctrl.guardarEnArchivo();
                case 0 -> {
                    ctrl.guardarEnArchivo();
                    System.out.println("Saliendo. ¡Hasta luego!");
                }
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void crearProducto(Scanner sc, Controlador ctrl) {
        System.out.println("\n--- Crear Producto ---");
        System.out.print("Tipo (1=Medicamento, 2=Insumo): ");
        int tipo = Integer.parseInt(sc.nextLine());
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio base: ");
        double precio = Double.parseDouble(sc.nextLine());
        System.out.print("Stock: ");
        int stock = Integer.parseInt(sc.nextLine());

        if (tipo == 1) {
            System.out.print("¿Requiere receta? (true/false): ");
            boolean receta = Boolean.parseBoolean(sc.nextLine());
            System.out.print("Laboratorio: ");
            String lab = sc.nextLine();
            Producto p = new Medicamento(id, nombre, precio, stock, receta, lab);
            ctrl.crearProducto(p);
        } else {
            System.out.print("Categoría (ej. \"Cuidado Personal\"): ");
            String cat = sc.nextLine();
            Producto p = new Insumo(id, nombre, precio, stock, cat);
            ctrl.crearProducto(p);
        }
    }

    private static void modificarProducto(Scanner sc, Controlador ctrl) {
        System.out.println("\n--- Modificar Producto ---");
        System.out.print("ID del producto: ");
        String id = sc.nextLine();
        Producto actual = ctrl.buscarProducto(id);
        if (actual == null) {
            System.out.println("No existe un producto con ese ID.");
            return;
        }
        System.out.println("Actual: " + actual);
        System.out.print("Nuevo nombre (enter para dejar igual): ");
        String nombre = sc.nextLine();
        if (!nombre.isBlank()) actual.setNombre(nombre);
        System.out.print("Nuevo precio base (enter para dejar igual): ");
        String precioStr = sc.nextLine();
        if (!precioStr.isBlank()) actual.setPrecioBase(Double.parseDouble(precioStr));
        System.out.print("Nuevo stock (enter para dejar igual): ");
        String stockStr = sc.nextLine();
        if (!stockStr.isBlank()) actual.setStock(Integer.parseInt(stockStr));

        if (actual instanceof Medicamento m) {
            System.out.print("¿Requiere receta? (true/false/enter): ");
            String r = sc.nextLine();
            if (!r.isBlank()) m.setRequiereReceta(Boolean.parseBoolean(r));
            System.out.print("Laboratorio (enter para dejar igual): ");
            String lab = sc.nextLine();
            if (!lab.isBlank()) m.setLaboratorio(lab);
        } else if (actual instanceof Insumo i) {
            System.out.print("Categoría (enter para dejar igual): ");
            String c = sc.nextLine();
            if (!c.isBlank()) i.setCategoria(c);
        }

        ctrl.modificarProducto(actual);
    }

    private static void eliminarProducto(Scanner sc, Controlador ctrl) {
        System.out.println("\n--- Eliminar Producto ---");
        System.out.print("ID del producto: ");
        String id = sc.nextLine();
        ctrl.eliminarProducto(id);
    }

    private static void crearCliente(Scanner sc, Controlador ctrl) {
        System.out.println("\n--- Crear Cliente ---");
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Teléfono: ");
        String tel = sc.nextLine();
        Cliente c = new Cliente(id, nombre, tel);
        ctrl.crearCliente(c);
    }

    private static void modificarCliente(Scanner sc, Controlador ctrl) {
        System.out.println("\n--- Modificar Cliente ---");
        System.out.print("ID del cliente: ");
        String id = sc.nextLine();
        Cliente c = ctrl.buscarCliente(id);
        if (c == null) {
            System.out.println("No existe un cliente con ese ID.");
            return;
        }
        System.out.println("Actual: " + c);
        System.out.print("Nuevo nombre (enter para dejar igual): ");
        String nombre = sc.nextLine();
        if (!nombre.isBlank()) c.setNombre(nombre);
        System.out.print("Nuevo teléfono (enter para dejar igual): ");
        String tel = sc.nextLine();
        if (!tel.isBlank()) c.setTelefono(tel);
        ctrl.modificarCliente(c);
    }

    private static void eliminarCliente(Scanner sc, Controlador ctrl) {
        System.out.println("\n--- Eliminar Cliente ---");
        System.out.print("ID del cliente: ");
        String id = sc.nextLine();
        ctrl.eliminarCliente(id);
    }
}
