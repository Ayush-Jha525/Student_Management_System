import java.util.*;

public class StudentManagementSystem {
    static class Student {
        int id;
        String name;
        int age;
        String gender;
        String course;
        double marks;
        String email;

        public Student() {
        };

        public Student(int id, String name, int age, String gender, String course, double marks, String email) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.course = course;
            this.marks = marks;
            this.email = email;
        }

    }

    static class ManagementSystem {
        ArrayList<Student> studentRecord = new ArrayList<>();

        // 1. Add Student
        public void add(Student data) {
            // ***check for duplicate ids */
            for (Student info : studentRecord) {
                if (info.id == data.id) {
                    System.out.println("-> Same id present Please change the id!!");
                    System.out.println("-> Failed to add Student !!");
                    return;
                }
            }

            studentRecord.add(data);
            System.out.println("-> Student added Sucessfully !!");
        }

        // 2. View all students
        public void viewAllStudents() {
            if (studentRecord.size() == 0) {
                System.out.println("-> No Record Found !!");
                return;
            }

            for (Student info : studentRecord) {
                displayStudent(info);
                System.out.println();
            }
            System.out.println("Total Number of Students = " + countStudent());
        }

        // Helper display student
        public void displayStudent(Student data) {
            System.out.println("id = " + data.id);
            System.out.println("Name = " + data.name);
            System.out.println("Age = " + data.age);
            System.out.println("Gender = " + data.gender);
            System.out.println("Course = " + data.course);
            System.out.println("Marks = " + data.marks);
            System.out.println("Email = " + data.email);
        }

        // 3. Search Student
        public void search(int id) {
            if (studentRecord.size() == 0) {
                System.out.println("-> No Record Found !!");
                return;
            }

            for (Student info : studentRecord) {
                if (info.id == id) {
                    System.out.println("-> Student Found !!");

                    displayStudent(info);
                    return;
                }
            }
            System.out.println("-> Student Not Found !!");
        }

        // 4. Update student
        public void update(Student data) {
            if (studentRecord.size() == 0) {
                System.out.println("-> Student Not Found !!");
                return;
            }

            for (int i = 0; i < studentRecord.size(); i++) {
                if (studentRecord.get(i).id == data.id) {

                    studentRecord.set(i, data);

                    System.out.println("-> Student updated Sucessfully");
                    return;
                }
            }
            System.out.println("-> Student ID not Found !!");
        }

        // 5. Delete Student
        public void delete(int id) {
            if (studentRecord.size() == 0) {
                System.out.println("-> Student Not Found !!");
                return;
            }

            for (int i = 0; i < studentRecord.size(); i++) {
                if (studentRecord.get(i).id == id) {
                    studentRecord.remove(i);

                    System.out.println("-> Student deleted Sucessfully !!");
                    return;
                }
            }
            System.out.println("-> Student Not Found !!");

        }

        // 6. Total Student
        public int countStudent() {
            return studentRecord.size();
        }

        // 7. Topper details / Highest marks student
        public void topperStudent() {
            if (studentRecord.size() == 0) {
                System.out.println("-> No Student Found !!");
                return;
            }

            double maxMarks = studentRecord.get(0).marks;
            Student topper = studentRecord.get(0);

            for (Student info : studentRecord) {

                if (maxMarks < info.marks) {
                    maxMarks = info.marks;
                    topper = info;
                }
            }

            displayStudent(topper);
        }

        // 8. Lowest marks student
        public void lowestMarkStudent() {
            if (studentRecord.size() == 0) {
                System.out.println("-> No Student Found !!");
                return;
            }

            double minMarks = studentRecord.get(0).marks;
            Student lowStudent = studentRecord.get(0);

            for (Student info : studentRecord) {

                if (minMarks > info.marks) {
                    minMarks = info.marks;
                    lowStudent = info;
                }
            }

            displayStudent(lowStudent);
        }

        // 9. Average marks
        public double averageMarks() {
            if (studentRecord.size() == 0) {
                return 0;
            }

            double totalMarks = 0;

            for (Student info : studentRecord) {
                totalMarks += info.marks;
            }

            return (totalMarks / studentRecord.size());
        }

        // 10. Search by name
        public void searchByName(String name) {
            if (studentRecord.size() == 0) {
                System.out.println("-> No Student Found !!");
                return;
            }

            boolean found = false;

            for (Student info : studentRecord) {
                if (info.name.equalsIgnoreCase(name)) {
                    displayStudent(info);
                    System.out.println();
                    found = true;
                }
            }
            if (!found) {
                System.out.println("-> No Student Found by this Name !!");
            }
        }

        // 11. Student above certain marks
        public void studentAboveMarks(double marks) {
            if (studentRecord.size() == 0) {
                System.out.println("-> No Student Found !!");
                return;
            }

            boolean found = false;

            for (Student info : studentRecord) {
                if (info.marks > marks) {
                    System.out.print(info.id + " ");
                    System.out.print(info.name);
                    System.out.println();
                    found = true;
                }
            }

            if (!found) {
                System.out.println("-> No Student Found above this marks !!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ManagementSystem system = new ManagementSystem();

        System.out.println("\t**************************************");
        System.out.println("\t|WELCOME TO STUDENT MANAGEMENT SYSTEM|");
        System.out.println("\t**************************************");

        while (true) {
            System.out.println();
            System.out.println("1.  Add Student");
            System.out.println("2.  View All Students");
            System.out.println("3.  Search Student");
            System.out.println("4.  Update Student Details");
            System.out.println("5.  Remove Student");
            System.out.println("6.  Total Students");
            System.out.println("7.  Topper Details");
            System.out.println("8.  Lowest Marks Student");
            System.out.println("9.  Average Marks of Students");
            System.out.println("10. Search Student By Name");
            System.out.println("11. Students Above Marks X");
            System.out.println("12. Exit");

            System.out.println("-------------------------------");

            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.println("=====Adding Student=====");

                    Student data = new Student();

                    System.out.print("Enter Student id : ");
                    data.id = sc.nextInt();
                    // valid id
                    while (data.id <= 0) {
                        System.out.print("Enter a Valid Student id : ");
                        data.id = sc.nextInt();
                    }

                    System.out.print("Enter Student Name : ");
                    sc.nextLine();
                    data.name = sc.nextLine();
                    // valid name
                    while (data.name.trim().isEmpty()) {
                        System.out.print("Enter a Valid Student Name : ");
                        data.name = sc.nextLine();
                    }

                    System.out.print("Enter Student Age : ");
                    data.age = sc.nextInt();
                    // valid age
                    while (data.age < 1 || data.age > 150) {
                        System.out.print("Enter a Valid Student Age : ");
                        data.age = sc.nextInt();
                    }

                    System.out.print("Enter Student Gender : ");
                    sc.nextLine();
                    data.gender = sc.nextLine();
                    // valid gender
                    while (!data.gender.equalsIgnoreCase("Male")
                            && !data.gender.equalsIgnoreCase("Female")
                            && !data.gender.equalsIgnoreCase("Other")) {
                        System.out.print("Enter a Valid Student Gender : ");
                        data.gender = sc.nextLine();
                    }

                    System.out.print("Enter Course : ");
                    data.course = sc.nextLine();
                    // valid course
                    while (data.course.trim().isEmpty()) {
                        System.out.print("Enter a Valid Course : ");
                        data.course = sc.nextLine();
                    }

                    System.out.print("Enter Student Marks : ");
                    data.marks = sc.nextDouble();
                    // valid marks
                    while (data.marks < 0 || data.marks > 100) {
                        System.out.print("Enter a Valid Student Marks : ");
                        data.marks = sc.nextDouble();
                    }

                    System.out.print("Enter Student Email : ");
                    sc.nextLine();
                    data.email = sc.nextLine();
                    // valid email
                    while (!data.email.contains("@") || !data.email.contains(".")) {
                        System.out.print("Enter a Valid Student Email : ");
                        data.email = sc.nextLine();
                    }

                    // Adding student
                    system.add(data);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 2:
                    System.out.println("=====View All Students=====");

                    system.viewAllStudents();

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 3:
                    System.out.println("=====Search Student=====");

                    System.out.print("Enter Student id to search : ");
                    int id = sc.nextInt();
                    while (id <= 0) {
                        System.out.print("Enter a Valid Student id : ");
                        id = sc.nextInt();
                    }

                    // Searching student details
                    system.search(id);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 4:
                    System.out.println("=====Update Student Details=====");

                    Student newdata = new Student();

                    System.out.print("Enter Student id : ");
                    newdata.id = sc.nextInt();
                    // valid id
                    while (newdata.id <= 0) {
                        System.out.print("Enter a Valid Student id : ");
                        newdata.id = sc.nextInt();
                    }

                    System.out.print("Enter Student Name : ");
                    sc.nextLine();
                    newdata.name = sc.nextLine();
                    // valid name
                    while (newdata.name.trim().isEmpty()) {
                        System.out.print("Enter a Valid Student Name : ");
                        newdata.name = sc.nextLine();
                    }

                    System.out.print("Enter Student Age : ");
                    newdata.age = sc.nextInt();
                    // valid age
                    while (newdata.age < 1 || newdata.age > 150) {
                        System.out.print("Enter a Valid Student Age : ");
                        newdata.age = sc.nextInt();
                    }

                    System.out.print("Enter Student Gender : ");
                    sc.nextLine();
                    newdata.gender = sc.nextLine();
                    // valid gender
                    while (!newdata.gender.equalsIgnoreCase("Male")
                            && !newdata.gender.equalsIgnoreCase("Female")
                            && !newdata.gender.equalsIgnoreCase("Other")) {
                        System.out.print("Enter a Valid Student Gender : ");
                        newdata.gender = sc.nextLine();
                    }

                    System.out.print("Enter Course : ");
                    newdata.course = sc.nextLine();
                    // valid course
                    while (newdata.course.trim().isEmpty()) {
                        System.out.print("Enter a Valid Course : ");
                        newdata.course = sc.nextLine();
                    }

                    System.out.print("Enter Student Marks : ");
                    newdata.marks = sc.nextDouble();
                    // valid marks
                    while (newdata.marks < 0 || newdata.marks > 100) {
                        System.out.print("Enter a Valid Student Marks : ");
                        newdata.marks = sc.nextDouble();
                    }

                    System.out.print("Enter Student Email : ");
                    sc.nextLine();
                    newdata.email = sc.nextLine();
                    // valid email
                    while (!newdata.email.contains("@") || !newdata.email.contains(".")) {
                        System.out.print("Enter a Valid Student Email : ");
                        newdata.email = sc.nextLine();
                    }

                    // Updating students
                    system.update(newdata);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 5:
                    System.out.println("=====Remove Student=====");

                    System.out.print("Enter Student id to delete : ");
                    id = sc.nextInt();
                    while (id <= 0) {
                        System.out.print("Enter a Valid Student id : ");
                        id = sc.nextInt();
                    }

                    // Deleting student details
                    system.delete(id);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 6:
                    System.out.println("=====Total Students=====");

                    System.out.println("Total Number of Students = " + system.countStudent());

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 7:
                    System.out.println("=====Topper Details=====");

                    // displaying topper details
                    system.topperStudent();

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 8:
                    System.out.println("=====Lowest Marks Student=====");

                    system.lowestMarkStudent();

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 9:
                    System.out.println("=====Average Marks of Students=====");

                    System.out.println("Average Marks = " + system.averageMarks());

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 10:
                    System.out.println("=====Search Student By Name=====");

                    System.out.print("Enter Student Name : ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    // valid name
                    while (name.trim().isEmpty()) {
                        System.out.print("Enter a Valid Student Name : ");
                        name = sc.nextLine();
                    }

                    system.searchByName(name);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 11:
                    System.out.println("=====Students Above Marks X=====");

                    System.out.print("Enter minimum marks : ");
                    double marks = sc.nextDouble();
                    // valid marks
                    while (marks < 0 || marks > 100) {
                        System.out.print("Enter a Valid Minimum Marks : ");
                        marks = sc.nextDouble();
                    }

                    system.studentAboveMarks(marks);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 12:
                    System.out.println("********** Thank You **********");
                    sc.close();
                    return;
                default:
                    System.out.println("!! Please Select a Valid Option");
            }
        }
    }
}