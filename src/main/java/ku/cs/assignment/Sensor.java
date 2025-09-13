package ku.cs.assignment;

public class Sensor implements Measurable, Comparable {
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
    public double getMeasure() {
        return temperature;
    }

    @Override
    public int compareTo(Object other) {
        Sensor o = (Sensor) other;
        if (this.temperature < o.temperature) return -1;
        if (this.temperature > o.temperature) return 1;

        return 0;
    }

    @Override
    public String toString() {
        return sensorID + " : " + temperature;
    }
}
