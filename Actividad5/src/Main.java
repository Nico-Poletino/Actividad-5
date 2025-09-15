import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Producto producto1 = new Producto("P001", "Laptop", 1500.0);
        Producto producto2 = new Producto("P002", "Mouse", 25.0);
        Producto producto3 = new Producto("P001", "Laptop Gaming", 2000.0);
        Producto producto4 = new Producto("P003", "Teclado", 75.0);
        Producto producto5 = new Producto("P002", "Mouse Inalámbrico", 35.0);
        Producto producto6 = new Producto("P004", "Monitor", 300.0);
        Producto producto7 = new Producto("P001", "Laptop Pro", 2500.0);
        
        System.out.println("\nPrueba de equals() y hashCode()\n");
        System.out.println("producto1.equals(producto3): " + producto1.equals(producto3));
        System.out.println("producto1.hashCode() == producto3.hashCode(): " + (producto1.hashCode() == producto3.hashCode()));
        
        Set<Producto> conjuntoProductos = new HashSet<>();
        conjuntoProductos.add(producto1);
        conjuntoProductos.add(producto2);
        conjuntoProductos.add(producto3);
        conjuntoProductos.add(producto4);
        conjuntoProductos.add(producto5);
        conjuntoProductos.add(producto6);
        conjuntoProductos.add(producto7);
        
        System.out.println("\nResultado con HashSet");
        System.out.println("Productos creados: 7");
        System.out.println("Productos únicos en HashSet: " + conjuntoProductos.size());
        System.out.println("Productos en el conjunto:");
        for (Producto producto : conjuntoProductos) {
            System.out.println("- " + producto);
        }
    }
}