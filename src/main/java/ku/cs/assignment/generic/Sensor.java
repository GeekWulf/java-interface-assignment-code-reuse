package ku.cs.assignment.generic;

public class Sensor {
    private int sensorID;
    private double temperature;

    public Sensor(int sensorID, double temperature) {
        this.sensorID = sensorID;
        this.temperature = temperature;
    }

    public double getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        return sensorID + " : " + temperature;
    }
}
