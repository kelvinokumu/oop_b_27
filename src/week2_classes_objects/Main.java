package week2_classes_objects;

public class Main {
    public static void main(String[] args){
        Student student1 = new Student("Brian","ICS","b@gmail.com",123);
        student1.getDetails();  // calling from object
        // Student.getDetails();   // calling from the Class
        // System.out.println(student1.name);
        // System.out.println(student1.course);
        // System.out.println(student1.email);
        // System.out.println(student1.ID);
    }

}
