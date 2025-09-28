import java.util.Date;

public class EstrategiaAnalisisHumedad implements EstrategiaAnalisis {

    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"humedad".equals(sensor.getTipo())) return null;

        double valor = sensor.getValor();
        if (valor <= 60) {
            return new Alerta(sensor.getId(),
                    "HUMEDAD BUENA: " + valor + "% en " + sensor.getUbicacion(),
                    NivelAlerta.INFORMATIVO, new Date());
        } else if (valor > 60) {
            return new Alerta(sensor.getId(),
                    "HUMEDAD ALTA: " + valor + "% en " + sensor.getUbicacion(),
                    NivelAlerta.ADVERTENCIA, new Date());
        }
        return null;
    }
}
