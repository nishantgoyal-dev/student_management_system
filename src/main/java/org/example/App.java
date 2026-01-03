package org.example;

import jakarta.persistence.*;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("studentPU");
        EntityManager em = emf.createEntityManager();
        Scanner sc = new Scanner(System.in);
        outer:
        while (true) {
            System.out.println("========= STUDENT MANAGEMENT SYSTEM =========");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("============================================");
            System.out.println("Enter your choice:");
            String choice = sc.nextLine();
            switch (choice) {
                case "1": {//add new student
                    Student s = new Student();
                    System.out.println("Enter name :");
                    String name = sc.nextLine();
                    s.setName(name);
                    System.out.println("Enter email :");
                    String email = sc.nextLine();
                    s.setEmail(email);
                    System.out.println("Enter course :");
                    String course = sc.nextLine();
                    s.setCourse(course);
                    System.out.println("Enter age :");
                    int age = sc.nextInt();
                    sc.nextLine();
                    s.setAge(age);
                    em.getTransaction().begin();
                    em.persist(s);
                    em.getTransaction().commit();
                    System.out.println("Student saved successfully");
                    break;
                }
                case "2": {//view all students
                    TypedQuery<Student> query = em.createQuery("from Student", Student.class);
                    List<Student> students = query.getResultList();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.printf("%-5s %-20s %-25s %-10s %-5s%n", "ID", "NAME", "EMAIL", "COURSE", "AGE");

                        for (Student s : students) {
                            System.out.printf("%-5d %-20s %-25s %-10s %-5d%n", s.getId(), s.getName(), s.getEmail(), s.getCourse(), s.getAge());
                        }
                    }
                    break;

                }
                case "3": {//Search Student by ID
                    System.out.println("Enter student id : ");
                    String id = sc.nextLine();
                    Student s = em.find(Student.class, Integer.parseInt(id));
                    System.out.println(s.toString());
                    break;
                }
                case "4": {//Update Student Details
                    System.out.println("Enter student id : ");
                    String id = sc.nextLine();
                    Student s = em.find(Student.class, Integer.parseInt(id));
                    System.out.println("Enter column to update (\n1. Name\n2. Email\n3. Course\n4. Age): ");
                    String column = sc.nextLine();
                    em.getTransaction().begin();
                    if (column.equals("1")) {
                        System.out.println("Enter new name : ");
                        String name = sc.nextLine();
                        s.setName(name);
                    } else if (column.equals("2")) {
                        System.out.println("Enter new Email");
                        String email = sc.nextLine();
                        s.setEmail(email);
                    } else if (column.equals("3")) {
                        System.out.println("Enter new Course");
                        String course = sc.nextLine();
                        s.setCourse(course);
                    } else if (column.equals("4")) {
                        System.out.println("Enter new age");
                        int age = sc.nextInt();
                        sc.nextLine();
                        s.setAge(age);
                    } else {
                        System.out.println("Enter valid choice !!!");
                    }
                    em.merge(s);
                    em.getTransaction().commit();
                    System.out.println("Details updated successfully !");
                    break;
                }
                case "5": {//Delete Student
                    System.out.println("Enter student id : ");
                    String id = sc.nextLine();
                    Student s = em.find(Student.class,Integer.parseInt(id));
                    em.getTransaction().begin();
                    if (s != null) {
                        em.remove(s);
                    }
                    em.getTransaction().commit();
                    break ;
                }
                case "6": {//Exit
                    break outer;

                }
                default: {
                    System.out.println("Enter valid choice");
                }
            }
        }
        em.close();
        emf.close();
    }
}
