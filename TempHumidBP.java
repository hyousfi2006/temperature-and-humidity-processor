public class TempHumidBP extends TempHumidTemplate{

    /**
     *
     * @return the max temperature after cleaning, parsing and sorting
     */
    @Override
    public double maxTemperature() {
        this.clean();
        this.parse();
        this.sort();
        return super.maxTemperature();
    }

    /**
     *
     * @return the min humidity after cleaning, parsing and sorting
     */
    @Override
    public double minHumidity() {
        this.clean();
        this.parse();
        this.sort();
        return super.minHumidity();
    }
}
