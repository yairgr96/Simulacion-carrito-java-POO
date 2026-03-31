package gonzalez.yair;

public class ProductoFisico extends Producto{
    private double pesoEnvio;
    public ProductoFisico(String nombreProdcuto, double precioBase, double pesoEnvio) {
        super(nombreProdcuto, precioBase);

        this.pesoEnvio = pesoEnvio;
    }

    public double calculaPrecioFinal(){
        return super.calculaPrecioFinal() + (pesoEnvio * 3.5);
    }
}
