import java.io.*;

public class BackupSystem {

    public static void main(String[] args) throws Exception {

        UserData data = new UserData("Pragati", 21);

        if (data instanceof BackupEligible) {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("backup.dat"));
            oos.writeObject(data);
            oos.close();
            System.out.println("Backup completed");
        } else {
            System.out.println("Not eligible for backup");
        }
    }
}

interface BackupEligible {
}

class UserData implements Serializable, BackupEligible {

    String name;
    int age;

    UserData(String name, int age) {
        this.name = name;
        this.age = age;
    }
}