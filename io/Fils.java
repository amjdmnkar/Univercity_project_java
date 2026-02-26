/* amjad mnkar  */
package univrcity.io;

import java.io.*;
import java.util.LinkedList;
import java.util.List;


 
 // @param <T> نوع الكائنات   يلي لح تنحفظ و تتخمل.
 
public abstract class Fils<T> {

   //--------------------------------------------------------

    /** اسم الملف الكامل (students.csv, subjects.csv …) */
    protected abstract String fileName();

    //هاد بيقرأ و بحطن بالاوبجكتT
    protected abstract T fromColumns(String[] cols);

    //هاد بيطبع من اوبجكت للملف
    protected abstract String toCsv(T obj);

    //----------------------------------------------------------------------------

    public LinkedList<T> load() {
        LinkedList<T> list = new LinkedList<T>();

        File file = new File(fileName());

        if (!file.exists()) {
            return list;
        }

        BufferedReader br = null;//هاد الاوبجيكت بيقرأ الملفات
        try {
            br = new BufferedReader(
                     new InputStreamReader(
                         new FileInputStream(file), "UTF-8"));

            String line;
            while ((line = br.readLine()) != null) {//بيقرأ سطر سطر
                
                String[] cols = line.split(",", -1);//(-1)مشان القيم الفاضية بينحط فاصلة ليبين انو هون مفروض يكون في قيمة
                try {
                    list.add(fromColumns(cols));//هيك خطينا كلشي سطور قريتاها يهاد ال اوبجكت
                } catch (Exception ex) {
                    System.err.println("  Skip bad record: " + line);
                }
                
            }

        } 
        catch (IOException ex) {
            System.err.println(" Error loading " + fileName() + ": " + ex.getMessage());
        }
         finally {
            if (br != null)
                try { br.close(); } catch (IOException ignored) { }
        }
        return list;
    }

    //--------------------------------------------------

    public void save(List<T> list) {
        PrintWriter pw = null;//هاد يلي بيكتب عالملف 

        try {
            pw = new PrintWriter(//ابن عمو م println
                 new OutputStreamWriter(//هاد بحزل البتات لحروف
                 new FileOutputStream(fileName()), "UTF-8"));//بيفتح ملف الكتابة و اذا مافي بينشأ

            for (T obj : list) {
                pw.println(toCsv(obj));
            }

        } catch (IOException ex) {
            System.err.println(" Error saving " + fileName() + ": " + ex.getMessage());
        } finally {
            if (pw != null) pw.close();  
        }
    }
}


