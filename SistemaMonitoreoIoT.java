public class SistemaMonitoreoIoT {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== INICIO SISTEMA MONITOREO IoT ===\n");

        // 1. Obtener instancia del GestorSensores (Singleton)
        GestorSensores gestor = GestorSensores.obtenerInstancia();

        // 2. Registrar sensores de diferentes tipos
        Sensor sensorTemperatura = new Sensor("TEMP-001", "temperatura", 30.0, "Sala de Máquinas A");
        Sensor sensorVibracion = new Sensor("VIB-001", "vibracion", 1.5, "Motor Principal");
        Sensor sensorEnergia = new Sensor("ENER-001", "energia", 750.0, "Subestación");
        Sensor sensorCalidadAire = new Sensor("AIR-001", "calidadAire", 80.0, "Almacén");
        Sensor sensorHumedad = new Sensor("HUM-001", "humedad", 65.0, "Cuarto Servidores");

        gestor.registrarSensor(sensorTemperatura);
        gestor.registrarSensor(sensorVibracion);
        gestor.registrarSensor(sensorEnergia);
        gestor.registrarSensor(sensorCalidadAire);
        gestor.registrarSensor(sensorHumedad);

        // 3. Configurar observadores
        NotificadorAlertas notificador = NotificadorAlertas.obtenerInstancia();
        notificador.registrarObservador(new NotificadorEmail());
        notificador.registrarObservador(new NotificadorDashboard());
        notificador.registrarObservador(new NotificadorSMS());
        notificador.registrarObservador(new RegistradorLogs());

        // 4. Probar diferentes estrategias de análisis
        System.out.println("\n--- PRUEBAS DE ESTRATEGIAS ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisTemperatura());

        System.out.println("\n--- Temperatura Alta ---");
        gestor.actualizarValorSensor("TEMP-001", 65.0);

        System.out.println("\n--- Temperatura Crítica ---");
        gestor.actualizarValorSensor("TEMP-001", 85.0);
        Thread.sleep(1000);

        System.out.println("\n");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());
        System.out.println("\n--- Vibración Elevada ---");
        gestor.actualizarValorSensor("VIB-001", 3.5);
        Thread.sleep(1000);

        System.out.println("\n--- Vibración Peligrosa ---");
        gestor.actualizarValorSensor("VIB-001", 6.5);
        Thread.sleep(1000);

        System.out.println("\n");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());
        gestor.actualizarValorSensor("ENER-001", 1500.0);
        Thread.sleep(1000);

        System.out.println("\n");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisCalidadAire());
        System.out.println("\n--- Calidad del Aire Buena ---");
        gestor.actualizarValorSensor("AIR-001", 45.0);
        Thread.sleep(1000);

        System.out.println("\n--- Calidad del Aire Mala ---");
        gestor.actualizarValorSensor("AIR-001",  120.0);
        Thread.sleep(1000);

        System.out.println("\n");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisHumedad());
        System.out.println("\n--- Humedad Buena ---");
        gestor.actualizarValorSensor("HUM-001", 50.0);
        Thread.sleep(1000);

        System.out.println("\n--- Humedad Alta ---");
        gestor.actualizarValorSensor("HUM-001", 70.0);
        Thread.sleep(1000);

        // 5. Mostrar estadísticas finales
        System.out.println("\n===  ESTADÍSTICAS ===");
        System.out.println(gestor.obtenerEstadisticas());
        System.out.println("Observadores activos: " + notificador.obtenerCantidadObservadores());

        System.out.println("\n=== FIN SISTEMA MONITOREO IoT ===");
    }
}
