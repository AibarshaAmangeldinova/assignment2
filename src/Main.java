import models.*;
import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        Employee e1 = new Employee("Aidos", "Zhaksylykov", "Manager", 28000.50);
        Employee e2 = new Employee("Nursultan", "Serikbayev", "Engineer", 50000.00);

        Student s1 = new Student("Aruzhan", "Kenzhebekova", 2.4);
        Student s2 = new Student("Daniyar", "Alimuhamed", 3.6);

        ArrayList<Person> people = new ArrayList<>();
        people.add(e1);
        people.add(e2);
        people.add(s1);
        people.add(s2);

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.println(
                    p.toString() + " earns " +
                            String.format("%.2f", p.getPaymentAmount()) +
                            " tenge"
            );
        }
    }
}
