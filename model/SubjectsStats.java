package univrcity.model;
//كلاس مأمون 
import java.util.Comparator;
import java.util.LinkedList;;

// ادوات احصائية    
public class SubjectsStats {

    public static Subjects mostEnrolled( LinkedList <Subjects> catalog){
        return catalog
                      .stream()
                      .max(Comparator.comparingInt(Subjects::getCurrentStudents))
                      .orElse(null);
    }

    public static Subjects leastEnrolled( LinkedList <Subjects> catalog){
        return catalog
                      .stream()
                      .min(Comparator.comparingInt(Subjects::getCurrentStudents))
                      .orElse(null);
    }

    public static Subjects findByName(String name, LinkedList<Subjects> catalog) {
        for (Subjects subj : catalog) {
            if (subj.getName().equalsIgnoreCase(name)) {
                return subj;
            }
        }
        return null;
    }


    public static void displayStats( LinkedList <Subjects> catalog) {
    Subjects most = mostEnrolled(catalog);
    Subjects least = leastEnrolled(catalog);
    System.out.println("\n--- Subjects Statistics ---");
    if (most != null)
        System.out.println("Most enrolled subject: " + most.getName() + " (" + most.getCurrentStudents() + " students)");
    if (least != null)
        System.out.println("Least enrolled subject: " + least.getName() + " (" + least.getCurrentStudents() + " students)");
}

}
