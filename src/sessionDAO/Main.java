package sessionDAO;

import sessionDAO.db.Generator;
import sessionDAO.models.Group;
import sessionDAO.models.Student;
import sessionDAO.service.GenericServiceCrud;
import sessionDAO.service.Impl.GroupServiceImpl;
import sessionDAO.service.Impl.StudentServiceImpl;
import sessionDAO.service.StudentService;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GenericServiceCrud<Group, String, Long> genericServiceCrud1 = new GroupServiceImpl();
        GenericServiceCrud<Student, String, Long> genericServiceCrud2 = new StudentServiceImpl();
        StudentService studentService = new StudentServiceImpl();

        while (true) {
            System.out.println("""
                    1.add group
                    2.get all group
                    3.get by id group
                    4.update group
                    5.delete group
                    6.sort by name group

                    7.add student
                    8.get all student
                    9.get by id student
                    10.update student
                    11.delete student
                    12.sort by name student
                    13.add student by groupID
                    0.exit
                    
                    """);

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    Group group = new Group();
                    group.setId(Generator.genGroupId());
                    System.out.println("Write group name: ");
                    group.setGroupName(sc.nextLine());
                    sc.nextLine();
                    System.out.println("Write instructor name: ");
                    group.setInstructorName(sc.nextLine());
                    System.out.println("Write date (yyyy-MM-dd): ");
                    String dateStr = sc.nextLine();
                    group.setDate(LocalDate.parse(dateStr));
                    genericServiceCrud1.add(group);
                }
                case 2 -> System.out.println(genericServiceCrud1.getAll());
                case 3 -> {
                    System.out.println("Write group Id: ");
                    System.out.println(genericServiceCrud1.getById(sc.nextLong()));
                    sc.nextLine();
                }
                case 4 -> {
                    Group group1 = new Group();
                    System.out.println("Write group name: ");
                    group1.setGroupName(sc.nextLine());
                    System.out.println("Write instructor name: ");
                    group1.setInstructorName(sc.nextLine());
                    System.out.println("Write groupId: ");
                    System.out.println(genericServiceCrud1.updateById(sc.nextLong(), group1));
                    sc.nextLine();
                }
                case 5 -> {
                    System.out.println("Write group id: ");
                    System.out.println(genericServiceCrud1.deleteById(sc.nextLong()));
                    sc.nextLine();
                }
                case 6 -> {
                    System.out.println("Sort by name group: ");
                    System.out.println(genericServiceCrud1.sortByName(sc.nextLine()));
                }
                case 7 -> {
                    Student student = new Student();
                    student.setId(Generator.genStudentId());
                    System.out.println("Write name: ");
                    student.setName(sc.nextLine());
                    System.out.println("Write full name: ");
                    student.setFullName(sc.nextLine());
                    System.out.println("Write phone number: ");
                    student.setPhoneNumber(sc.nextLine());
                    System.out.println("Write email: ");
                    student.setEmail(sc.nextLine());
                    genericServiceCrud2.add(student);
                }
                case 8 -> System.out.println(genericServiceCrud2.getAll());
                case 9 -> {
                    System.out.println("Write studentId: ");
                    System.out.println(genericServiceCrud2.getById(sc.nextLong()));
                    sc.nextLine();
                }
                case 10 -> {
                    Student student1 = new Student();
                    System.out.println("Write name: ");
                    student1.setName(sc.nextLine());
                    System.out.println("Write email: ");
                    student1.setEmail(sc.nextLine());
                    System.out.println("Write studentId: ");
                    System.out.println(genericServiceCrud2.updateById(sc.nextLong(), student1));
                    sc.nextLine();
                }
                case 11 -> {
                    System.out.println("Write studentId: ");
                    System.out.println(genericServiceCrud2.deleteById(sc.nextLong()));
                    sc.nextLine();
                }
                case 12 -> {
                    System.out.println("Sort by name student: ");
                    System.out.println(genericServiceCrud2.sortByName(sc.nextLine()));
                }
                case 13 -> {
                    Student student2 = new Student();
                    student2.setId(Generator.genStudentId());
                    System.out.println("Write name: ");
                    student2.setName(sc.nextLine());
                    System.out.println("Write full name: ");
                    student2.setFullName(sc.nextLine());
                    System.out.println("Write phone number: ");
                    student2.setPhoneNumber(sc.nextLine());
                    System.out.println("Write email: ");
                    student2.setEmail(sc.nextLine());
                    System.out.println("Write groupId: ");
                    studentService.addStudentGroupId(sc.nextLong(), student2);
                    sc.nextLine();
                    System.out.println("Student added to group!");
                }
                case 0 -> {
                    System.out.println("DAVAY!");
                    return;
                }
                default -> System.out.println("Wrong choice, try again!");
            }
        }
        }
    }

