public class CarsAssemble {

    private static final int CARS_PRODUCTION_PER_HOUR = 221;

    public double productionRatePerHour(int speed) {
        int production = CARS_PRODUCTION_PER_HOUR * speed;
        if (speed <= 0) 
            return 0;
         else if (speed <= 4)
            return production;
        else if (speed <= 8)
            return 0.9 * production;
        else if (speed == 9)
            return 0.8 * production;
        else return 0.77 * production;
    }

    public int workingItemsPerMinute(int speed) {
        return (int)productionRatePerHour(speed)/60;
    }
}
