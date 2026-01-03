import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class TempHumidRTPByDate extends TempHumidRTP{
    // date in yyyymmdd.0 format (assumed between 1970 and 9999)
    double date;

    /**
     *
     * @param date
     *  given date
     */
    public TempHumidRTPByDate(double date) {
        this.date = date;
    }

    /**
     * cleans data so that only the data that corresponds to our date is left
     */
    @Override
    public void clean() {
        boolean isItMyDate = false;
        List<Double> cleanList = new ArrayList<Double>();
        for (int i = 0; i < myData.size(); i++) {
            if (isDate(myData.get(i))){
                if (myData.get(i) == this.date) {
                    isItMyDate = true;
                    cleanList.add(myData.get(i));
                }
                else {
                    isItMyDate = false;
                }
            }
            else if (isItMyDate) {
                cleanList.add(myData.get(i));
            }
        }
        myData = cleanList;
        super.clean();

    }
}
