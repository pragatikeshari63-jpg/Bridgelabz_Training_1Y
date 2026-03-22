public class SensitiveDataSystem {

    public static void main(String[] args) {

        Account acc = new Account("Pragati", "12345");

        processData(acc);
    }

    static void processData(Object obj) {

        if (obj instanceof SensitiveData) {
            System.out.println("Encrypting sensitive data...");
        } else {
            System.out.println("Normal data processing...");
        }
    }
}

interface SensitiveData {
}

class Account implements SensitiveData {

    String name;
    String password;

    Account(String name, String password) {
        this.name = name;
        this.password = password;
    }
}