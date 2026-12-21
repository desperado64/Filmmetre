package mg.com.filmmetre.util.joda;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

public class DateTimeFunc {

    public static String convertTrDate(String date)
    {
        try {
            DateTime dt = DateTime.parse(date);
            DateTimeFormatter dtf = DateTimeFormat.forPattern("dd-MM-yyyy");
            return dtf.print(dt).replace("-",".");
        } catch (Exception e) {
            e.printStackTrace();
            return "-";
        }
    }

//    public static String uniTrDate(String date)
//    {
//        try {
//            DateTime dt = DateTime.parse(date,DateTimeFormatter())
//            DateTimeFormatter dtf =DateTimeFormat.forPattern("dd-MM-yyyy");
//            return dtf.print(dt).replace("-",".");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return "-";
//        }
//    }
}
