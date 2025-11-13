import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Exercise4 {
    public static void savePersonsToFile(Person[] persons, String fileName) {
        try {
            ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(fileName));
            outputStream.writeObject(persons);
            outputStream.close();
            System.out.println("Persons saved to " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void readAndPrintPersonsFromFile(String fileName) {
        try {
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(fileName));
            Person[] persons = (Person[]) inputStream.readObject();
            inputStream.close();

            for (Person person : persons) {
                System.out.println(person);
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Person[] persons = {
            new Person("Alice", 25),
            new Person("Bob", 30),
            new Person("Charlie", 22)
        };

        String fileName = "persons.dat";

        savePersonsToFile(persons, fileName);
        readAndPrintPersonsFromFile(fileName);
    }

}

class Person implements Serializable {
    int id;
    String fname;

    public Person( String fname, int id) {
        this.id = id;
        this.fname = fname;
    }

    public int getId() {
        return id;
    }

    public String getFname() {
        return fname;
    }

    

    public String toString() {
        return id + "," + fname;
    }
}
