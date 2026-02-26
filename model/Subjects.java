package univrcity.model;
import java.util.*;


public class Subjects 
{
private final String name;
private final int hours;
private final List<String> prerequisites;
private final int    maxStudents;
private int  currentStudents;
private boolean   available;

public static final double HOUR_PRICE = 225000;

public Subjects(String name,int hours,List<String> prerequisites,
 boolean available, int    maxStudents) {

 if (hours <= 0) throw new IllegalArgumentException("Hour must be > 0");
this.name = name;
this.hours   = hours;
this.prerequisites = List.copyOf(prerequisites); // نسخة غير قابلة للتعديل
this.available = available;
this.maxStudents = maxStudents;
    
}
//-------------------------------------------------------

   
    /*  من شان نستخدم سعة عشوائية  */

public Subjects(String name,int hours,List<String> prerequisites,boolean available){
 this(name,hours,prerequisites,available,new Random().nextInt(11)+20);
    }
    
public Subjects(String name, int hours) {
this(name, hours, java.util.List.of(), true);   
    }

    
    
public double getPrice() { 
    return hours * HOUR_PRICE;}
public int  getHours()  {
     return hours;}
    public String getName()  { 
        return name;}
public int  getMaxStudents() {
    return maxStudents; }
public int    getCurrentStudents()   { 
    return currentStudents; }
 public boolean isAvailable() {
     return available; }
public void   setAvailable(boolean b){
     available = b; }

public List<String> getPrerequisites() {
    return prerequisites;
}

public boolean canRegister(StudentAcount student){

if(!available){

System.out.println("Course dont available");
 return false;
 }

if(currentStudents>=maxStudents)  { 
System.out.println("Course full");
return false;
 }

for(String p:prerequisites)

if(!student.hasPassedSubject(p)){
System.out.println("Missing prerequisite: "+p);
return false;
 }
 return true;
    }

public void incrementCurrentStudents(){ currentStudents++; }
public void decrementCurrentStudents(){ if(currentStudents>0) currentStudents--; }

public void displayInfo(){
System.out.printf("""
     \nCourse: %s
dours: %d
registring: %d/%d
Price: %.0f SYP

""",name,hours,currentStudents,maxStudents,getPrice());

 if(!prerequisites.isEmpty()) System.out.println("Prerequisites  : "+prerequisites);
    }

    //  على أساس الاسم

@Override public boolean equals(Object o){
    
 return (o instanceof Subjects s) && Objects.equals(name,s.name);

    }

@Override public int hashCode(){

return Objects.hash(name);

}
}
