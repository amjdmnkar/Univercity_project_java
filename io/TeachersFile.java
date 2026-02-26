/*  univrcity/io/TeachersFile.java  */
package univrcity.io;

import java.util.*;

import univrcity.staff.Engineer;
import univrcity.staff.Prof;
import univrcity.model.Person;


public class TeachersFile extends Fils<Person> {

    
    @Override
    protected String fileName() {
        return "teachers.csv";
    }

   
    @Override
    protected Person fromColumns(String[]c){
        if (c.length<3)
            throw new IllegalArgumentException("Bad record");

        String type=c[0];
        String name=c[1];
        int age=Integer.parseInt(c[2]);

        switch(type){
            case "ENG" -> {
                return new Engineer(name, age);                  
            }
            case "PROF" -> {
                if (c.length < 4)
                    throw new IllegalArgumentException("Prof record missing phdSource");
                String phdSource = c[3];
                return new Prof(name, age, phdSource);
            }
            default -> throw new IllegalArgumentException("Unknown teacher type: " + type);
        }
    }

    @Override
    protected String toCsv(Person p){

          if (p instanceof Engineer e){
            return String.format("ENG,%s,%d",
                                 e.getName(), e.getAge());
        }
        if (p instanceof Prof pr){
            return String.format("PROF,%s,%d,%s",  pr.getName(), pr.getAge(), pr.getPhdSource());
        }
        throw new IllegalArgumentException("Unsupported teacher subclass: "+ p.getClass().getSimpleName());
    }

    public List<Engineer> loadEngineers() {
        List<Engineer> list = new ArrayList<>();
        for (Person p : load())
            if (p instanceof Engineer e) list.add(e);
        return list;
    }

    public List<Prof> loadProfessors(){
        List<Prof> list = new ArrayList<>();
        for (Person p : load())
            if (p instanceof Prof pr) list.add(pr);
        return list;
    }

    
    public void saveAll(List<Engineer> engs, List<Prof> profs){
        List<Person> all = new ArrayList<>(engs.size() + profs.size());
        all.addAll(engs);
        all.addAll(profs);
        save(all);
    }
}
