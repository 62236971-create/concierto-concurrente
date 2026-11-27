public class Main {
    public static void main(String[] args) {
        // Configuración inicial antes de la simulación
        int stockInicial = 6;

        // Cantidades Fase 1 (Compras iniciales)
        int compraF1_C1 = 3;
        int compraF1_C2 = 2;
        int compraF1_C3 = 1;

        // Cantidades Fase 2 (Cancelaciones)
        int cancelaF2_C1 = 2;
        int cancelaF2_C2 = 1;
        int cancelaF2_C3 = 0;

        // Cantidades Fase 3 (Segunda compra)
        int compraF3_C1 = 1;
        int compraF3_C2 = 1;
        int compraF3_C3 = 1;

        VentaEntradas venta = new VentaEntradas(stockInicial);

        Comprador c1 = new Comprador("Comprador 1", venta);
        Comprador c2 = new Comprador("Comprador 2", venta);
        Comprador c3 = new Comprador("Comprador 3", venta);

        try {
            // ================= FASE 1 =================
            System.out.println("=== FASE 1: COMPRAS INICIALES ===");
            c1.configurarOperacion(Comprador.MODO_COMPRA, compraF1_C1);
            c2.configurarOperacion(Comprador.MODO_COMPRA, compraF1_C2);
            c3.configurarOperacion(Comprador.MODO_COMPRA, compraF1_C3);
            ejecutarHilos(c1, c2, c3);
            mostrarEstadoFase("Fin Fase 1", venta);

            // ================= FASE 2 =================
            System.out.println("\n=== FASE 2: CANCELACIONES ===");
            c1.configurarOperacion(Comprador.MODO_CANCELACION, cancelaF2_C1);
            c2.configurarOperacion(Comprador.MODO_CANCELACION, cancelaF2_C2);
            c3.configurarOperacion(Comprador.MODO_CANCELACION, cancelaF2_C3);
            ejecutarHilos(c1, c2, c3);
            mostrarEstadoFase("Fin Fase 2", venta);

            // ================= FASE 3 =================
            System.out.println("\n=== FASE 3: SEGUNDA COMPRA ===");
            c1.configurarOperacion(Comprador.MODO_COMPRA, compraF3_C1);
            c2.configurarOperacion(Comprador.MODO_COMPRA, compraF3_C2);
            c3.configurarOperacion(Comprador.MODO_COMPRA, compraF3_C3);
            ejecutarHilos(c1, c2, c3);
            mostrarEstadoFase("Fin Fase 3", venta);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Simulación interrumpida.");
            return;
        }

        // ================= RESUMEN FINAL =================
        System.out.println("\n==========================================");
        System.out.println("RESULTADO AL FINALIZAR LA SIMULACIÓN");
        System.out.println("Compras realizadas: " + venta.getEntradasCompradas() + " entradas.");
        System.out.println("Entradas canceladas: " + venta.getEntradasCanceladas() + " entradas.");
        System.out.println("Entradas vendidas netas: " + venta.getEntradasVendidasNetas() + " entradas.");
        System.out.println("Entradas disponibles: " + venta.getEntradasDisponibles() + ".");
        System.out.println("------------------------------------------");
        System.out.println(c1.getNombre() + " -> Total adquiridas: " + c1.getTotalAdquiridas() + " | Conserva: " + c1.getEntradasActuales());
        System.out.println(c2.getNombre() + " -> Total adquiridas: " + c2.getTotalAdquiridas() + " | Conserva: " + c2.getEntradasActuales());
        System.out.println(c3.getNombre() + " -> Total adquiridas: " + c3.getTotalAdquiridas() + " | Conserva: " + c3.getEntradasActuales());
        System.out.println("==========================================");
    }

    private static void ejecutarHilos(Comprador c1, Comprador c2, Comprador c3) throws InterruptedException {
        Thread h1 = new Thread(c1);
        Thread h2 = new Thread(c2);
        Thread h3 = new Thread(c3);

        h1.start();
        h2.start();
        h3.start();

        h1.join();
        h2.join();
        h3.join();
    }

    private static void mostrarEstadoFase(String etiqueta, VentaEntradas venta) {
        System.out.println("[" + etiqueta + "] Stock disponible: " + venta.getEntradasDisponibles()
                + " | Ventas netas: " + venta.getEntradasVendidasNetas());
    }
}