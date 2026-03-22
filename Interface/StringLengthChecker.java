import java.util.function.Function;

public class StringLengthChecker {

    public static void main(String[] args) {

        Function<String, Integer> getLength = new Function<String, Integer>() {
            public Integer apply(String str) {
                return str.length();
            }
        };

        String message = "Hello World";

        int length = getLength.apply(message);

        System.out.println("Length: " + length);
    }
}