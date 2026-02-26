package univrcity.model;

public class StudentSubject implements Passable {
     
      
private Subjects subject;
 private boolean  passed;
public StudentSubject(Subjects subject, boolean passed){
if (subject == null) {
    throw new IllegalArgumentException("Subject cannot be null.");
}

this.subject = subject;
this.passed  = passed;

}


public Subjects getSubject(){ 
return subject; 
}
 @Override
 public boolean  isPassed(){
return passed;
     }
 @Override
public void setPassed(boolean p){
this.passed = p; 
    }
    }
      

