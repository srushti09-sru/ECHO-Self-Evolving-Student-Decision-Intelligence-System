package com.echo.main;

import java.util.Scanner;

import com.echo.bean.Student;
import com.echo.bean.AcademicRecord;
import com.echo.bean.Feedback;

import com.echo.dao.*;

public class ECHOApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAOImpl();
        AcademicRecordDAO recordDAO = new AcademicRecordDAOImpl();
        RecommendationDAO recommendationDAO = new RecommendationDAOImpl();
        FeedbackDAO feedbackDAO = new FeedbackDAOImpl();

        while (true) {

            System.out.println("\n===== ECHO – Self Evolving Student Decision Intelligence System =====");
            System.out.println("1. Student Section");
            System.out.println("2. Academic Record Section");
            System.out.println("3. Recommendation Section");
            System.out.println("4. Feedback Section");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int mainChoice = sc.nextInt();

            switch (mainChoice) {

                // ================= STUDENT SECTION =================
                case 1:
                    while (true) {
                        System.out.println("\n--- STUDENT SECTION ---");
                        System.out.println("1. Add Student");
                        System.out.println("2. View All Students");
                        System.out.println("3. View Student By ID");
                        System.out.println("4. Update Student");
                        System.out.println("5. Delete Student");
                        System.out.println("6. Back");

                        System.out.print("Enter Choice: ");
                        int choice = sc.nextInt();
                        sc.nextLine();

                        switch (choice) {

                            case 1:
                                System.out.print("Enter ID: ");
                                int id = sc.nextInt(); sc.nextLine();
                                System.out.print("Enter Name: ");
                                String name = sc.nextLine();
                                System.out.print("Enter Email: ");
                                String email = sc.nextLine();
                                System.out.print("Enter CGPA: ");
                                double cgpa = sc.nextDouble();

                                studentDAO.addStudent(new Student(id, name, email, cgpa));
                                break;

                            case 2:
                                studentDAO.viewStudents();
                                break;

                            case 3:
                                System.out.print("Enter Student ID: ");
                                int sid = sc.nextInt();
                                Student s = studentDAO.getStudentById(sid);

                                if (s != null) {
                                    System.out.println("ID: " + s.getStudentId());
                                    System.out.println("Name: " + s.getName());
                                    System.out.println("Email: " + s.getEmail());
                                    System.out.println("CGPA: " + s.getCgpa());
                                } else {
                                    System.out.println("Student Not Found!");
                                }
                                break;

                            case 4:
                                System.out.print("Enter Student ID: ");
                                int upId = sc.nextInt(); sc.nextLine();
                                System.out.print("Enter New Name: ");
                                String newName = sc.nextLine();
                                System.out.print("Enter New Email: ");
                                String newEmail = sc.nextLine();
                                System.out.print("Enter New CGPA: ");
                                double newCgpa = sc.nextDouble();

                                studentDAO.updateStudent(new Student(upId, newName, newEmail, newCgpa));
                                break;

                            case 5:
                                System.out.print("Enter Student ID to Delete: ");
                                int delId = sc.nextInt();
                                studentDAO.deleteStudent(delId);
                                break;

                            case 6:
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                        if (choice == 6)
                            break;
                    }
                    break;

                // ================= ACADEMIC RECORD SECTION =================
                case 2:
                    while (true) {
                        System.out.println("\n--- ACADEMIC RECORD SECTION ---");
                        System.out.println("1. Add Record");
                        System.out.println("2. View All Records");
                        System.out.println("3. View Record By ID");
                        System.out.println("4. Update Record");
                        System.out.println("5. Delete Record");
                        System.out.println("6. Back");

                        System.out.print("Enter Choice: ");
                        int choice = sc.nextInt();
                        sc.nextLine();

                        switch (choice) {

                            case 1:
                                System.out.print("Enter Student ID: ");
                                int stid = sc.nextInt(); sc.nextLine();
                                System.out.print("Enter Subject: ");
                                String subject = sc.nextLine();
                                System.out.print("Enter Marks: ");
                                int marks = sc.nextInt();

                                recordDAO.addRecord(new AcademicRecord(0, stid, subject, marks));
                                break;

                            case 2:
                                recordDAO.viewRecords();
                                break;

                            case 3:
                                System.out.print("Enter Record ID: ");
                                int rid = sc.nextInt();
                                AcademicRecord record = recordDAO.getRecordById(rid);

                                if (record != null) {
                                    System.out.println("Record ID: " + record.getRecordId());
                                    System.out.println("Student ID: " + record.getStudentId());
                                    System.out.println("Subject: " + record.getSubject());
                                    System.out.println("Marks: " + record.getMarks());
                                } else {
                                    System.out.println("Record Not Found!");
                                }
                                break;

                            case 4:
                                System.out.print("Enter Record ID: ");
                                int urid = sc.nextInt();
                                System.out.print("Enter Student ID: ");
                                int usid = sc.nextInt(); sc.nextLine();
                                System.out.print("Enter Subject: ");
                                String usub = sc.nextLine();
                                System.out.print("Enter Marks: ");
                                int umarks = sc.nextInt();

                                recordDAO.updateRecord(new AcademicRecord(urid, usid, usub, umarks));
                                break;

                            case 5:
                                System.out.print("Enter Record ID to Delete: ");
                                int drid = sc.nextInt();
                                recordDAO.deleteRecord(drid);
                                break;

                            case 6:
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                        if (choice == 6)
                            break;
                    }
                    break;

                // ================= RECOMMENDATION SECTION =================
                case 3:
                    while (true) {
                        System.out.println("\n--- RECOMMENDATION SECTION ---");
                        System.out.println("1. Generate Recommendation");
                        System.out.println("2. View Recommendations");
                        System.out.println("3. Delete Recommendation");
                        System.out.println("4. Back");

                        int choice = sc.nextInt();

                        switch (choice) {

                            case 1:
                                System.out.print("Enter Student ID: ");
                                int recSid = sc.nextInt();
                                recommendationDAO.generateRecommendation(recSid);
                                break;

                            case 2:
                                recommendationDAO.viewRecommendations();
                                break;

                            case 3:
                                System.out.print("Enter Recommendation ID to Delete: ");
                                int recId = sc.nextInt();
                                recommendationDAO.deleteRecommendation(recId);
                                break;

                            case 4:
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                        if (choice == 4)
                            break;
                    }
                    break;

                // ================= FEEDBACK SECTION =================
                case 4:
                    while (true) {
                        System.out.println("\n--- FEEDBACK SECTION ---");
                        System.out.println("1. Add Feedback");
                        System.out.println("2. View Feedback");
                        System.out.println("3. Delete Feedback");
                        System.out.println("4. Back");

                        int choice = sc.nextInt();
                        sc.nextLine();

                        switch (choice) {

                            case 1:
                                System.out.print("Enter Recommendation ID: ");
                                int rid = sc.nextInt(); sc.nextLine();
                                System.out.print("Enter Rating (1-5): ");
                                int rating = sc.nextInt(); sc.nextLine();
                                System.out.print("Enter Comments: ");
                                String comments = sc.nextLine();

                                feedbackDAO.addFeedback(new Feedback(0, rid, rating, comments));
                                break;

                            case 2:
                                feedbackDAO.viewFeedbacks();
                                break;

                            case 3:
                                System.out.print("Enter Feedback ID to Delete: ");
                                int fid = sc.nextInt();
                                feedbackDAO.deleteFeedback(fid);
                                break;

                            case 4:
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                        if (choice == 4)
                            break;
                    }
                    break;

                case 5:
                    System.out.println("Thank You for Using ECHO System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
