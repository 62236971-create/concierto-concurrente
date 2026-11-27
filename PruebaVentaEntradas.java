public class PruebaVentaEntradas {
    public static void main(String[] args) throws InterruptedException {
        // PRUEBA 1: No cancelar si no hay ventas netas
        VentaEntradas v1 = new VentaEntradas(6);
        if (v1.cancelarCompra()) {
            throw new AssertionError("ERROR: se canceló una compra inexistente");
        }
        System.out.println("PRUEBA 1: OK");

        // PRUEBA 2: Un comprador no puede devolver más entradas de las que tiene ni superar 4 compras
        VentaEntradas v2 = new VentaEntradas(10);
        Comprador cTest = new Comprador("Test", v2);
        cTest.configurarOperacion(Comprador.MODO_COMPRA, 4);
        Thread t1 = new Thread(cTest);
        t1.start();
        t1.join();

        cTest.configurarOperacion(Comprador.MODO_CANCELACION, 3);
        Thread t2 = new Thread(cTest);
        t2.start();
        t2.join();

        cTest.configurarOperacion(Comprador.MODO_COMPRA, 2);
        Thread t3 = new Thread(cTest);
        t3.start();
        t3.join();

        if (cTest.getTotalAdquiridas() > 4 || cTest.getEntradasActuales() != 1) {
            throw new AssertionError("ERROR: se superó el límite de 4 entradas acumuladas");
        }

        cTest.configurarOperacion(Comprador.MODO_CANCELACION, 5);
        Thread t4 = new Thread(cTest);
        t4.start();
        t4.join();

        if (cTest.getEntradasActuales() != 0 || v2.getEntradasCanceladas() != 4) {
            throw new AssertionError("ERROR: devolución inválida permitida");
        }
        System.out.println("PRUEBA 2: OK");

        // PRUEBA 3: Simulación exacta de las 3 fases (10 repeticiones)
        for (int i = 1; i <= 10; i++) {
            VentaEntradas venta = new VentaEntradas(6);
            Comprador c1 = new Comprador("C1", venta);
            Comprador c2 = new Comprador("C2", venta);
            Comprador c3 = new Comprador("C3", venta);

            // Fase 1
            c1.configurarOperacion(Comprador.MODO_COMPRA, 3);
            c2.configurarOperacion(Comprador.MODO_COMPRA, 2);
            c3.configurarOperacion(Comprador.MODO_COMPRA, 1);
            correr(c1, c2, c3);

            // Fase 2
            c1.configurarOperacion(Comprador.MODO_CANCELACION, 2);
            c2.configurarOperacion(Comprador.MODO_CANCELACION, 1);
            c3.configurarOperacion(Comprador.MODO_CANCELACION, 0);
            correr(c1, c2, c3);

            // Fase 3
            c1.configurarOperacion(Comprador.MODO_COMPRA, 1);
            c2.configurarOperacion(Comprador.MODO_COMPRA, 1);
            c3.configurarOperacion(Comprador.MODO_COMPRA, 1);
            correr(c1, c2, c3);

            if (venta.getEntradasCompradas() != 9
                    || venta.getEntradasCanceladas() != 3
                    || venta.getEntradasVendidasNetas() != 6
                    || venta.getEntradasDisponibles() != 0
                    || c1.getTotalAdquiridas() > 4
                    || c2.getTotalAdquiridas() > 4
                    || c3.getTotalAdquiridas() > 4) {
                throw new AssertionError("ERROR en simulación de 3 fases, intento " + i);
            }
        }
        System.out.println("PRUEBA 3: OK");
        System.out.println("\nTODAS LAS PRUEBAS FUERON SUPERADAS");
    }

    private static void correr(Comprador c1, Comprador c2, Comprador c3) throws InterruptedException {
        Thread h1 = new Thread(c1);
        Thread h2 = new Thread(c2);
        Thread h3 = new Thread(c3);
        h1.start(); h2.start(); h3.start();
        h1.join(); h2.join(); h3.join();
    }
}