package lesson_6_task_1;

import java.util.*;

public class Main {
    static class Student {
        private String name;
        private String group;
        private int course;
        private Map<String, Integer> grades;

        public Student(String name, String group, int course, Map<String, Integer> grades) {
            this.name = name;
            this.group = group;
            this.course = course;
            this.grades = grades;
        }

        public String getName() {
            return name;
        }

        public int getCourse() {
            return course;
        }

        public void setCourse(int course) {
            this.course = course;
        }

        public double getAverageGrade() {
            if (grades == null || grades.isEmpty()) {
                return 0.0;
            }
            int sum = 0;
            for (int grade : grades.values()) {
                sum += grade;
            }
            return (double) sum / grades.size();
        }

        @Override
        public String toString() {
            return name + " (группа " + group + ", курс " + course + ", сред. балл: " +
                    String.format("%.2f", getAverageGrade()) + ")";
        }
    }

    public static void removeLowPerformers(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getAverageGrade() < 3.0) {
                iterator.remove();
            }
        }
    }

    public static void promoteStudent(Student student) {
        if (student.getAverageGrade() >= 3.0) {
            student.setCourse(student.getCourse() + 1);
        }
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            promoteStudent(student);
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }

    private static Map<String, Integer> createGrades(int inform, int physics) {
        Map<String, Integer> grades = new HashMap<>();
        grades.put("Информатика", inform);
        grades.put("Физика", physics);
        return grades;
    }

    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        students.add(new Student("Ангелина", "101", 1, createGrades(4, 5)));
        students.add(new Student("Станислав", "105", 1, createGrades(2, 3)));
        students.add(new Student("Виктория", "202", 2, createGrades(3, 4)));
        students.add(new Student("Антон", "203", 2, createGrades(3, 3)));

        removeLowPerformers(students);
        promoteStudents(students);

        System.out.println("Студенты 2 курса:");
        printStudents(students, 2);

        System.out.println("Студенты 3 курса:");
        printStudents(students, 3);
    }
}
