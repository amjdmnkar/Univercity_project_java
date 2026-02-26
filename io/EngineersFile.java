package univrcity.io;
//amjad mnkar 
import univrcity.staff.Engineer;


 
public class EngineersFile extends Fils<Engineer> {

    @Override
    protected String fileName() {
        return "engineers.csv";
    }

    @Override
    protected Engineer fromColumns(String[]c){
        if(c.length<2){
            throw new IllegalArgumentException("Bad record");
        }
        String name=c[0];
        int age=Integer.parseInt(c[1]);

        return new Engineer(name,age);
    }

    @Override
    protected String toCsv(Engineer e){
        return String.format("%s,%d",e.getName(),e.getAge());
    }
}
