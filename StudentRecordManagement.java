import java.util.*;

class Student<T> {
    T id;
    String name;
    int age;

    Student(T id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("----------------");
    }
}

public class StudentRecordManagement {
    public static void main(String[] args) {

        ArrayList<Student<Integer>> students = new ArrayList<>();

        students.add(new Student<>(101, "Saif", 19));
        students.add(new Student<>(102, "Rahul", 20));
        students.add(new Student<>(103, "Aisha", 19));

        Iterator<Student<Integer>> itr = students.iterator();

        while (itr.hasNext()) {
            Student<Integer> s = itr.next();
            s.display();
        }
    }
}