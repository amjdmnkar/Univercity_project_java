
package univrcity.ui;

import univrcity.model.Subjects;
import univrcity.model.SubjectsStats;

import java.util.*;

/*
 * واجهة لاضافة مادة من المستخدم
 */
public class CourseAdder {

    
private final LinkedList<Subjects> catalog
;  

 
// (StudentCLI)  نفس السكنر المستخدم من 
private final Scanner scanner;                     

    
    public CourseAdder( LinkedList<Subjects> catalog
, Scanner scanner) {
        this.catalog = catalog;
        this.scanner      = scanner;
    }


   //الدالة الرئيسية لاضافة مادة 
      
   public void addNewCourse() {
String name=null;


//  ادخال اسم المادة المراد اضافتها
System.out.print("Course name: ");
 name =scanner.nextLine().trim();
if (name.isEmpty())
{ 
System.out.println("Name cannot be empty");
 return;
}
if (SubjectsStats.findByName(name,catalog)!=null)
{ 
System.out.println("Course already exists");
 return;
    
    }

//  إدخال عدد الساعات

int hours = readInt("numbers of hours (2 -> 6)", 1, 6);

// إدخال المتطلبات اذا كان موجود

List<String> prereqs = new ArrayList<>();
while (true) {

System.out.print("add prerequisite if have (y/n) \n note: 'prerequisite 'is a coure he came befor the course you want to add");

 if (!scanner.nextLine().trim().toLowerCase().startsWith("y")) 
 
 break;
 
 System.out.print(" Prerequisite course name: ");
 
 prereqs.add(scanner.nextLine().trim());

        }

       
int cap = readInt("Maximm students (10 -->  50)", 10, 50);


Subjects course = new Subjects(name, hours, prereqs, true, cap);
for (Subjects s : catalog) {
    if (s.getName().equalsIgnoreCase(name)) {
        System.out.println("Course already exists!");
        return;
    }
} 
catalog.add(course);
System.out.println("course added successful");
    }

    
// التأكد من أن الادخال صحيح
private int readInt(String prompt, int min, int max) {
 while (true) {
System.out.print(prompt + ": ");

try {
int v = Integer.parseInt(scanner.nextLine().trim());
if (v >= min && v <= max) return v;   
            
} 
catch (NumberFormatException ignored) { }

 System.out.println("Invalid value!");     
 }
 }
}
