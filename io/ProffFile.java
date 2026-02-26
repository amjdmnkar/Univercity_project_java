/*  amjad mnkar  */
package univrcity.io;

import univrcity.staff.Prof;


public class ProffFile extends Fils<Prof>{

   
    @Override
    protected String fileName(){
        return "professors.csv";
    }

    @Override
    protected Prof fromColumns(String[]c){
        if (c.length<3)
            throw new IllegalArgumentException("Bad record");

        String name = c[0];
        int age = Integer.parseInt(c[1]);
        String phdSource=c[2];

        return new Prof(name,age,phdSource);
    }

   
    @Override
    protected String toCsv(Prof p){
        return String.format("%s,%d,%s",p.getName(),p.getAge(),p.getPhdSource());  
    }
}
