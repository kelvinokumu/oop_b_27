package week2_classes_objects;

public class Student {
    String name;
    String course;
    String email;
    private int ID;
    static String universityname = "Strathmore";

    Student(String name, String course, String email, int ID){
        this.name = name; // init
        this.course = course;
        this.email = email;
    
        setID(ID);
    }

    void setID(int ID){
        if (ID == 123){
            this.ID = ID;
            System.out.println("Correct ID");
        } else {
            System.out.println("Wrong ID");
        }
    }

    void getDetails(){
        System.out.println("Name "+name);
        System.out.println("Course "+this.course);
        System.out.println("Email "+email);
        System.out.println("ID "+ID);
        System.out.println(universityname);
    }

}
