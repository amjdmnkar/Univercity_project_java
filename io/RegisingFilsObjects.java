/* Amjad mnkar */
package univrcity.io;

import java.util.*;
import univrcity.model.*;
import univrcity.staff.*;

public final class RegisingFilsObjects{

    public final StudentsFile stuDAO=new StudentsFile();
    public final SubjectsFile subDAO=new SubjectsFile();
    public final EngineersFile engDAO= new EngineersFile();
    public final ProffFile proDAO=new ProffFile();

    public final LinkedList<StudentAcount> students=stuDAO.load();
    public final LinkedList<Subjects> catalog=subDAO.load();
    public final ArrayList<Engineer> engineers=new ArrayList<>(engDAO.load());
    public final ArrayList<Prof>professors=new ArrayList<>(proDAO.load());

    public void saveAll(){
        stuDAO.save(students);
        subDAO.save(catalog);
        engDAO.save(engineers);
        proDAO.save(professors);
    }
}
