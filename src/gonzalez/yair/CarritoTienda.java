package gonzalez.yair;

public class CarritoTienda {

    public static void main(String[] args) {

        Producto [] productos = {

                new Producto ("Libro java", 178.45),
                new ProductoFisico("FIFA 26 PS5", 1999.99, .05),
                new ProductoFisico("Libro Js", 345.9, 1.5),
                new ProdcutoDigital("Licencia AVAST", 300.99, 250),
                new ProdcutoDigital("Licencia OFFICE", 999.99, 568)
        };

        double totalPagar = 0;

        for (int i = 0; i < productos.length; i++) {
            System.out.println(productos[i].mostarInfo());
            totalPagar += productos[i].calculaPrecioFinal();  // Suma directamente;
            System.out.println("Precio final " + productos[i].calculaPrecioFinal());
        }
        System.out.println("Total a pagar: " + totalPagar);
    }
}
