/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Stock;

/**
 *
 * @author rinal
 */
public class MainStock {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Inventario inventario = new Inventario();
        
              
        inventario.agregarProducto(new Producto("1", "Pan", 500, 20, CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("2", "Celular", 2500, 15, CategoriaProducto.ELECTRONICA));
        inventario.agregarProducto(new Producto("3", "Camisa", 1200, 30, CategoriaProducto.ROPA));
        inventario.agregarProducto(new Producto("4", "Silla", 3000, 10, CategoriaProducto.HOGAR));
        inventario.agregarProducto(new Producto("5", "Notebook", 2800, 5, CategoriaProducto.ELECTRONICA));

        System.out.println("\n--- Listado de productos ---");
        inventario.listarProductos();

        System.out.println("\n--- Buscar producto por ID (3) ---");
        System.out.println(inventario.buscarProductoPorId("3"));

        System.out.println("\n--- Filtrar por categoría ELECTRONICA ---");
        inventario.filtrarPorCategoria(CategoriaProducto.ELECTRONICA);

        System.out.println("\n--- Eliminar producto ID 2 ---");
        inventario.eliminarProducto("2");
        inventario.listarProductos();

        System.out.println("\n--- Actualizar stock de producto ID 1 ---");
        inventario.actualizarStock("1", 50);
        System.out.println(inventario.buscarProductoPorId("1"));

        System.out.println("\n--- Total de stock disponible ---");
        System.out.println(inventario.obtenerTotalStock());

        System.out.println("\n--- Producto con mayor stock ---");
        System.out.println(inventario.obtenerProductoConMayorStock());

        System.out.println("\n--- Filtrar productos con precio entre $1000 y $3000 ---");
        inventario.filtrarProductosPorPrecio(1000, 3000);

        System.out.println("\n--- Categorías disponibles ---");
        inventario.mostrarCategoriasDisponibles();
    }
        
}
    

