
package univrcity.model;
import java.util.Random;
import java.util.LinkedList;
public  class AutoId {
    private static LinkedList<Integer> idlist=new LinkedList<>();
   private static Random random=new Random();
   public static int getId(){
    int randomnum= random.nextInt(9000)+1000;
     
     if(!idlist.contains(randomnum)){
     idlist.add(randomnum);     
       return randomnum;
     }
        return getId();
     
  

    }
    
}
