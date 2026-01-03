import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public abstract class TempHumidTemplate implements TempHumid{
    // the intake data
    List<Double> myData;

    // the parsed temp values
    List<Double> myTemps;

    // the parsed humidity values
    List<Double> myHumidity;

    /**
     * no-arg constructor that initializes all fields to empty lists
     */
    public TempHumidTemplate() {
        myData = new ArrayList<Double>();
        myTemps = new ArrayList<Double>();
        myHumidity = new ArrayList<Double>();

    }

    /**
     *
     * @param data
     *   date is in yyyymmdd.0 format, temperature is in F, humidity is in % (0.0-100.0)
     *   invariants:
     *   - always starts with a valid date
     *   - following a date is 0 or more pairs of temperature and humidity values OR a single error value -999
     *   - A data input list may contain multiple dates, the dates may appear in any order
     *   - intakeData may be called multiple times with data from other sensors for the same date
     *
     *   -take the given list and saves it into the myData variable
     */
    @Override
    public void intakeData(List<Double> data) {
        myData = data;
    }

    /**
     * removes non-temp and humidity values from myData
     */
    @Override
    public void clean() {
        List<Double> cleanData = new ArrayList<Double>();
        for (int i = 0; i < myData.size(); i++) {
            if(!isDate(myData.get(i)) && myData.get(i) !=  -999.0){
                cleanData.add(myData.get(i));
            }
        }
        myData = cleanData;
    }

    /**
     * puts data from myData into their respective lists
     */
    @Override
    public void parse() {
        for (int i = 0; i < myData.size(); i++) {
            if (i  % 2 == 0) {
                myTemps.add(myData.get(i));
            }
            else {
                myHumidity.add(myData.get(i));
            }
        }
        myData.clear();
    }

    /**
     * sorts temps and humidity lists
     */
    @Override
    public void sort() {
        myTemps.sort(null);
        myHumidity.sort(null);
    }

    /**
     *
     * @return the largest temp value or -999.0 if the list is empty
     */
    @Override
    public double maxTemperature() {
        if (myTemps.isEmpty()) {
            return -999.0;
        }
        else {
            return myTemps.get(myTemps.size() -1);
        }
    }

    /**
     *
     * @return the smallest humidity % or -999.0 if the list is empty
     */
    @Override
    public double minHumidity() {
        if (myHumidity.isEmpty()) {
            return -999.0;
        }
        else {
            return myHumidity.get(0);
        }
    }
}
