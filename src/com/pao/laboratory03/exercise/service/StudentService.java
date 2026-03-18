package com.pao.laboratory03.exercise.service;

import com.pao.laboratory03.exercise.exception.StudentNotFoundException;
import com.pao.laboratory03.exercise.model.Student;
import com.pao.laboratory03.exercise.model.Subject;

import java.util.*;

public class StudentService {
    /* *    - Câmp: List<Student> students (ArrayList)
     *    - Singleton pattern (constructor privat, getInstance())
     *    - Metode:
     *      a) void addStudent(String name, int age)
     *         → creează Student și adaugă în listă
     *         → dacă există deja un student cu același nume, aruncă RuntimeException
     *      b) Student findByName(String name)
     *         → caută în listă, aruncă StudentNotFoundException dacă nu găsește
     *      c) void addGrade(String studentName, Subject subject, double grade)
     *         → găsește studentul (findByName) și adaugă nota
     *      d) void printAllStudents()
     *         → afișează toți studenții cu notele lor
     *      e) void printTopStudents()
     *         → sortează studenții descrescător după medie și afișează
     *      f) Map<Subject, Double> getAveragePerSubject()
     *         → calculează media pe fiecare materie (din toți studenții care au notă)*/

    private static StudentService instance;
    private List<Student> students;

    private StudentService() {
        this.students = new ArrayList<>();
    }

    public static StudentService getInstance() {
        if (instance == null) {
            instance = new StudentService();
        }

        return instance;
    }

    public void addStudent(String name, int age) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                throw new RuntimeException("Deja exista student cu numele " + name);
            }
        }

        students.add(new Student(name, age));
    }

    public Student findByName(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }

        throw new StudentNotFoundException("Studentul " + name + " nu a fost gasit");
    }

    public void addGrade(String studentName, Subject subject, double grade) {
        Student s = findByName(studentName);
        s.addGrade(subject, grade);
    }

    public void printAllStudents() {
        if (students.isEmpty()) {
            System.out.println("Nu exista studenti!");
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void printTopStudents() {
        if (students.isEmpty()) {
            System.out.println("Nu exista studenti!");
        }

        List<Student> sorted = new ArrayList<>(students);
        sorted.sort((s1, s2) -> {
            double avg1 = s1.getAverage();
            double avg2 = s2.getAverage();

            if (avg1 < avg2) {
                return 1;
            } else if (avg1 > avg2) {
                return -1;
            } else {
                return 0;
            }
        });

        for (Student s : students) {
            System.out.println(s.getName() + " - Medie: " + String.format("%.2f", s.getAverage()));
        }
    }

    public Map<Subject, Double> getAveragePerSubject() {
        Map<Subject, Double> suma = new HashMap<>();
        Map<Subject, Integer> cnt = new HashMap<>();

        for (Student s : students) {
            for (Map.Entry<Subject, Double> entry : s.getGrades().entrySet()) {
                Subject subiect = entry.getKey();
                Double grade = entry.getValue();

                suma.put(subiect, suma.getOrDefault(subiect, 0.0) + grade);
                cnt.put(subiect, cnt.getOrDefault(subiect, 0) + 1);
            }
        }

        Map<Subject, Double> avg = new HashMap<>();
        for (Subject subiect : suma.keySet()) {
            avg.put(subiect, suma.get(subiect) / cnt.get(subiect));
        }

        return avg;
    }
}
