import java.util.Date;

public class EstrategiaAnalisisCalidadAire implements EstrategiaAnalisis {

    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"calidadAire".equals(sensor.getTipo())) return null;

        double valor = sensor.getValor();
        if (valor <= 50) {
            return new Alerta(sensor.getId(),
                    "CALIDAD BUENA: " + valor + " en " + sensor.getUbicacion(),
                    NivelAlerta.INFORMATIVO, new Date());
        } else if (valor <= 100) {
            return new Alerta(sensor.getId(),
                    "CALIDAD MEDIA: " + valor + " en " + sensor.getUbicacion(),
                    NivelAlerta.ADVERTENCIA, new Date());
        } else if (valor <= 150) {
            return new Alerta(sensor.getId(),
                    "CALIDAD MALA: " + valor + " en " + sensor.getUbicacion(),
                    NivelAlerta.CRITICO, new Date());
        }
        return null;
    }
}
