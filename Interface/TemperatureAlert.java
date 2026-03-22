import java.util.function.Predicate;

public class TemperatureAlert {

    public static void main(String[] args) {

        Predicate<Double> isHighTemp = new Predicate<Double>() {
            public boolean test(Double temp) {
                return temp > 30;
            }
        };

        double temperature = 35;

        if (isHighTemp.test(temperature)) {
            System.out.println("High Temperature Alert!");
        } else {
            System.out.println("Temperature Normal");
        }
    }
}