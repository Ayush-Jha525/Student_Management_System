import java.util.*;
//For File MAnagement System   
import java.io.FileReader; //used for Reading
import java.io.BufferedReader; //used for Reading   
import java.io.FileWriter; //used for Writing
import java.io.IOException; //used for File Exception Handling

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
        ArrayList<Student> studentRecord;

        // Constructor
        public ManagementSystem() {
            studentRecord = new ArrayList<>();
            loadDataFromFile();
        }
        // File Methods

        // 1. Loads All the data from the csv file
        public void loadDataFromFile() {
            String line;
            try (BufferedReader reader = new BufferedReader(new FileReader("src/StudentsData.csv"))) {
                while ((line = reader.readLine()) != null) {
                    String[] fileData = line.split(",");

                    // If the data is invalid
                    if (fileData.length != 7) {
                        continue;
                    }

                    Student data = new Student();

                    data.id = Integer.parseInt(fileData[0].trim());
                    data.name = fileData[1].trim();
                    data.age = Integer.parseInt(fileData[2].trim());
                    data.gender = fileData[3].trim();
                    data.course = fileData[4].trim();
                    data.marks = Double.parseDouble(fileData[5].trim());
                    data.email = fileData[6].trim();

                    studentRecord.add(data);
                }
            } catch (IOException e) {
                System.out.println("No existing student data found.");
            }
        }

        // 2. Writes all Data to the file
        public void writeDataToFile() {
            try {
                FileWriter writer = new FileWriter("src/StudentsData.csv");

                for (Student data : studentRecord) {
                    StringBuilder stringData = new StringBuilder();

                    stringData.append(data.id + ",");
                    stringData.append(data.name + ",");
                    stringData.append(data.age + ",");
                    stringData.append(data.gender + ",");
                    stringData.append(data.course + ",");
                    stringData.append(data.marks + ",");
                    stringData.append(data.email + "\n");

                    writer.write(stringData.toString());
                }
                writer.close();

            } catch (IOException e) {
                System.out.println("Error while Writing student Data !!");
            }
        }

        // User methods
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

        // 12. Exit Program
        public void exitProgram() {
            writeDataToFile();
        }

        // Takes user input
        public Student takeUserInput() {
            Scanner sc = new Scanner(System.in);

            Student data = new Student();

            // Input ID
            while (true) {
                try {
                    System.out.print("Enter Student id : ");
                    data.id = Integer.parseInt(sc.nextLine());
                    // valid id check
                    while (data.id <= 0) {
                        System.out.print("Enter a Valid Student id : ");
                        data.id = Integer.parseInt(sc.nextLine());
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Student ID must be a Integer !!");
                }
            }

            // Input Name
            System.out.print("Enter Student Name : ");
            data.name = sc.nextLine().trim(); // Remove leading and trailing spaces

            // Valid name pattern using regex:
            // 1. [a-zA-Z]+ -> First word must contain one or more letters.
            // 2. ( [a-zA-Z]+) -> A single space followed by another word containing
            // letters.
            // 3. * -> Allows the second pattern to repeat zero or more times.
            // This supports names with multiple words.

            while (!data.name.matches("[a-zA-Z]+( [a-zA-Z]+)*")) {
                System.out.print("Enter a Valid Student Name : ");
                data.name = sc.nextLine().trim();
            }

            // Input Age
            while (true) {
                try {
                    System.out.print("Enter Student Age : ");
                    data.age = Integer.parseInt(sc.nextLine());
                    // valid age
                    while (data.age < 1 || data.age > 150) {
                        System.out.print("Enter a Valid Student Age : ");
                        data.age = Integer.parseInt(sc.nextLine());
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Age must be a Integer !!");
                }
            }

            // Input Gender
            System.out.print("Enter Student Gender(Male/Female/Other) : ");
            data.gender = sc.nextLine().trim();
            // valid gender
            while (!data.gender.equalsIgnoreCase("Male")
                    && !data.gender.equalsIgnoreCase("Female")
                    && !data.gender.equalsIgnoreCase("Other")) {
                System.out.print("Enter a Valid Gender : ");
                data.gender = sc.nextLine().trim();
            }

            // Input Course
            System.out.print("Enter Course : ");
            data.course = sc.nextLine().trim();
            // valid course
            while (data.course.isEmpty()) {
                System.out.print("Enter a Valid Course : ");
                data.course = sc.nextLine().trim();
            }

            // Input Marks
            while (true) {
                try {
                    System.out.print("Enter Student Marks(0-100) : ");
                    data.marks = Double.parseDouble(sc.nextLine());
                    // valid marks
                    while (data.marks < 0 || data.marks > 100) {
                        System.out.print("Enter Marks between(0 - 100) : ");
                        data.marks = Double.parseDouble(sc.nextLine());
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Student marks must be a Whole number !!");
                }
            }

            // Input Email
            System.out.print("Enter Student Email : ");
            data.email = sc.nextLine().trim();

            // Email validation regex:
            // ^ -> Start of the string
            // [A-Za-z0-9+_.-]+ -> Username part: one or more letters, digits, +, _, . or -
            // @ -> Must contain exactly one '@' separator
            // [A-Za-z0-9.-]+ -> Domain part: one or more letters, digits, . or -
            // \\. -> A literal dot before the domain extension
            // [A-Za-z]{2,} -> Domain extension containing at least 2 letters (com, in, edu,
            // org, etc.)
            // $ -> End of the string

            // Example valid emails:
            // john123@yahoo.in
            // test.user@college.edu

            while (!data.email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                System.out.print("Enter a Valid Email : ");
                data.email = sc.nextLine().trim();
            }

            return data;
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

            int choice;
            while (true) {
                try {
                    System.out.print("Enter Your Choice : ");
                    choice = Integer.parseInt(sc.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Please Enter a Valid Integer choice !!");
                }

            }

            System.out.println();

            switch (choice) {
                case 1:
                    System.out.println("=====Adding Student=====");

                    Student data = system.takeUserInput();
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

                    int id;
                    while (true) {
                        try {
                            System.out.print("Enter Student id to search : ");
                            id = Integer.parseInt(sc.nextLine());
                            while (id <= 0) {
                                System.out.print("Enter a Valid Student id : ");
                                id = Integer.parseInt(sc.nextLine());
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Please Enter a Valid Student ID !!");
                        }

                    }

                    // Searching student details
                    system.search(id);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 4:
                    System.out.println("=====Update Student Details=====");

                    Student newdata = system.takeUserInput();

                    // Updating students
                    system.update(newdata);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 5:
                    System.out.println("=====Remove Student=====");

                    while (true) {
                        try {
                            System.out.print("Enter Student id to Delete : ");
                            id = Integer.parseInt(sc.nextLine());
                            while (id <= 0) {
                                System.out.print("Enter a Valid Student id : ");
                                id = Integer.parseInt(sc.nextLine());
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Please Enter a Valid Student ID !!");
                        }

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

                    String name;
                    System.out.print("Enter Student Name : ");
                    name = sc.nextLine().trim(); // Remove leading and trailing spaces
                    while (!name.matches("[a-zA-Z]+( [a-zA-Z]+)*")) { // name validation regex
                        System.out.print("Enter a Valid Student Name : ");
                        name = sc.nextLine().trim();
                    }

                    system.searchByName(name);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 11:
                    System.out.println("=====Students Above Marks X=====");

                    double marks;
                    while (true) {
                        try {
                            System.out.print("Enter minimum marks : ");
                            marks = Double.parseDouble(sc.nextLine());
                            // valid marks
                            while (marks < 0 || marks > 100) {
                                System.out.print("Enter Marks between(0 - 100) : ");
                                marks = Double.parseDouble(sc.nextLine());
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Student marks must be a Whole number !!");
                        }
                    }

                    system.studentAboveMarks(marks);

                    System.out.println();
                    System.out.println("--x--x--x--x--x--x--x--x--x--x--\n");
                    break;
                case 12:
                    system.exitProgram();
                    System.out.println("********** Thank You **********");
                    sc.close();
                    return;
                default:
                    System.out.println("!! Please Select a Valid Option");
            }
        }
    }
}