import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class StudentManagement implements Management<Student> {

    public void displayStudents(List<Student> students, Consumer<Student> con){
        con=(student)-> System.out.println(student);
        for(Student s : students){
            con.accept(s);
        }

    }
    public void displayStudentsByFilter(List<Student> students, Predicate<Student> pre, Consumer<Student> con){

        pre=(s)-> s.getAge()>20;
        con=(student)-> System.out.println(student);
        for(Student s : students){
            if(pre.test(s)){
                con.accept(s);
            }
        }


    }
    public String returnStudentsNames(List<Student> students, Function<Student, String> fun){
        fun=( s)-> s.getNom();
        for(Student s : students){
            if (fun.apply(s)!=null)
                return fun.apply(s);

        }
        return null;

    }
    public Student createStudent(Supplier<Student> sup){
        return sup.get();
    }
    public List<Student> sortStudentsById(List<Student> students, Comparator<Student> com){
        com=(t1,t2)->t1.getId()-t2.getId();
        List<Student> sortedStudents=students;
        sortedStudents.sort(com);
        return sortedStudents;

    }
    public Stream<Student> convertToStream(List<Student> students){
        return students.stream();
    }
}
