public class Student {
    String name;
    int id;
    Student(){

    }
    Student(Student s){
        this.name=s.name;
        this.id=s.id;
    }

    static void main(String[] args) {
        Student std=new Student();
        std.name="Babli";
        std.id=199;

        Student std2=new Student(std);
    }
}
