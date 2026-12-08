class Person {
    String name = "Hycyy";
    int age = 20;

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    void showStudent() {
        System.out.println("Status: Student");
        System.out.println("Study: Information System");
    }
}

class Teacher extends Person {
    void showTeacher() {
        System.out.println("Status: Teacher");
        System.out.println("Job: Teaching");
    }
}

class Doctor extends Person {
    void showDoctor() {
        System.out.println("Status: Doctor");
        System.out.println("Job: Treating Patients");
    }
}

public class PersonInheritance {
    public static void main(String[] args) {

        Student s = new Student();

        System.out.println("=== STUDENT ===");
        s.displayPerson();
        s.showStudent();

        Teacher t = new Teacher();

        System.out.println("\n=== TEACHER ===");
        t.displayPerson();
        t.showTeacher();

        Doctor d = new Doctor();

        System.out.println("\n=== DOCTOR ===");
        d.displayPerson();
        d.showDoctor();
    }
}