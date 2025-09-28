import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GestorSensores {
    private static GestorSensores instancia;
    private Map<String, Sensor> sensores;

    private GestorSensores() {
        this.sensores = new ConcurrentHashMap<>();
        System.out.println("🔧 Gestor de Sensores inicializado");
    }

    public static GestorSensores obtenerInstancia() {
        if (instancia == null) {
            synchronized (GestorSensores.class) {
                if (instancia == null) {
                    instancia = new GestorSensores();
                }
            }
        }
        return instancia;
    }

    public void registrarSensor(Sensor sensor) {
        sensores.put(sensor.getId(), sensor);
        System.out.println("✅ Sensor registrado: " + sensor.getId() + " en " + sensor.getUbicacion());
    }

    public void actualizarValorSensor(String idSensor, double nuevoValor) {
        Sensor sensor = sensores.get(idSensor);
        if (sensor != null) {
            sensor.setValor(nuevoValor);
            sensor.setUltimaActualizacion(new Date());
            System.out.println("📊 Sensor " + idSensor + " actualizado: " + nuevoValor);

            // Notificar a los observadores
            NotificadorAlertas.obtenerInstancia().verificarYNotificar(sensor);
        } else {
            System.out.println("❌ Sensor no encontrado: " + idSensor);
        }
    }

    public Sensor obtenerSensores(String idSensor) {
        return sensores.get(idSensor);
    }

    public List<Sensor> obtenerSensoresPorTipo(String tipo) {
        List<Sensor> resultados = new ArrayList<>();
        for (Sensor sensor : sensores.values()) {
            if (sensor.getTipo().equalsIgnoreCase(tipo)) {
                resultados.add(sensor);
            }
        }
        return resultados;
    }

    public String obtenerEstadisticas() {
        int total = sensores.size();
        long temp = sensores.values().stream().filter(s -> s.getTipo().equals("temperatura")).count();
        long vib = sensores.values().stream().filter(s -> s.getTipo().equals("vibracion")).count();
        long ener = sensores.values().stream().filter(s -> s.getTipo().equals("energia")).count();
        long aire = sensores.values().stream().filter(s -> s.getTipo().equals("calidadAire")).count();
        long hum = sensores.values().stream().filter(s -> s.getTipo().equals("humedad")).count();

        return String.format("Total: %d | Temp: %d | Vib: %d | Ener: %d | Aire: %d | Hum: %d",
                total, temp, vib, ener, aire, hum);
    }

    public void eliminarSensor(String idSensor) {
        sensores.remove(idSensor);
        System.out.println("🗑️ Sensor eliminado: " + idSensor);
    }

    public List<Sensor> obtenerTodosSensores() {
        return new ArrayList<>(sensores.values());
    }

    public int obtenerCantidadSensores() {
        return sensores.size();
    }
}
