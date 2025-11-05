class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

class BCAStudent extends Student {
    int semester;

    BCAStudent(String name, int rollNo, int semester) {
        super(name, rollNo);
        this.semester = semester;
    }
}

public class Q1 {
    public static void main(String[] args) {
        String krishnaData = "Krishna's Student Records";

        try {
            BCAStudent[] students = new BCAStudent[3];
            students[0] = new BCAStudent("Krishna Jain", 35109, 6);
            students[1] = new BCAStudent("Tara Mehra", 36725, 7);
            students[2] = new BCAStudent("Ishan Roy", 36287, 5);

            System.out.println(krishnaData + " - Detailed Report:");

            for (int i = 0; i < students.length; i++) {
                System.out.println("Name: " + students[i].name +
                        ", Roll No: " + students[i].rollNo +
                        ", Semester: " + students[i].semester);
            }

            System.out.println("Attempting to access invalid index to demonstrate exception:");
            System.out.println(students[3].name);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        } catch (NumberFormatException e) {
            System.out.println("Exception caught: " + e);
        }
    }
}
