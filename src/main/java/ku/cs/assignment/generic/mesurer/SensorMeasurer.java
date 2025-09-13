package ku.cs.assignment.generic.mesurer;

import ku.cs.assignment.generic.Sensor;
import ku.cs.assignment.generic.Measurer;

public class SensorMeasurer implements Measurer<Sensor> {
    @Override
    public double mesure(Sensor sensor) {
        return sensor.getTemperature();
    }
}
