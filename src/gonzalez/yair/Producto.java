package gonzalez.yair;

public class Producto {

    private static int idSiguiente = 1;
    private int idProducto;
    private String nombreProdcuto;
    private double precioBase;

    public Producto (String nombreProdcuto, double precioBase){
        this.nombreProdcuto = nombreProdcuto;
        this.precioBase = precioBase;

        this.idProducto = idSiguiente;
        this.idSiguiente ++;
    }

    public double calculaPrecioFinal(){
        return this.precioBase;
    }

    public String mostarInfo(){
        return "-ID " + idProducto + " -Nombre: " + nombreProdcuto + " -Precio Base " + precioBase;
    }
}
