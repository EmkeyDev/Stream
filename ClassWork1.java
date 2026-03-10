import java.util.*;
import java.util.stream.Collectors;

public class ClassWork1 {

    // Define Student class outside main but inside ClassWork1 (or as a separate file)
    static class Student {
        private String name;
        private String group;
        private double gpa;

        public Student(String name, String group, double gpa) {
            this.name = name;
            this.group = group;
            this.gpa = gpa;
        }

        public String getGroup() { return group; }
        public double getGpa() { return gpa; }

        @Override
        public String toString() {
            return name + " (" + gpa + ")";
        }
    }

    public static void main(String[] args) {
        // 1. Filter even numbers
        List<Integer> number = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> even = number.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("1. Even numbers: " + even);

        // 2. Convert to uppercase
        List<String> strings = Arrays.asList("first", "second", "third");
        List<String> strUp = strings.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println("2. Uppercase: " + strUp);

        // 3. Count strings starting with specific letter
        List<String> str = Arrays.asList("Apple", "Water", "Stone", "Array", "Watermelon");
        long countStr = str.stream()
                .filter(s -> s.startsWith("A"))
                .count();
        System.out.println("3. Starts with 'A': " + countStr);

        // 4. Sort in descending order
        List<Integer> numbers = Arrays.asList(56, 353, 7, 8, 236);
        List<Integer> sortedList = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("4. Sorted Descending: " + sortedList);

        // 5. Find Max and Min
        List<Integer> num = Arrays.asList(56, 99, -9, 34, 700);
        int max = num.stream().max(Comparator.naturalOrder()).orElse(0);
        int min = num.stream().min(Comparator.naturalOrder()).orElse(0);
        System.out.println("5. Max: " + max + " | Min: " + min);

        // 6. Remove duplicates
        List<String> duplicates = Arrays.asList("one", "second", "one", "three");
        List<String> distinctList = duplicates.stream().distinct().toList();
        System.out.println("6. Distinct: " + distinctList);

        // 7. Concatenate into comma-separated string
        List<String> words = Arrays.asList("Hello", "my", "friend");
        String joined = words.stream().collect(Collectors.joining(", "));
        System.out.println("7. Joined: " + joined);

        // Data for tasks 8-11
        List<Student> students = Arrays.asList(
                new Student("Alice", "Alpha", 3.9),
                new Student("Bob", "Beta", 3.2),
                new Student("Charlie", "Alpha", 3.7),
                new Student("David", "Beta", 3.8),
                new Student("Eve", "Alpha", 3.1)
        );

        // 8. Group students by group field
        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(Student::getGroup));
        System.out.println("8. Grouped: " + grouped);

        // 9. Average GPA
        double avgGpa = students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
        System.out.println("9. Average GPA: " + avgGpa);

        // 10. First 3 students with GPA > 3.5
        List<Student> top3 = students.stream()
                .filter(s -> s.getGpa() > 3.5)
                .limit(3)
                .toList();
        System.out.println("10. First 3 (GPA > 3.5): " + top3);

        // 11. Count students with GPA > 3.5
        long countGpa = students.stream()
                .filter(s -> s.getGpa() > 3.5)
                .count();
        System.out.println("11. Count (GPA > 3.5): " + countGpa);
    }
}
