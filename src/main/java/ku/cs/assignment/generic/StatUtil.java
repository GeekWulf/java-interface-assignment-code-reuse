package ku.cs.assignment.generic;

import ku.cs.assignment.generic.mesurer.CreditCardMeasurer;
import ku.cs.assignment.generic.mesurer.SensorMeasurer;

import java.security.MessageDigest;
import java.util.Comparator;

public class StatUtil {
    public static void main(String[] args) {
        // ข้อ 1
        // ======================================
        Sensor[] sensors = {
            new Sensor(1, -20),
            new Sensor(2, 32),
            new Sensor(3, -15)
        };

        CreditCard[] creditCards = {
            new CreditCard("Emma", 300),
            new CreditCard("Chris", 100),
            new CreditCard("Joey", -50)
        };

        System.out.println(countNegative(sensors, new SensorMeasurer()));           // 2
        System.out.println(countNegative(creditCards, new CreditCardMeasurer()));   // 1

        // ข้อ 2
        // ======================================

        System.out.println("Before Sorting");

        for (Sensor sensor : sensors) System.out.print(sensor.toString() + ", ");
        System.out.println();

        for (CreditCard creditCard : creditCards) System.out.print(creditCard.toString() + ", ");
        System.out.println();

        sort(sensors, new SensorMeasurer());
        sort(creditCards, new CreditCardMeasurer());

        System.out.println();
        System.out.println("After Sorting");

        for (Sensor sensor : sensors) System.out.print(sensor.toString() + ", ");
        System.out.println();

        for (CreditCard creditCard : creditCards) System.out.print(creditCard.toString() + ", ");
        System.out.println();
    }

    public static <T> int countNegative(T[] collections, Measurer<T> mesurer) {
        int count = 0;
        for (T element : collections) {
            if (mesurer.mesure(element) < 0) {
                count++;
            }
        }
        return count;
    }

    public static <T> void sort(T[] collections, Measurer<T> mesurer) {
        for (int i = 0; i < collections.length - 1; i++) {
            int minPos = i;
            for (int j = i + 1; j < collections.length; j++) {
                if (mesurer.mesure(collections[minPos]) > mesurer.mesure(collections[j])) {
                    minPos = j;
                }
            }

            T temp = collections[minPos];
            collections[minPos] = collections[i];
            collections[i] = temp;
        }
    }
}
