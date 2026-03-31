package gonzalez.yair;

public class ProdcutoDigital extends Producto{

    private double tamagnoMB;

    public ProdcutoDigital(String nombreProdcuto, double precioBase, double tamagnoMB) {
        super(nombreProdcuto, precioBase);

        this.tamagnoMB = tamagnoMB;
    }

    public double calculaPrecioFinal(){
        return super.calculaPrecioFinal()  * 0.85;
    }
}
