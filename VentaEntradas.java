public class VentaEntradas {
    private int entradasDisponibles;
    private int entradasCompradas;
    private int entradasCanceladas;

    public VentaEntradas(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        this.entradasDisponibles = cantidad;
        this.entradasCompradas = 0;
        this.entradasCanceladas = 0;
    }

    public synchronized boolean comprarEntrada() {
        if (entradasDisponibles == 0) {
            return false;
        }
        entradasDisponibles--;
        entradasCompradas++;
        return true;
    }

    public synchronized boolean cancelarCompra() {
        if (getEntradasVendidasNetas() <= 0) {
            return false;
        }
        entradasDisponibles++;
        entradasCanceladas++;
        return true;
    }

    public synchronized int getEntradasDisponibles() {
        return entradasDisponibles;
    }

    public synchronized int getEntradasCompradas() {
        return entradasCompradas;
    }

    public synchronized int getEntradasCanceladas() {
        return entradasCanceladas;
    }

    public synchronized int getEntradasVendidasNetas() {
        return entradasCompradas - entradasCanceladas;
    }
}