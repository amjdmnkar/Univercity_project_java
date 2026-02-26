  package univrcity.model;
import java.time.LocalDate;
import java.util.LinkedList;


public class StudentAcount extends Person {

    //private String name;
    private int id;
    //private int age;//>18//<80
    private int level;//<11 //في حال اعتبرناا كل فصل ليفل
     private double balance=4500000; // الرصيد النهائي//ملخص مالي بيعطي الؤصيد النهائي
   private String certSource;
private LocalDate certDate;
//   تاريخ و مصدر الشهادة
    public static final int firstcash=4500000; 
  private  LinkedList <StudentSubject> registeredSubjects=new LinkedList<>();//مواد الطالب الواحد

StudentAcount(){
 super(null,0);
 level=0;
 balance=0.0;
certDate=null;
certSource=null;

}
public StudentAcount(String name,int id,int age,int level,double balance,LocalDate localDate,String certSouurce ){
   super(name,validateAge(age));
    this.id=validateid(id);
       
             
        
              this.level=validateLevel(level);
    this.balance=balance;
    
     }

     public StudentAcount(String name,int id,int age,int level,double balance){
    super(name, validateAge(age));
        //this.name = name;
    this.id   = validateid(id);
    //this.age  = age;
    this.level= validateLevel(level);
    this.balance = balance;
}
public StudentAcount(String name, int id, int age, int level) {
    super(name,validateAge(age));   
    // this.name  = name;
        this.id    = id;
        //this.age   = age;
        this.level = validateLevel(level);
    }
    //---------------------------------------------
    private static int validateid(int id){
        if(id<1000||id>10000)
            throw new IllegalArgumentException("id must be 1000-->10000 . ");
            return id;
        
    }
    //----------------------------------------------
    private static int validateAge(int age){//طبقة تحقق اضافية مشان العمر
    if(age<18||age>80)
        throw new IllegalArgumentException("Age must be 18–80");
    return age;
}
//---------------------------------------------------------
private static int validateLevel(int lvl){//the same thing with level...
    if(lvl < 1 || lvl > 10)
        throw new IllegalArgumentException("Level must be 1–10");
    return lvl;
}
//-----------------------------------------

public void setCertificate(LocalDate date) {
    this.certDate = date;
}
public String getCertDateFormatted() {
    return certDate != null
           ? certDate.toString()     // yyyy-MM-dd
           : "N/A";
}


//------------------------------------------------------------------------------------------------
 
    
 public int getId() {
        return id;
    }
    

    
    public String getName(){
        return name;
    }
    
    
    public int getAge(){
        return age;
    }
    
    public int getLevel(){
        return level;
    }
    
    public double getBalance(){
        return balance;
    }
    
   public LocalDate getCertDate()   { return certDate;   }
public String    getCertSource() { return certSource; }

    
    public LinkedList<StudentSubject> getRegisteredSubjects(){
        return registeredSubjects;
    }
    
    //-----------------------------------------------------------
 public boolean addSubject(Subjects subj,boolean passed){
    if(!subj.canRegister(this)){ System.out.println("Course is full.");
    return false;
}
    registeredSubjects.add(new StudentSubject(subj, passed));
    balance-=subj.getPrice();
    subj.incrementCurrentStudents();
    return true;
 }
//---------------------------------------------
public boolean removeSubject(String subjectName){
        for (StudentSubject ss : registeredSubjects){
            if (ss.getSubject().getName().equals(subjectName)){
                balance -= ss.getSubject().getPrice();//get subject becouse StudentSubject now is a 'Class'
                ss.getSubject().decrementCurrentStudents();
                return registeredSubjects.remove(ss);
            }
        }
        return false;
    }
    //---------------------------------------------------
    public boolean withdrawSubject(String subjectName ){
        for(StudentSubject ss : registeredSubjects){
            if(ss.getSubject().getName().equals(subjectName)){
                double refund=ss.getSubject().getPrice()*2.0/3.0;
                balance+=refund;
                ss.getSubject().decrementCurrentStudents();
                registeredSubjects.remove(ss);
                return true;
            }
        }return false;
        
    }
    //--------------------------------------------------
       public double getTotalPayment(){ 
        double total =0;
        for(StudentSubject ss:registeredSubjects){
       
       total+=ss.getSubject().getPrice();}
       return total;
      }
      //-------------------------------------------------------
    
//-------------------------------------------------------
public StudentSubject findSubject(String subjectName){
        for (StudentSubject ss : registeredSubjects)
            if (ss.getSubject().getName().equals(subjectName))
                return ss;
        return null;
    }
    //-------------------------------------------------
   public int getTotalRegisteredHours(){
        int total = 0;
        for (StudentSubject ss : registeredSubjects)
            total += ss.getSubject().getHours();
        return total;
    }
    //--------------------------------------
     public boolean hasPassedSubject(String subjectName){
        for (StudentSubject ss : registeredSubjects)
            if (ss.getSubject().getName().equals(subjectName) && ss.isPassed())
                return true;
        return false;
    }
    //--------------------------------------------
    public void printRegistrationSummary(){
        System.out.println("\nRegistration Summary");
        System.out.println("---------------------------");
        System.out.println("Student: " + name);
        System.out.println("ID: " + id);
        System.out.println("Registered Hours: " + getTotalRegisteredHours());
        System.out.println("Total Due: " + getTotalPayment() + " SYP");
        System.out.println("Current Balance: " + balance + " SYP");
        System.out.println("---------------------------");
        if (getTotalRegisteredHours() < 12)
            System.out.println("Warning: Minimum 12 hours required!");
    }
    //----------------------------------------------
public void printSubjectStatus(){
        System.out.println("\nSubject Status for " + name);
        System.out.println("---------------------------");
        for (StudentSubject ss : registeredSubjects){//بيمرق عكل مواد الطالب بياخد حالتها 
            String status ;
           if(  ss.isPassed()==true) {status="Passed";} 
           else{ status="Failed";}
            System.out.println(  ss.getSubject().getName() + ": " + status);//هون بيطبع كل ماده و حالتها
        }
    }
}

  

