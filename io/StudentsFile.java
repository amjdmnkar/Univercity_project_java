/*  Amjad mnkar  */
package univrcity.io;

import univrcity.model.StudentAcount;   // الاسم الصحيح للحرف C

public class StudentsFile extends Fils<StudentAcount> {

    /*--------------------------------------------*/
    @Override
    protected String fileName() {
        return "students.csv";
    }

    /*--------------------------------------------*/
    @Override
    protected StudentAcount fromColumns(String[]c){
           if (c.length<5){
            throw new IllegalArgumentException("Bad record");}

        int id=Integer.parseInt(c[0]);
        String name= c[1];
        int age=Integer.parseInt(c[2]);
        int level=Integer.parseInt(c[3]);
        double balance=Double.parseDouble(c[4]);

  
        return new StudentAcount(name,id,age,level,balance);
    }

    //-------------------------------------------
    @Override
    protected String toCsv(StudentAcount s) {
        return String.format("%d,%s,%d,%d,%.2f",s.getId(),s.getName(),s.getAge(),s.getLevel(),s.getBalance());
    }
}
