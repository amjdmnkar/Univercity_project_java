/*  Amjad mnkar  */
package univrcity.io;

import univrcity.model.Subjects;

import java.util.Arrays;
import java.util.List;

public class SubjectsFile extends Fils<Subjects> {

    @Override
    protected String fileName() {
        return "subjects.csv";
    }

    /*-------------------------------------------*/
    @Override
    protected Subjects fromColumns(String[] c) {
        if (c.length < 5)             // نحتاج 5 أعمدة على الأقل
            throw new IllegalArgumentException("Bad record");

        String name=c[0];
        int hours= Integer.parseInt(c[1]);
        boolean available=c[2].trim().equals("1");
        int maxStudents=Integer.parseInt(c[3]);

      
        List<String> prereq=c[4].isEmpty()?List.of():Arrays.asList(c[4].split(";"));

        return new Subjects(name, hours, prereq, available, maxStudents);
    }

    /*-------------------------------------------*/
    @Override
    protected String toCsv(Subjects s) {
        String prereqJoined = String.join(";", s.getPrerequisites());
        return String.format("%s,%d,%d,%d,%s",
             s.getName(),
           s.getHours(),
       s.isAvailable() ? 1 : 0,
          s.getMaxStudents(),
            prereqJoined);
    }
}
