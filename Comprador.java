public class Comprador implements Runnable {
    public static final int MAX_ENTRADAS_TOTAL = 4;
    public static final int MODO_COMPRA = 1;
    public static final int MODO_CANCELACION = 2;

    private String nombre;
    private VentaEntradas venta;
    private int totalAdquiridas;
    private int entradasActuales;
    private int modoOperacion;
    private int cantidadObjetivo;

    public Comprador(String nombre, VentaEntradas venta) {
        this.nombre = nombre;
        this.venta = venta;
        this.totalAdquiridas = 0;
        this.entradasActuales = 0;
    }

    public void configurarOperacion(int modoOperacion, int cantidadObjetivo) {
        this.modoOperacion = modoOperacion;
        this.cantidadObjetivo = cantidadObjetivo;
    }

    @Override
    public void run() {
        if (modoOperacion == MODO_COMPRA) {
            ejecutarCompras();
        } else if (modoOperacion == MODO_CANCELACION) {
            ejecutarCancelaciones();
        }
    }

    private void ejecutarCompras() {
        int compradasEnFase = 0;
        for (int i = 0; i < cantidadObjetivo; i++) {
            if (totalAdquiridas >= MAX_ENTRADAS_TOTAL) {
                System.out.println(nombre + " alcanzó el límite máximo de " + MAX_ENTRADAS_TOTAL + " entradas.");
                break;
            }
            if (venta.comprarEntrada()) {
                totalAdquiridas++;
                entradasActuales++;
                compradasEnFase++;
                System.out.println(nombre + " compró una entrada (Conserva: " + entradasActuales + " | Histórico: " + totalAdquiridas + "/4)");
            } else {
                System.out.println(nombre + " no pudo comprar: sin stock disponible.");
                break;
            }
            pausar();
        }
        System.out.println(nombre + " terminó fase de compra. Adquiridas en esta fase: " + compradasEnFase);
    }

    private void ejecutarCancelaciones() {
        int canceladasEnFase = 0;
        for (int i = 0; i < cantidadObjetivo; i++) {
            if (entradasActuales <= 0) {
                System.out.println(nombre + " no tiene entradas disponibles para devolver.");
                break;
            }
            if (venta.cancelarCompra()) {
                entradasActuales--;
                canceladasEnFase++;
                System.out.println(nombre + " devolvió una entrada (Conserva: " + entradasActuales + ")");
            } else {
                break;
            }
            pausar();
        }
        System.out.println(nombre + " terminó fase de cancelación. Devueltas en esta fase: " + canceladasEnFase);
    }

    private void pausar() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getTotalAdquiridas() {
        return totalAdquiridas;
    }

    public int getEntradasActuales() {
        return entradasActuales;
    }
}