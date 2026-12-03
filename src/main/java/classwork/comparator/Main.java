package classwork.comparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
//        List<Integer> numbers = new ArrayList<>(List.of(4, 5, 1, 10, 8));
//        System.out.println("Before : " + numbers);
//        numbers.sort(null);
////        Collections.sort(numbers);
//        System.out.println("After : " + numbers);
//
//        Comparator<String> comparator = Comparator.reverseOrder();
//
//        List<String> names = new ArrayList<>(Arrays.asList("Bob", "Anna", "Sanzhar"));
//        System.out.println("Before : " + names);
//
//        names.sort(comparator);
//        Collections.sort(names);
//
//        System.out.println("After : " + names); // natural ordering

        Student a = new Student(1, "Anna", 10);
        Student b = new Student(3, "Bob", 10);
        Student c = new Student(2, "Maks", 30);

        List<Student> students = new ArrayList<>(List.of(c, a, b));

        System.out.println("Before : " + students);
//        students.sort(null);
        Collections.sort(
                students,
                Comparator.comparing(Student::getAge)
        );
        System.out.println("After : " + students);
//
////        Comparator<Student> compareByAge = Comparator.comparingInt(Student::getAge);
//        Comparator<Student> compareByName = Comparator
//                .comparing(Student::getName)
//                .thenComparing(Student::getAge)
//                .reversed();
//        String sortType = "age";
//        if (sortType.equals("age")) {
//            // sort by age
//        }
//        students.sort(compareByName);
//        System.out.println("After : " + students);

        Set<Student> studentsSet = new TreeSet<>(
                Comparator.comparing(Student::getAge)
                        .thenComparing(Student::getId)
        );
        studentsSet.add(a);
        studentsSet.add(b);
        studentsSet.add(c);
        System.out.println(studentsSet);

        Map<Student, String> map = new TreeMap<>(Comparator.comparing(Student::getId));

    }

    static class Student  {

        private int id;
        private String name;
        private int age;

        Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        int getId() {
            return id;
        }

        String getName() {
            return name;
        }

        int getAge() {
            return age;
        }

        @Override
        public String toString() {
            return "Student(%d)={%s - %d}".formatted(id, name, age);
        }

    }

    static class StudentAgeComparator implements Comparator<Student> {

        @Override
        public int compare(Student o1, Student o2) {
            return Integer.compare(o1.getAge(), o2.getAge());
        }
    }
}
