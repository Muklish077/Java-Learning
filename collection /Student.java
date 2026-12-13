//student using set 
import java.util.Objects;

public class Student {
    String name;
    int rollno;

    public Student(String name , int rollno){
       this.name = name  ;
       this.rollno = rollno ;

    }
    @Override
    public String toString(){
        return "student{" +
        "name='" + name + '\'' +
        ", rollno = " + rollno +
        '}';
    }
    @Override
    public boolean equals (Object o) {
        if (this == o) return true;
        if (o == null || getClass() != getClass() ) return false ;
        Student student = (Student) o;
        return rollno == student.rollno;

    }
    @Override
    public int hashCode(){
        return Objects.hash(rollno);
    }
}
