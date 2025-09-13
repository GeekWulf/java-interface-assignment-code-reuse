package ku.cs.assignment;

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

        System.out.println(countNegative(sensors));       // 2
        System.out.println(countNegative(creditCards));   // 1

        // ข้อ 2
        // ======================================
        String[] strings = {
            new String("GHI"),
            new String("ABC"),
            new String("DEF")
        };

        System.out.println("Before Sorting");

        for (Sensor sensor : sensors) System.out.print(sensor.toString() + ", ");
        System.out.println();

        for (CreditCard creditCard : creditCards) System.out.print(creditCard.toString() + ", ");
        System.out.println();

        for (String string : strings) System.out.print(string + ", ");
        System.out.println();

        sort(sensors);
        sort(creditCards);
        sort(strings);

        System.out.println();
        System.out.println("After Sorting");

        for (Sensor sensor : sensors) System.out.print(sensor.toString() + ", ");
        System.out.println();

        for (CreditCard creditCard : creditCards) System.out.print(creditCard.toString() + ", ");
        System.out.println();

        for (String string : strings) System.out.print(string + ", ");
        System.out.println();
    }

    public static int countNegative(Measurable[] obj) {
        int count = 0;
        for (Measurable measurable : obj) {
            if (measurable.getMeasure() < 0) {
                count++;
            }
        }
        return count;
    }

    public static void sort(Comparable[] obj) {
        for (int i = 0; i < obj.length - 1; i++) {
            int minPos = i;
            for (int j = i + 1; j < obj.length; j++) {
                if (obj[j].compareTo(obj[minPos]) < 0) {
                    minPos = j;
                }
            }

            Comparable temp = obj[minPos];
            obj[minPos] = obj[i];
            obj[i] = temp;
        }
    }
}
